# LeetCode 1288 · 删除被覆盖区间 / Remove Covered Intervals · Medium
# 配套笔记  ../LT_1288_区间与扫描线_删除被覆盖区间.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,4],[3,6],[2,8]]] → 2
# 自测  分开考虑区间包含与端点恰好相等，只有确认相等点是否属于两段，才能决定能否拼接。
# 12_区间与扫描线 / 01_合并插入与交集 · 全局 #522
# https://leetcode.cn/problems/remove-covered-intervals/
# 排序、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1288.Remove%20Covered%20Intervals/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-covered-intervals.md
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

# 解法 1 · 排序
# 判断区间是否被另一个完全覆盖。按左端升序、左端相同时右端降序排序后，靠前的区间不可能被后面更窄的区间盖住。只需维护已见最大右端：当前右端更大则不被覆盖。排序把二维包含变成一维右端比较。 我们可以按照区间的左端点升序排序，如果左端点相同，则按照右端点降序排序。 排序后，我们可以遍历区间，如果当前区间的右端点大于之前的右端点，说明当前区间不被覆盖，答案加一。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是区间的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1288.Remove%20Covered%20Intervals/README.md
class SolutionV1:
    def removeCoveredIntervals(self, intervals: list[list[int]]) -> int:
        # 1. 样例 1 中的一步  intervals=[[1,4],[3,6],[2,8]] → intervals=[[1,4],[2,8],[3,6]]。
        intervals.sort(key=lambda x: (x[0], -x[1]))
        ans = 0
        pre = -inf
        for _, cur in intervals:
            if cur > pre:
                # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
                pre = cur
        return ans

# 解法 2 · 枚举所有候选
# An interval is "covered" if another interval completely contains it. We check every pair of intervals to see if one covers the other. For interval `i` to be covered by interval `j`, we need `j`'s start to be at or before `i`'s start, and `j`'s end to be at or after `i`'s end. We count how many intervals are not covered by any other.
# 时间: O(n ^ 2) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-covered-intervals.md
class SolutionV2:
    def removeCoveredIntervals(self, intervals: List[List[int]]) -> int:
        n = len(intervals)
        res = n

        for i in range(n):
            for j in range(n):
                if (i != j and intervals[j][0] <= intervals[i][0] and
                    intervals[j][1] >= intervals[i][1]
                ):
                    res -= 1
                    break

        return res

Solution = SolutionV1
