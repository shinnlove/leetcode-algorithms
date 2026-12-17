# LeetCode 1229 · 安排会议日程 / Meeting Scheduler · Medium
# 配套笔记  ../LT_1229_区间与扫描线_安排会议日程.md
# 手算样例 1（参数列表 → 参考结果）  [[[10,50],[60,120],[140,210]],[[0,15],[60,70]],8] → [60,68]
# 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
# 12_区间与扫描线 / 02_调度与资源占用 · 全局 #738
# https://leetcode.cn/problems/meeting-scheduler/
# 排序 + 双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1229.Meeting%20Scheduler/README.md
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

# 解法 1 · 排序 + 双指针
# 两人各有最多 $10^4$ 段空闲，两两求交为 $O(mn)$。各自按起点排序后，交集只可能发生在当前两段之间：交区间为起点取大、终点取小。 若长度达到 $duration$，取最早的一段即可。否则结束较早的一段不可能再与对方更靠后的段产生更早的可行交，对应指针前进。 排序保证候选按时间推进，双指针每次丢弃已无前途的一段，总比较次数线性。 我们可以将两个人的空闲时间分别排序，然后使用双指针遍历两个数组，找到两个人的空闲时间段的交集，如果交集的长度大于等于 $duration$，则返回交集的起始时间和起始时间加上 $duration$。否则，如果第一个人的空闲时间段的结束时间小于第二个人的空闲时间段的结束时间，我们就移动第一个人的指针，否则移动第二个人的指针。继续遍历，直到找到满足条件的时间段或者遍历结束。
# 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。其中 m 和 n 分别为两个数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1229.Meeting%20Scheduler/README.md
class SolutionV1:
    def minAvailableDuration(
        self, slots1: list[list[int]], slots2: list[list[int]], duration: int
    ) -> list[int]:
        # 1. 先把 slots1 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        slots1.sort()
        slots2.sort()
        m, n = len(slots1), len(slots2)
        i = j = 0
        while i < m and j < n:
            # 2. 样例 1 中的一步  slots1[0][0]=10, i=0, slots2[0][0]=0 → start=10。
            start = max(slots1[i][0], slots2[j][0])
            end = min(slots1[i][1], slots2[j][1])
            if end - start >= duration:
                return [start, start + duration]
            if slots1[i][1] < slots2[j][1]:
                i += 1
            else:
                j += 1
        return []

Solution = SolutionV1



# 解法 2 · 堆
# 时间 O(n) ~ O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/meeting-scheduler.cpp
# Time:  O(n) ~ O(nlogn)
# Space: O(n)

import heapq


class SolutionV2(object):
    def minAvailableDuration(self, slots1, slots2, duration):
        """
        :type slots1: List[List[int]]
        :type slots2: List[List[int]]
        :type duration: int
        :rtype: List[int]
        """
        min_heap = list(filter(lambda slot: slot[1] - slot[0] >= duration, slots1 + slots2))
        heapq.heapify(min_heap)  # Time: O(n)
        while len(min_heap) > 1:
            left = heapq.heappop(min_heap)  # Time: O(logn)
            right = min_heap[0]
            if left[1]-right[0] >= duration:
                return [right[0], right[0]+duration] 
        return []   



# 解法 3 · 堆、排序
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/meeting-scheduler.cpp
import heapq
class SolutionV3(object):
    def minAvailableDuration(self, slots1, slots2, duration):
        """
        :type slots1: List[List[int]]
        :type slots2: List[List[int]]
        :type duration: int
        :rtype: List[int]
        """
        slots1.sort(key = lambda x: x[0])
        slots2.sort(key = lambda x: x[0])
        i, j = 0, 0
        while i < len(slots1) and j < len(slots2):
            left = max(slots1[i][0], slots2[j][0])
            right = min(slots1[i][1], slots2[j][1])
            if left+duration <= right:
                return [left, left+duration]
            if slots1[i][1] < slots2[j][1]:
                i += 1
            else:
                j += 1
        return []
