# LeetCode 1672 · 最富有客户的资产总量 / Richest Customer Wealth · Easy
# 配套笔记  ../LT_1672_矩阵与模拟_最富有客户的资产总量.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[3,2,1]]] → 6
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #531
# https://leetcode.cn/problems/richest-customer-wealth/
# 求和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1672.Richest%20Customer%20Wealth/README.md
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

# 解法 1 · 求和
# 财富是一行之和，矩阵不超过 $50× 50$，对每行求和再取最大。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为网格的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1672.Richest%20Customer%20Wealth/README.md
class SolutionV1:
    def maximumWealth(self, accounts: list[list[int]]) -> int:
        return max(sum(v) for v in accounts)

Solution = SolutionV1
