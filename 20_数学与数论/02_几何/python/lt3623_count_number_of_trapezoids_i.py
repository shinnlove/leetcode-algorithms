# LeetCode 3623 · 统计梯形的数目 I / Count Number of Trapezoids I · Medium
# 配套笔记  ../LT_3623_数学与数论_统计梯形的数目_I.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,0],[2,0],[3,0],[2,2],[3,2]]] → 3
# 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
# 20_数学与数论 / 02_几何 · 全局 #1268
# https://leetcode.cn/problems/count-number-of-trapezoids-i/
# 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3623.Count%20Number%20of%20Trapezoids%20I/README.md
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

# 解法 1 · 枚举
# 题目只统计两腰为水平边的梯形，因此一对水平边由同一 $y$ 上至少两点确定。 $n≤ 10^5$，枚举四点不可行。 按 $y$ 分组后，一组 $v$ 个点贡献 $\binom{v}{2}$ 条水平边。两条位于不同 $y$ 的水平边恰确定一个梯形。 扫描各组，用 $s$ 记录此前水平边总数，当前组贡献 $t$ 条边时累加 $s· t$，再把 $t$ 加入 $s$。对 $10^9+7$ 取模。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3623.Count%20Number%20of%20Trapezoids%20I/README.md
class SolutionV1:
    def countTrapezoids(self, points: list[list[int]]) -> int:
        mod = 10**9 + 7
        cnt = Counter(p[1] for p in points)
        ans = s = 0
        for v in cnt.values():
            # 1. 样例 1 中的一步  v=3 → t=3。
            t = v * (v - 1) // 2
            ans = (ans + s * t) % mod
            # 2. 本轮对 s 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
            s += t
        return ans

Solution = SolutionV1
