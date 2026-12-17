# LeetCode 3195 · 包含所有 1 的最小矩形面积 I / Find the Minimum Area to Cover All Ones I · Medium
# 配套笔记  ../LT_3195_矩阵与模拟_包含所有_1_的最小矩形面积_I.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1,0],[1,0,1]]] → 6
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1429
# https://leetcode.cn/problems/find-the-minimum-area-to-cover-all-ones-i/
# 求最小边界和最大边界
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3195.Find%20the%20Minimum%20Area%20to%20Cover%20All%20Ones%20I/README.md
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

# 解法 1 · 求最小边界和最大边界
# 一个边平行矩形盖住全部 $1$。枚举所有矩形再检查覆盖是 $O(m^2n^2)$。 最优矩形就是 $1$ 的最小外接矩形，由最小/最大行列决定。 一遍扫描维护 $x_1,y_1,x_2,y_2$，面积为 $(x_2-x_1+1)(y_2-y_1+1)$。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是 grid 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3195.Find%20the%20Minimum%20Area%20to%20Cover%20All%20Ones%20I/README.md
class SolutionV1:
    def minimumArea(self, grid: list[list[int]]) -> int:
        x1 = y1 = inf
        x2 = y2 = -inf
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x == 1:
                    # 1. x1 是滚动维护的历史最小值。新候选 i 不能改进时保留原值。
                    x1 = min(x1, i)
                    y1 = min(y1, j)
                    # 2. x2 是滚动维护的历史最大值。新候选 i 不能改进时保留原值。
                    x2 = max(x2, i)
                    y2 = max(y2, j)
        return (x2 - x1 + 1) * (y2 - y1 + 1)

Solution = SolutionV1
