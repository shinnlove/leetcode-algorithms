# LeetCode 2426 · 满足不等式的数对数目 / Number of Pairs Satisfying Inequality · Hard
# 配套笔记  ../LT_2426_高级查询数据结构_满足不等式的数对数目.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,5],[2,2,1],1] → 3
# 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
# 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1153
# https://leetcode.cn/problems/number-of-pairs-satisfying-inequality/
# 树状数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2426.Number%20of%20Pairs%20Satisfying%20Inequality/README.md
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


from sortedcontainers import SortedDict, SortedSet, SortedList
from sortedcontainers import SortedList

# 解法 1 · 树状数组
# 不等式 $nums1[i]-nums2[i] ≤ nums1[j]-nums2[j]+diff$（ $i<j$）在 $n ≤ 10^5$ 下不能双重循环。令 $v=a-b$，即统计左侧有多少 $v_i ≤ v_j+diff$。 值域经平移后可用树状数组维护已出现的 $v$。按 $j$ 从左到右：先查询不超过 $v_j+diff$ 的个数，再把 $v_j$ 插入。
# 时间复杂度 O(n log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2426.Number%20of%20Pairs%20Satisfying%20Inequality/README.md
class BinaryIndexedTreeV1:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    @staticmethod
    def lowbit(x):
        # 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
        return x & -x

    def update(self, x, delta):
        while x <= self.n:
            self.c[x] += delta
            x += BinaryIndexedTreeV1.lowbit(x)

    def query(self, x):
        s = 0
        while x:
            # 2. 本轮对 s 的贡献是 self.c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += self.c[x]
            x -= BinaryIndexedTreeV1.lowbit(x)
        return s


class SolutionV1:
    def numberOfPairs(self, nums1: list[int], nums2: list[int], diff: int) -> int:
        tree = BinaryIndexedTreeV1(10**5)
        ans = 0
        for a, b in zip(nums1, nums2):
            # 3. 样例 1 中的一步  a=3, b=2 → v=1。
            v = a - b
            ans += tree.query(v + diff + 40000)
            tree.update(v + 40000, 1)
        return ans

# 解法 2 · 有序集合, 二分查找
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-pairs-satisfying-inequality.cpp
# Time:  O(nlogn)
# Space: O(n)

import itertools


# sorted list, binary search
class SolutionV2(object):
    def numberOfPairs(self, nums1, nums2, diff):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :type diff: int
        :rtype: int
        """
        sl = SortedList()
        result = 0
        for x, y in zip(nums1, nums2):
            # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            result += sl.bisect_right((x-y)+diff)
            sl.add(x-y)
        return result

    
# Time:  O(nlogn)
# Space: O(n)
import itertools
import bisect


class BITV2(object):  # 0-indexed.
    def __init__(self, n):
        self.__bit = [0]*(n+1)  # Extra one for dummy node.

    def add(self, i, val):
        i += 1  # Extra one for dummy node.
        while i < len(self.__bit):
            self.__bit[i] += val
            # 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            i += (i & -i)

    def query(self, i):
        i += 1  # Extra one for dummy node.
        ret = 0
        while i > 0:
            # 2. 本轮对 ret 的贡献是 self.__bit[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            ret += self.__bit[i]
            i -= (i & -i)
        return ret


# bit, fenwick tree, coordinate compression


Solution = SolutionV1
