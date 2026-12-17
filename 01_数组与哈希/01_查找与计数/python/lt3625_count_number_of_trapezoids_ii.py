# LeetCode 3625 · 统计梯形的数目 II / Count Number of Trapezoids II · Hard
# 01_数组与哈希 / 01_查找与计数 · 全局 #1243
# https://leetcode.cn/problems/count-number-of-trapezoids-ii/
# 哈希表 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3625.Count%20Number%20of%20Trapezoids%20II/README.md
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

# 解法 1 · 哈希表 + 枚举
# 一般梯形由两对平行但长度不同的边确定， $n≤ 500$，枚举四点为 $O(n^4)$，而枚举点对为 $O(n^2)$ 可接受。 同一直线由斜率 $k$ 与截距 $b$ 标识。斜率相同、截距不同的线段两两可组成梯形；平行四边形的两组对边会被各计一次，须再减去。 平行四边形的对角线中点重合。用 $cnt1[k][b]$ 统计点对所在直线，用 $cnt2[p][k]$ 统计中点与斜率。对同一 $k$ 下不同 $b$ 的计数两两相乘累加，再对同一中点下不同斜率的计数两两相乘从答案中扣除。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3625.Count%20Number%20of%20Trapezoids%20II/README.md
class SolutionV1:
    def countTrapezoids(self, points: list[list[int]]) -> int:
        n = len(points)

        # cnt1: k -> (b -> count)
        cnt1: dict[float, dict[float, int]] = defaultdict(lambda: defaultdict(int))
        # cnt2: p -> (k -> count)
        cnt2: dict[int, dict[float, int]] = defaultdict(lambda: defaultdict(int))

        for i in range(n):
            x1, y1 = points[i]
            for j in range(i):
                x2, y2 = points[j]
                dx, dy = x2 - x1, y2 - y1

                if dx == 0:
                    k = 1e9
                    b = x1
                else:
                    k = dy / dx
                    b = (y1 * dx - x1 * dy) / dx

                cnt1[k][b] += 1

                p = (x1 + x2 + 2000) * 4001 + (y1 + y2 + 2000)
                cnt2[p][k] += 1

        ans = 0

        for e in cnt1.values():
            s = 0
            for t in e.values():
                ans += s * t
                s += t

        for e in cnt2.values():
            s = 0
            for t in e.values():
                ans -= s * t
                s += t

        return ans

Solution = SolutionV1



# 解法 2 · 频数表, 组合计数
# 代码使用递归调用。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n^2 * logr), r = max(max(abs(x), abs(y)) for x, y in points)，空间 O(n^2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-number-of-trapezoids-ii.cpp
# Time:  O(n^2 * logr), r = max(max(abs(x), abs(y)) for x, y in points)
# Space: O(n^2)

import collections


# freq table, combinatorics
class SolutionV2(object):
    def countTrapezoids(self, points):
        """
        :type points: List[List[int]]
        :rtype: int
        """
        def gcd(a, b):
            while b:
                a, b = b, a%b
            return abs(a)

        lookup_slope = collections.defaultdict(int)
        lookup_line = collections.defaultdict(int)
        lookup_slope_length = collections.defaultdict(int)
        lookup_line_length = collections.defaultdict(int)
        result = same = 0
        for i in range(len(points)):
            x1, y1 = points[i]
            for j in range(i):
                x2, y2 = points[j]
                dx, dy = x2-x1, y2-y1
                g = gcd(dx, dy)
                a, b = dx//g, dy//g
                if a < 0 or (a == 0 and b < 0):
                    a, b = -a, -b
                c = b*x1-a*y1
                result += lookup_slope[a, b]-lookup_line[a, b, c]
                lookup_slope[a, b] += 1
                lookup_line[a, b, c] += 1
                l = dx**2+dy**2
                same += lookup_slope_length[a, b, l]-lookup_line_length[a, b, c, l]
                lookup_slope_length[a, b, l] += 1
                lookup_line_length[a, b, c, l] += 1
        return result-same//2
