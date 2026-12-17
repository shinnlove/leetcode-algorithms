# LeetCode 3027 · 人员站位的方案数 II / Find the Number of Ways to Place People II · Hard
# 配套笔记  ../LT_3027_数学与数论_人员站位的方案数_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,2],[3,3]]] → 0
# 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
# 20_数学与数论 / 02_几何 · 全局 #1665
# https://leetcode.cn/problems/find-the-number-of-ways-to-place-people-ii/
# 排序 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3027.Find%20the%20Number%20of%20Ways%20to%20Place%20People%20II/README.md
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

# 解法 1 · 排序 + 枚举
# 题意与 I 相同，但 $n ≤ 1000$，原先若采用 $O(n^3)$ 检查矩形内部则会超时。 I 中「排序后 $y$ 严格递增」的观察与 $n$ 无关，枚举点对已是 $O(n^2)$，恰好落在本约束可接受的范围内。 因此沿用同一排序与 $maxY$ 扫描，无需再检查矩形内部的其它点。
# 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 是点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3027.Find%20the%20Number%20of%20Ways%20to%20Place%20People%20II/README.md
class SolutionV1:
    def numberOfPairs(self, points: list[list[int]]) -> int:
        points.sort(key=lambda x: (x[0], -x[1]))
        ans = 0
        for i, (_, y1) in enumerate(points):
            max_y = -inf
            for _, y2 in points[i + 1 :]:
                if max_y < y2 <= y1:
                    max_y = y2
                    # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 1
        return ans

Solution = SolutionV1
