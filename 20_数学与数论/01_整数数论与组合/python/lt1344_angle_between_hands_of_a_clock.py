# LeetCode 1344 · 时钟指针的夹角 / Angle Between Hands of a Clock · Medium
# 配套笔记  ../LT_1344_数学与数论_时钟指针的夹角.md
# 手算样例 1（参数列表 → 参考结果）  [12,30] → 165
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #548
# https://leetcode.cn/problems/angle-between-hands-of-a-clock/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1344.Angle%20Between%20Hands%20of%20a%20Clock/README.md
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

# 解法 1 · 数学
# 时钟上时针、分针的较小夹角。时针同时受小时与分钟影响：每小时 $30^\circ$，每分钟再偏 $0.5^\circ$；分针每分钟 $6^\circ$。两者差的绝对值与 $360^\circ$ 减去该差取较小者，即为劣角。 时针每小时移动 30 度，每分钟移动 0.5 度。分针每分钟移动 6 度。如果指针之间的夹角大于 180 度，则取其与 360 度的差值，以确保获得最小的夹角。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1344.Angle%20Between%20Hands%20of%20a%20Clock/README.md
class SolutionV1:
    def angleClock(self, hour: int, minutes: int) -> float:
        # 样例 1 中的一步  hour=12, minutes=30 → h=375.0。
        h = 30 * hour + 0.5 * minutes
        m = 6 * minutes
        diff = abs(h - m)
        return min(diff, 360 - diff)

Solution = SolutionV1
