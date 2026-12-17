# LeetCode 1564 · 把箱子放进仓库里 I / Put Boxes Into the Warehouse I · Medium
# 配套笔记  ../LT_1564_双指针_把箱子放进仓库里_I.md
# 手算样例 1（参数列表 → 参考结果）  [[4,3,4,1],[5,3,3,4,1]] → 3
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1593
# https://leetcode.cn/problems/put-boxes-into-the-warehouse-i/
# 预处理 + 排序 + 双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1564.Put%20Boxes%20Into%20the%20Warehouse%20I/README.md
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

# 解法 1 · 预处理 + 排序 + 双指针
# 箱子只能从仓库左侧依次推入，且不能翻越更矮的房间。 $n≤ 10^5$，不能枚举装箱排列。房间 $i$ 能容纳的高度受其左侧最矮房间限制。 预处理 $left[i]=min(warehouse[0..i])$，再把箱子升序排列。小箱子优先放入尽量靠里、仍够高的房间：右指针从最深处左移到第一个 $left[j]≥ boxes[i]$ 的位置，放入后两指针各进一步。这样大箱子留在外侧更高的房间。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为仓库的房间数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1564.Put%20Boxes%20Into%20the%20Warehouse%20I/README.md
class SolutionV1:
    def maxBoxesInWarehouse(self, boxes: list[int], warehouse: list[int]) -> int:
        n = len(warehouse)
        # 1. 样例 1 中的一步  warehouse[0]=5, n=5 → left=[5,5,5,5,5]。
        left = [warehouse[0]] * n
        for i in range(1, n):
            left[i] = min(left[i - 1], warehouse[i])
        # 2. 先把 boxes 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        boxes.sort()
        i, j = 0, n - 1
        while i < len(boxes):
            while j >= 0 and left[j] < boxes[i]:
                j -= 1
            if j < 0:
                break
            i, j = i + 1, j - 1
        return i

Solution = SolutionV1
