# LeetCode 3785 · 避免禁用值的最小交换次数 / Minimum Swaps to Avoid Forbidden Values · Hard
# 配套笔记  ../LT_3785_贪心_避免禁用值的最小交换次数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[3,2,1]] → 1
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1809
# https://leetcode.cn/problems/minimum-swaps-to-avoid-forbidden-values/
# 多数投票与冲突配对
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-swaps-to-avoid-forbidden-values.cpp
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

# 解法 1 · 多数投票与冲突配对
# 先只在冲突位置确定可能的多数值，再判断非冲突位置能否替它吸收多余冲突。一次交换最多处理两个坏位置，也最多处理一个这个多数值的冲突。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-swaps-to-avoid-forbidden-values.cpp
# Time:  O(n)
# Space: O(1)

# boyer-moore majority vote algorithm, greedy
class SolutionV1(object):
    def minSwaps(self, nums, forbidden):
        """
        :type nums: List[int]
        :type forbidden: List[int]
        :rtype: int
        """
        def boyer_moore_majority_vote(arr):
            result, cnt = None, 0
            for x in arr:
                if not cnt:
                    # 1. 样例 1 中的一步  x=2 → result=2。
                    result = x
                if x == result:
                    # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
                else:
                    cnt -= 1
            return result

        m = boyer_moore_majority_vote((nums[i] for i in range(len(nums)) if nums[i] == forbidden[i]))
        cnt = cnt_m = bal = 0
        for i in range(len(nums)):
            if nums[i] != forbidden[i]:
                if nums[i] != m != forbidden[i]:
                    bal += 1
                continue
            cnt += 1
            if nums[i] != m:
                bal += 1
            else:
                bal -= 1
                cnt_m += 1
        return max(cnt_m, (cnt+1)//2) if bal >= 0 else -1


# Time:  O(n)
# Space: O(n)
import collections


# freq table, greedy

Solution = SolutionV1



# 解法 2 · 频数表, 贪心
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-swaps-to-avoid-forbidden-values.cpp

class SolutionV2(object):
    def minSwaps(self, nums, forbidden):
        """
        :type nums: List[int]
        :type forbidden: List[int]
        :rtype: int
        """
        cnt1 = collections.defaultdict(int)
        for x in nums:
            # 1. cnt1 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt1[x] += 1
        cnt2 = collections.defaultdict(int)
        for x in forbidden:
            # 2. cnt2 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt2[x] += 1
        if any(cnt1[k]+cnt2[k] > len(nums) for k in cnt1.keys()):
            return -1
        cnt3 = collections.defaultdict(int)
        cnt = cnt_m = 0
        for i in range(len(nums)):
            if nums[i] != forbidden[i]:
                continue
            # 3. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            cnt += 1
            cnt3[nums[i]] += 1
            cnt_m = max(cnt_m, cnt3[nums[i]])
        return max(cnt_m, (cnt+1)//2)
