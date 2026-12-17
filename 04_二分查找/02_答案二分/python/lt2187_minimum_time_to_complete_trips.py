# LeetCode 2187 · 完成旅途的最少时间 / Minimum Time to Complete Trips · Medium
# 配套笔记  ../LT_2187_二分查找_完成旅途的最少时间.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3],5] → 3
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #839
# https://leetcode.cn/problems/minimum-time-to-complete-trips/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2187.Minimum%20Time%20to%20Complete%20Trips/README.md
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

# 解法 1 · 二分查找
# 时刻 $t$ 内完成的旅途数为 $\sum ⌊ t/time_i⌋$，该函数对 $t$ 单调，求最小的 $t$ 使得其不小于 $totalTrips$。枚举 $t$ 的上界可达 $min(time)×totalTrips$，线性扫描不可行。 在 $[0,mx)$ 上对「完成趟数」做二分，库函数 $bisect\_left$ 即找到最小可行时刻。 每次判定为对数组的一次线性求和。 我们注意到，如果我们能在 $t$ 时间内至少完成 $totalTrips$ 趟旅途，那么在 $t' > t$ 时间内也能至少完成 $totalTrips$ 趟旅途。因此我们可以使用二分查找的方法来找到最小的 $t$。 我们定义二分查找的左边界 $l = 1$，右边界 $r = min(time) × totalTrips$。每一次二分查找，我们计算中间值 $mid = \frac{l + r}{2}$，然后计算在 $mid$ 时间内能完成的旅途数目。
# 时间复杂度 O(n log(mk))，空间复杂度 O(1)。其中 n 和 k 分别是数组 time 的长度和 totalTrips，而 m 是数组 time 中的最小值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2187.Minimum%20Time%20to%20Complete%20Trips/README.md
class SolutionV1:
    def minimumTime(self, time: list[int], totalTrips: int) -> int:
        # 样例 1 中的一步  time=[1,2,3], totalTrips=5 → mx=5。
        mx = min(time) * totalTrips
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(
            range(mx), totalTrips, key=lambda x: sum(x // v for v in time)
        )

Solution = SolutionV1
