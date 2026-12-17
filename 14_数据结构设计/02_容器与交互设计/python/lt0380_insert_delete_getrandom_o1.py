# LeetCode 380 · O(1) 时间插入、删除和获取随机元素 / Insert Delete GetRandom O(1) · Medium
# 配套笔记  ../LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md
# 数组支持随机下标，哈希支持定位，删除与末尾交换。
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #69
# https://leetcode.cn/problems/insert-delete-getrandom-o1/
# 稠密数组与位置哈希，交换末项删除、留下空槽，拒绝采样并按占用率压紧、哈希集合上的水塘采样
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0380.Insert%20Delete%20GetRandom%20O%281%29/README.md
# 本版依据题面独立实现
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

# 解法 1 · 稠密数组与位置哈希，交换末项删除
# 集合支持插入、删除与等概率随机，均须 $O(1)$。仅哈希表无法按下标随机；仅动态数组删除为 $O(n)$。 数组存元素，哈希表存下标。插入追加到末尾；删除时与末尾交换再弹出，并更新被换元素的下标。随机即在数组上 `choice`。 我们定义一个动态列表 $q$，用于存储集合中的元素，定义一个哈希表 $d$，用于存储每个元素在 $q$ 中的下标。 插入元素时，如果元素已经存在于哈希表 $d$ 中，直接返回 `false`；否则，我们将元素插入到动态列表 $q$ 的末尾，同时将元素和其在 $q$ 中的下标插入到哈希表 $d$ 中，最后返回 `true`。
# 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 为集合中元素的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0380.Insert%20Delete%20GetRandom%20O%281%29/README.md
class RandomizedSetV1:
    def __init__(self):
        self.d = {}
        self.q = []

    def insert(self, val: int) -> bool:
        if val in self.d:
            return False
        self.d[val] = len(self.q)
        self.q.append(val)
        return True

    def remove(self, val: int) -> bool:
        if val not in self.d:
            return False
        i = self.d[val]
        self.d[self.q[-1]] = i
        self.q[i] = self.q[-1]
        self.q.pop()
        self.d.pop(val)
        return True

    def getRandom(self) -> int:
        return random.choice(self.q)


# Your RandomizedSetV1 object will be instantiated and called as such:
# obj = RandomizedSetV1()
# param_1 = obj.insert(val)
# param_2 = obj.remove(val)
# param_3 = obj.getRandom()

# 解法 2 · 留下空槽，拒绝采样并按占用率压紧
# 删除时留下空槽，随机下标触及空槽便重试。当活跃数不足槽数的一半时重新压紧，保证随机命中概率至少约 1/2。每个活跃槽位被选中的条件概率相同。
# 插入、删除均摊期望 O(1)，取样期望 O(1)，存储 O(n+1)。
# 本版依据题面独立实现
class RandomizedSetV2:
    def __init__(self):self.pos={};self.slots=[]
    def insert(self,val):
        if val in self.pos:return False
        self.pos[val]=len(self.slots);self.slots.append(val);return True
    def remove(self,val):
        if val not in self.pos:return False
        self.slots[self.pos.pop(val)]=None
        if len(self.slots)>2*len(self.pos)+1:
            self.slots=list(self.pos);self.pos={v:i for i,v in enumerate(self.slots)}
        return True
    def getRandom(self):
        while True:
            v=random.choice(self.slots)
            if v is not None:return v

# 解法 3 · 哈希集合上的水塘采样
# 顺序遇到第 j 个活跃元素时以 1/j 概率替换候选。遍历结束每个元素的保留概率均为 1/n，无需维护随机访问数组。
# 插入、删除期望 O(1)，取样 O(n)，存储 O(n)。取样时间用于与题面要求的 O(1) 版本作对照。
# 本版依据题面独立实现
class RandomizedSetV3:
    def __init__(self):self.values=set()
    def insert(self,val):
        if val in self.values:return False
        self.values.add(val);return True
    def remove(self,val):
        if val not in self.values:return False
        self.values.remove(val);return True
    def getRandom(self):
        chosen=None
        for j,val in enumerate(self.values,1):
            if random.randrange(j)==0:chosen=val
        return chosen

RandomizedSet = RandomizedSetV1
