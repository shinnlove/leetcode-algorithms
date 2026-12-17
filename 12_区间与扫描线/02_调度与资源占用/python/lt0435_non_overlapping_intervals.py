# LeetCode 435 · 无重叠区间 / Non-overlapping Intervals · Medium
# 12_区间与扫描线 / 02_调度与资源占用 · 全局 #139
# https://leetcode.cn/problems/non-overlapping-intervals/
# 排序 + 贪心、动态规划 (自顶向下)、动态规划 (自底向上)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0435.Non-overlapping%20Intervals/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/non-overlapping-intervals.md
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

# 解法 1 · 排序 + 贪心
# 去掉最少区间使剩下的互不重叠，等价于选出最多互不重叠区间。枚举子集不可行。 按右端点升序后贪心：能接在上一段后面的就留下。先结束的区间给后面留出更多空间，因此按右端排序。 答案初值为区间总数，每留下一段减一，即「总数减去最大相容子集」。 我们首先将区间按照右边界升序排序，用一个变量 $pre$ 记录上一个区间的右边界，用一个变量 $ans$ 记录需要移除的区间数量，初始时 $ans = intervals.length$。 然后遍历区间，对于每一个区间： - 若当前区间的左边界大于等于 $pre$，说明该区间无需移除，直接更新 $pre$ 为当前区间的右边界，然后将 $ans$ 减一； - 否则，说明该区间需要移除，不需要更新 $pre$ 和 $ans$。 最后返回 $ans$ 即可。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为区间的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0435.Non-overlapping%20Intervals/README.md
class SolutionV1:
    def eraseOverlapIntervals(self, intervals: list[list[int]]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        intervals.sort(key=lambda x: x[1])
        ans = len(intervals)
        pre = -inf
        for l, r in intervals:
            if pre <= l:
                ans -= 1
                pre = r
        return ans

# 解法 2 · 动态规划 (自顶向下)
# We want to remove the minimum number of intervals so that the remaining intervals do not overlap. A common trick is to flip the problem: - instead of counting removals directly, find the maximum number of non-overlapping intervals we can keep - then: - `minimum removals = total intervals - maximum kept` This solution sorts intervals by end time. After that, for any interval `i`, the next interval we choose must start at or …
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/non-overlapping-intervals.md
class SolutionV2:
    def eraseOverlapIntervals(self, intervals: List[List[int]]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        intervals.sort(key = lambda x: x[1])
        n = len(intervals)
        memo = {}

        def dfs(i):
            if i in memo:
                return memo[i]

            res = 1
            for j in range(i + 1, n):
                if intervals[i][1] <= intervals[j][0]:
                    res = max(res, 1 + dfs(j))
            memo[i] = res
            return res

        return n - dfs(0)

# 解法 3 · 动态规划 (自底向上)
# We want to remove the minimum number of intervals so that the remaining intervals do not overlap. A useful trick is to instead find the maximum number of non-overlapping intervals we can keep. Once we know that: - `minimum removals = total intervals - maximum kept` After sorting intervals by end time, we can build a DP array where: - `dp[i]` = the maximum number of non-overlapping intervals we can keep ending at interval `i…
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/non-overlapping-intervals.md
class SolutionV3:
    def eraseOverlapIntervals(self, intervals: List[List[int]]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        intervals.sort(key=lambda x: x[1])
        n = len(intervals)
        dp = [0] * n

        for i in range(n):
            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[i] = 1
            for j in range(i):
                if intervals[j][1] <= intervals[i][0]:
                    dp[i] = max(dp[i], 1 + dp[j])

        max_non_overlapping = max(dp)
        return n - max_non_overlapping

Solution = SolutionV1
