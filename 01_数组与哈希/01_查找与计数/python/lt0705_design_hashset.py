# LeetCode 705 · 设计哈希集合 / Design HashSet · Easy
# 配套笔记  ../LT_0705_数组与哈希_设计哈希集合.md
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #653
# https://leetcode.cn/problems/design-hashset/
# 静态数组实现、数组嵌套链表、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0705.Design%20HashSet/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-hashset.md
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from random import choice, randint, randrange, shuffle, sample, uniform, getrandbits
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 静态数组实现
# 需要实现不含重复键的集合，键的范围是 $[0, 10^6]$，操作次数不超过 $10^4$。用平衡树或哈希表库函数可以完成，但题目意在自行设计底层存储。 键本身已是非负整数且上界固定，可直接作为下标。开辟长度为 $10^6+1$ 的布尔数组，添加、删除、查询都变成对单个位置的读写，均为 $O(1)$。 空间与值域成正比而非与操作次数成正比，在本题限制下可以接受。 直接创建一个大小为 $1000001$ 的数组，初始时数组中的每个元素都为 `false`，表示哈希集合中不存在该元素。 往哈希集合添加元素时，将数组中对应位置的值置为 `true`；删除元素时，将数组中对应位置的值置为 `false`；当查询元素是否存在时，直接返回数组中对应位置的值即可。
# 以上操作的时间复杂度均为 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0705.Design%20HashSet/README.md
class MyHashSetV1:
    def __init__(self):
        self.data = [False] * 1000001

    def add(self, key: int) -> None:
        self.data[key] = True

    def remove(self, key: int) -> None:
        self.data[key] = False

    def contains(self, key: int) -> bool:
        return self.data[key]


# Your MyHashSetV1 object will be instantiated and called as such:
# obj = MyHashSetV1()
# obj.add(key)
# obj.remove(key)
# param_3 = obj.contains(key)

# 解法 2 · 数组嵌套链表
# 方法一用值域大小的数组换取 $O(1)$，当值域远大于实际键数时空间浪费明显。本题操作只有 $10^4$ 次，真正存放的键很少。 将键对较小的模数取余，散列到固定桶中，每个桶用链表存放冲突键。查找、插入、删除先定位桶再线性扫描该桶，期望长度很短。 取 $SIZE=1000$，空间降到与桶数同阶，单次操作期望接近常数。 我们也可以开辟一个大小为 `SIZE=1000` 的数组，数组的每个位置是一个链表。
# 以上操作的时间复杂度均为 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0705.Design%20HashSet/README.md
class MyHashSetV2:
    def __init__(self):
        self.size = 1000
        self.data = [[] for _ in range(self.size)]

    def add(self, key: int) -> None:
        if self.contains(key):
            return
        idx = self.hash(key)
        self.data[idx].append(key)

    def remove(self, key: int) -> None:
        if not self.contains(key):
            return
        idx = self.hash(key)
        self.data[idx].remove(key)

    def contains(self, key: int) -> bool:
        idx = self.hash(key)
        return any(v == key for v in self.data[idx])

    def hash(self, key) -> int:
        return key % self.size


# Your MyHashSetV2 object will be instantiated and called as such:
# obj = MyHashSetV2()
# obj.add(key)
# obj.remove(key)
# param_3 = obj.contains(key)

# 解法 3 · 位运算
# We can compress the boolean array approach by using individual bits instead of booleans. Each integer stores 32 bits, so we need only about 31251 integers to cover 1000000+ keys. We use bit operations to set, clear, and check individual bits. This reduces memory usage by a factor of 32 compared to a boolean array.
# 时间: O(1) for each function call. 空间: O(k)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-hashset.md
class MyHashSetV3:

    def __init__(self):
        # key is in the range [0, 1000000]
        # 31251 * 32 = 1000032
        self.set = [0] * 31251

    def add(self, key: int) -> None:
        self.set[key // 32] |= self.getMask(key)

    def remove(self, key: int) -> None:
        if self.contains(key):
            self.set[key // 32] ^= self.getMask(key)

    def contains(self, key: int) -> bool:
        return self.set[key // 32] & self.getMask(key) != 0

    def getMask(self, key: int) -> int:
        return 1 << (key % 32)

MyHashSet = MyHashSetV1
