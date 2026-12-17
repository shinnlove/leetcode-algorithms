# LeetCode 3648 · 覆盖网格的最少传感器数目 / Minimum Sensors to Cover Grid · Medium
# 配套笔记  ../LT_3648_数学与数论_覆盖网格的最少传感器数目.md
# 手算样例 1（参数列表 → 参考结果）  [5,5,1] → 4
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1318
# https://leetcode.cn/problems/minimum-sensors-to-cover-grid/
# 分块覆盖与向上取整
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-sensors-to-cover-grid.cpp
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

# 解法 1 · 分块覆盖与向上取整
# 每个传感器最多覆盖边长 2k+1 的方块。两轴分别取上整，相距一个完整边长的采样点给出相同的下界。
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-sensors-to-cover-grid.cpp
# Time:  O(1)
# Space: O(1)

# math
class SolutionV1(object):
    def minSensors(self, n, m, k):
        """
        :type n: int
        :type m: int
        :type k: int
        :rtype: int
        """
        def ceil_divide(a, b):
            return (a+b-1)//b
    
        return ceil_divide(n, 2*k+1)*ceil_divide(m, 2*k+1)

Solution = SolutionV1
