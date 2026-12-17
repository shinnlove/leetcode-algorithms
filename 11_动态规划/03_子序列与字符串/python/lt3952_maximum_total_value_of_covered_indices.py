# LeetCode 3952 · 下标覆盖处的最大总和 / Maximum Total Value of Covered Indices · Medium
# 配套笔记  ../LT_3952_动态规划_下标覆盖处的最大总和.md
# 手算样例 1（参数列表 → 参考结果）  [[9,2,6,1],"0101"] → 15
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1727
# https://leetcode.cn/problems/maximum-total-value-of-covered-indices/
# 连续段贪心
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-value-of-covered-indices.cpp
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

# 解法 1 · 连续段贪心
# 每一段连续的 1 连同左邻下标共同竞争位置。最优解仅损失其中最小值；首段没有左邻时用 0 表示空位。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-value-of-covered-indices.cpp
# Time:  O(n)
# Space: O(1)

# greedy
class SolutionV1(object):
    def maxTotal(self, nums, s):
        """
        :type nums: List[int]
        :type s: str
        :rtype: int
        """
        result = i = 0
        while i < len(nums):
            if s[i] == '0':
                # 1. 样例 1 中的一步  i=0 → i=1。
                i += 1
                continue
            result += nums[i-1] if i-1 >= 0 else 0
            mn = nums[i-1] if i-1 >= 0 else 0
            j = i
            while j < len(s) and s[j] == '1':
                result += nums[j]
                # 2. mn 是滚动维护的历史最小值。新候选 nums[j] 不能改进时保留原值。
                mn = min(mn, nums[j])
                j += 1
            result -= mn
            i = j
        return result

Solution = SolutionV1



# 解法 2 · 动态规划
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-value-of-covered-indices.cpp

class SolutionV2(object):
    def maxTotal(self, nums, s):
        """
        :type nums: List[int]
        :type s: str
        :rtype: int
        """
        NEG_INF = float("-inf")
        dp = [NEG_INF]*2
        dp[0] = 0
        for i in range(len(s)):
            new_dp = [NEG_INF]*2
            if s[i] == '0':
                new_dp[0] = max(dp)
            else:
                new_dp[1] = max(dp)+nums[i]
                if i-1 >= 0:
                    new_dp[0] = dp[0]+nums[i-1]
            dp = new_dp
        return max(dp)
