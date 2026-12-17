# LeetCode 759 · 员工空闲时间 / Employee Free Time · Hard
# 配套笔记  ../LT_0759_区间与扫描线_员工空闲时间.md
# 所有员工忙碌区间合并后找有限空隙。
# 手算样例 1（参数列表 → 参考结果）  [[[[1,2],[5,6]],[[1,3]],[[4,10]]]] → [[3,4]]
# 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
# 12_区间与扫描线 / 02_调度与资源占用 · 全局 #476
# https://leetcode.cn/problems/employee-free-time/
# 区间合并
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0759.Employee%20Free%20Time/README.md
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

# 解法 1 · 区间合并
# 求所有员工都空闲的交集空隙。每人的区间已各自有序，但跨人之后整体并不有序。人数与区间总数有限，全部摊平再处理即可。 全体都忙的时段是所有忙区间的并。并集之间的空隙即所有人都空闲的时间。 按起点排序后做一次区间合并，再取相邻合并段之间 $[a.end,b.start)$。 我们可以将所有员工的工作时间区间合并成一个列表，然后对该列表进行排序并合并重叠的区间。最后，遍历合并后的区间列表，找出相邻区间之间的空闲时间段。
# 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别为员工数量和每个员工的工作时间区间数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0759.Employee%20Free%20Time/README.md
"""
# Definition for an Interval.
class Interval:
    def __init__(self, start: int = None, end: int = None):
        self.start = start
        self.end = end
"""


class SolutionV1:
    def employeeFreeTime(self, schedule: "[[Interval]]") -> "[Interval]":
        intervals = []
        for e in schedule:
            # 样例 1 中的一步  e=[[1,2],[5,6]], intervals=[] → intervals=[[1,2],[5,6]]。
            intervals.extend(e)
        intervals.sort(key=lambda x: (x.start, x.end))
        merged = [intervals[0]]
        for x in intervals[1:]:
            if merged[-1].end < x.start:
                merged.append(x)
            else:
                merged[-1].end = max(merged[-1].end, x.end)
        ans = []
        for a, b in pairwise(merged):
            ans.append(Interval(a.end, b.start))
        return ans

Solution = SolutionV1



# 解法 2 · 堆
# 时间 O(m * logn), m is the number of schedule, n is the number of employees, m >= n，辅助 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/employee-free-time.cpp
# Time:  O(m * logn), m is the number of schedule, n is the number of employees, m >= n
# Space: O(n)

import heapq


class IntervalV2(object):
    def __init__(self, s=0, e=0):
        self.start = s
        self.end = e


class SolutionV2(object):
    def employeeFreeTime(self, schedule):
        """
        :type schedule: List[List[IntervalV2]]
        :rtype: List[IntervalV2]
        """
        result = []
        min_heap = [(emp[0].start, eid, 0) for eid, emp in enumerate(schedule)]
        heapq.heapify(min_heap)
        last_end = -1
        while min_heap:
            t, eid, i = heapq.heappop(min_heap)
            if 0 <= last_end < t:
                result.append(IntervalV2(last_end, t))
            # last_end 是滚动维护的历史最大值。新候选 schedule[eid][i].end 不能改进时保留原值。
            last_end = max(last_end, schedule[eid][i].end)
            if i+1 < len(schedule[eid]):
                heapq.heappush(min_heap, (schedule[eid][i+1].start, eid, i+1))
        return result

