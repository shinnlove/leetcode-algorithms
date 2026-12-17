# LeetCode 3462 · 提取至多 K 个元素的最大总和 / Maximum Sum With at Most K Elements · Medium
# 配套笔记  ../LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]],[1,2],2] → 7
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #1464
# https://leetcode.cn/problems/maximum-sum-with-at-most-k-elements/
# 贪心 + 优先队列（小根堆）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3462.Maximum%20Sum%20With%20at%20Most%20K%20Elements/README.md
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

# 解法 1 · 贪心 + 优先队列（小根堆）
# 每行至多取 $limits[i]$ 个，总共至多 $k$ 个，求和最大。应优先取全局最大的合法格子。 先在行内排序，只保留该行最大的 $limit$ 个，再在这些候选里选 $k$ 个最大。 小根堆维持当前选中的 $k$ 个数：行内从大到小入堆，堆超过 $k$ 就弹出最小值。堆内之和即答案。
# 时间复杂度 O(nm(log m + log k))，空间复杂度 O(k)。其中 n 和 m 分别为矩阵 grid 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3462.Maximum%20Sum%20With%20at%20Most%20K%20Elements/README.md
class SolutionV1:
    def maxSum(self, grid: list[list[int]], limits: list[int], k: int) -> int:
        pq = []
        for nums, limit in zip(grid, limits):
            # 1. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
            nums.sort()
            for _ in range(limit):
                # 2. 样例 1 中的一步  pq=[], nums=[1,2] → pq=[2]。
                heappush(pq, nums.pop())
                if len(pq) > k:
                    heappop(pq)
        return sum(pq)

Solution = SolutionV1



# 解法 2 · 贪心, 快速选择
# 时间 O(n * m)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-sum-with-at-most-k-elements.cpp
# Time:  O(n * m)
# Space: O(1)

import random


# greedy, quick select
class SolutionV2(object):
    def maxSum(self, grid, limits, k):
        """
        :type grid: List[List[int]]
        :type limits: List[int]
        :type k: int
        :rtype: int
        """
        def nth_element(nums, n, compare=lambda a, b: a < b):
            def tri_partition(nums, left, right, target, compare):
                mid = left
                # 边界自测  令 mid 恰好等于 right，仍会进入循环体。若改变比较符号，最小反例是什么？
                while mid <= right:
                    if nums[mid] == target:
                        mid += 1
                    elif compare(nums[mid], target):
                        nums[left], nums[mid] = nums[mid], nums[left]
                        left += 1
                        mid += 1
                    else:
                        nums[mid], nums[right] = nums[right], nums[mid]
                        right -= 1
                return left, right

            left, right = 0, len(nums)-1
            while left <= right:
                pivot_idx = random.randint(left, right)
                pivot_left, pivot_right = tri_partition(nums, left, right, nums[pivot_idx], compare)
                if pivot_left <= n <= pivot_right:
                    return
                elif pivot_left > n:
                    right = pivot_left-1
                else:  # pivot_right < n.
                    left = pivot_right+1

        candidates = []
        for i in range(len(grid)):
            cnt = min(k, limits[i])
            nth_element(grid[i], cnt-1, lambda a, b: a > b)
            for j in range(cnt):
                candidates.append(grid[i][j])
        nth_element(candidates, k-1, lambda a, b: a > b)
        return sum(candidates[i] for i in range(k))
