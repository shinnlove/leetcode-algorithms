# LeetCode 146 · LRU 缓存 / LRU Cache · Medium
# 配套笔记  ../LT_0146_数据结构设计_LRU_缓存.md
# 自测  容量为 2 时，写入 1、2，读取 1，再写入 3。读取同样刷新次序，所以此时应淘汰 2。
# 14_数据结构设计 / 01_缓存与版本索引 · 全局 #4
# https://leetcode.cn/problems/lru-cache/
# 哈希表 + 双向链表、线性维护最近访问顺序、有序时间戳索引淘汰最旧项
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0146.LRU%20Cache/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lru-cache.md
# 本版依据题面条件独立编写
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 哈希表 + 双向链表
# $get$ / $put$ 都要 $O(1)$，淘汰最久未使用的键。哈希表能 $O(1)$ 查找，但不能单独维护使用顺序；数组或单向链表移动节点是 $O(n)$。调用次数达 $2× 10^5$。 哈希表存键到节点，双向链表按「最近使用在头、最久在尾」排列。访问或更新时把节点摘下再插到头部；容量满时删掉尾部前驱。查找与调整指针都是 $O(1)$。 我们可以用“哈希表”和“双向链表”实现一个 LRU 缓存。 - 哈希表：用于存储 key 和对应的节点位置。 - 双向链表：用于存储节点数据，按照访问时间排序。 当访问一个节点时，如果节点存在，我们将其从原来的位置删除，并重新插入到链表头部。这样就能保证链表尾部存储的就是最近最久未使用的节点，当节点数量大于缓存最大空间时就淘汰链表尾部的节点。 当插入一个节点时，如果节点存在，我们将其从原来的位置删除，并重新插入到链表头部。
# 时间复杂度 O(1)，空间复杂度 O(capacity)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0146.LRU%20Cache/README.md
class NodeV1:
    def __init__(self, key: int = 0, val: int = 0):
        self.key = key
        self.val = val
        self.prev = None
        self.next = None


class LRUCacheV1:
    def __init__(self, capacity: int):
        self.size = 0
        self.capacity = capacity
        # 1. 表负责按键找到节点，双向链表负责把最近访问的节点移到表头。
        self.cache = {}
        self.head = NodeV1()
        self.tail = NodeV1()
        self.head.next = self.tail
        self.tail.prev = self.head

    def get(self, key: int) -> int:
        if key not in self.cache:
            return -1
        node = self.cache[key]
        self.remove_node(node)
        self.add_to_head(node)
        return node.val

    def put(self, key: int, value: int) -> None:
        if key in self.cache:
            node = self.cache[key]
            self.remove_node(node)
            node.val = value
            self.add_to_head(node)
        else:
            node = NodeV1(key, value)
            self.cache[key] = node
            self.add_to_head(node)
            self.size += 1
            if self.size > self.capacity:
                # 2. 尾哨兵之前的真实节点最久没有被访问，淘汰时还要删掉哈希索引。
                node = self.tail.prev
                self.cache.pop(node.key)
                self.remove_node(node)
                self.size -= 1

    def remove_node(self, node):
        node.prev.next = node.next
        node.next.prev = node.prev

    def add_to_head(self, node):
        node.next = self.head.next
        node.prev = self.head
        self.head.next = node
        node.next.prev = node


# Your LRUCacheV1 object will be instantiated and called as such:
# obj = LRUCacheV1(capacity)
# param_1 = obj.get(key)
# obj.put(key,value)

# 解法 2 · 线性维护最近访问顺序
# We store all `(key, value)` pairs in a list. To follow LRU (Least Recently Used) behavior: - Whenever we access a key, we move it to the end of the list (most recently used). - When inserting a new key: - If the key already exists → update its value and move it to the end. - If the cache is full → remove the first element (least recently used). - Then add the new key at the end.
# 时间: O(n) for each put() and get() operation. 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lru-cache.md
class LRUCacheV2:

    def __init__(self, capacity: int):
        self.cache = []
        self.capacity = capacity

    def get(self, key: int) -> int:
        for i in range(len(self.cache)):
            if self.cache[i][0] == key:
                tmp = self.cache.pop(i)
                self.cache.append(tmp)
                return tmp[1]
        return -1

    def put(self, key: int, value: int) -> None:
        for i in range(len(self.cache)):
            if self.cache[i][0] == key:
                tmp = self.cache.pop(i)
                tmp[1] = value
                self.cache.append(tmp)
                return

        if self.capacity == len(self.cache):
            self.cache.pop(0)

        self.cache.append([key, value])

# 解法 3 · 有序时间戳索引淘汰最旧项
# 每次命中或写入都给键盖上严格递增的时间戳。最早的有效时间戳对应淘汰对象。Python 允许同键留有旧堆项，超出容量常数倍时按活跃键重建。
# 容量 C。Java/C++ 单次 O(log C)，空间 O(C)。Python 堆惰性删除并定期重建，均摊 O(log C)，空间 O(C)。
# 本版依据题面条件独立编写
class LRUCacheV3:
    def __init__(self,capacity):
        self.cap=capacity; self.clock=0; self.data={}; self.heap=[]
    def _touch(self,key,value):
        self.clock+=1; self.data[key]=(value,self.clock)
        heappush(self.heap,(self.clock,key))
        if len(self.heap)>3*self.cap+4:
            self.heap=[(t,k) for k,(_,t) in self.data.items()];heapify(self.heap)
    def get(self,key):
        if key not in self.data:return -1
        value=self.data[key][0];self._touch(key,value);return value
    def put(self,key,value):
        self._touch(key,value)
        while len(self.data)>self.cap:
            t,k=heappop(self.heap)
            if k in self.data and self.data[k][1]==t:del self.data[k]

LRUCache = LRUCacheV1
