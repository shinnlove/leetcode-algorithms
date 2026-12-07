# LeetCode 56 · 合并区间 / Merge Intervals · Medium
# 12_区间与扫描线 / 01_合并插入与交集 · 全局 #3
# https://leetcode.cn/problems/merge-intervals/
# 排序 + 一次遍历、起点与终点事件扫描、以左端点为下标记录最远右端
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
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

# 解法 1 · 排序 + 一次遍历
# 重叠关系在无序时难以定位。若反复任取区间与其余区间两两合并，最坏时间 $O(n^2)$，且合并顺序杂乱。 $n ≤ 10^4$ 偏紧。 按左端点排序后，一个区间只会与「当前尚未闭合的那段」重叠：后续区间的起点更大，不可能跳过中间再叠回来。 因此排序后扫一遍，用一对端点维护正在合并的区间，一旦与下一个断开就写入答案。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为区间个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0056.Merge%20Intervals/README.md
class SolutionV1:
    def merge(self, intervals: list[list[int]]) -> list[list[int]]:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        intervals.sort()
        ans = []
        st, ed = intervals[0]
        for s, e in intervals[1:]:
            if ed < s:
                ans.append([st, ed])
                st, ed = s, e
            else:
                ed = max(ed, e)
        ans.append([st, ed])
        return ans

# 解法 2 · 起点与终点事件扫描
# This approach treats each interval as a pair of events on a number line: - an interval starts at `start` - an interval ends at `end` Instead of merging intervals directly, we track how many intervals are currently active as we move from left to right along the number line. The key idea: - when the number of active intervals goes from `0 → positive`, a merged interval starts - when it goes from `positive → 0`, a merged inter…
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
class SolutionV2:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        mp = defaultdict(int)
        for start, end in intervals:
            mp[start] += 1
            mp[end] -= 1

        res = []
        interval = []
        have = 0
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        for i in sorted(mp):
            if not interval:
                interval.append(i)
            have += mp[i]
            if have == 0:
                interval.append(i)
                res.append(interval)
                interval = []
        return res

# 解法 3 · 以左端点为下标记录最远右端
# We want to merge all overlapping intervals so the result contains only non-overlapping ranges. This solution uses a greedy idea with an auxiliary array: - For every possible start point `start`, we record the farthest end of any interval that begins at `start` - Then we scan from left to right, maintaining the farthest point we must still cover (`have`) While scanning:
# 时间: O(n + m) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-intervals.md
class SolutionV3:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        max_val = max(interval[0] for interval in intervals)

        mp = [0] * (max_val + 1)
        for start, end in intervals:
            mp[start] = max(end + 1, mp[start])

        res = []
        have = -1
        interval_start = -1
        for i in range(len(mp)):
            if mp[i] != 0:
                if interval_start == -1:
                    interval_start = i
                have = max(mp[i] - 1, have)
            if have == i:
                res.append([interval_start, have])
                have = -1
                interval_start = -1

        if interval_start != -1:
            res.append([interval_start, have])

        return res

Solution = SolutionV1
