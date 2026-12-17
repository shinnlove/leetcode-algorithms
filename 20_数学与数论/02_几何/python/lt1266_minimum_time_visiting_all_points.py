# LeetCode 1266 · 访问所有点的最小时间 / Minimum Time Visiting All Points · Easy
# 配套笔记  ../LT_1266_数学与数论_访问所有点的最小时间.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1],[3,4],[-1,0]]] → 7
# 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
# 20_数学与数论 / 02_几何 · 全局 #818
# https://leetcode.cn/problems/minimum-time-visiting-all-points/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1266.Minimum%20Time%20Visiting%20All%20Points/README.md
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

# 解法 1 · 模拟
# 平面上每秒可走八个方向，相邻点之间最短时间是切比雪夫距离 $max(|\Delta x|,|\Delta y|)$：对角一步同时消耗两个方向的差距。点按给定顺序访问，总时间即相邻切比雪夫距离之和。 $n ≤ 100$，线性累加即可。 对于两个点 $p_1=(x_1, y_1)$ 和 $p_2=(x_2, y_2)$，横坐标和纵坐标分别移动的距离分别为 $d_x = |x_1 - x_2|$ 和 $d_y = |y_1 - y_2|$。 如果 $d_x ≥ d_y$，则沿对角线移动 $d_y$，再沿水平方向移动 $d_x - d_y$；如果 $d_x < d_y$，则沿对角线移动 $d_x$，再沿竖直方向移动 $d_y - d_x$。因此，两个点之间的最短距离为 $max(d_x, d_y)$。 我们可以遍历所有的点对，计算出每个点对之间的最短距离，然后求和即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为点的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1266.Minimum%20Time%20Visiting%20All%20Points/README.md
class SolutionV1:
    def minTimeToVisitAllPoints(self, points: list[list[int]]) -> int:
        return sum(
            max(abs(p1[0] - p2[0]), abs(p1[1] - p2[1])) for p1, p2 in pairwise(points)
        )

Solution = SolutionV1
