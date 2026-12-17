# LeetCode 1671 · 得到山形数组的最少删除次数 / Minimum Number of Removals to Make Mountain Array · Hard
# 配套笔记  ../LT_1671_动态规划_得到山形数组的最少删除次数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,1]] → 0
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1829
# https://leetcode.cn/problems/minimum-number-of-removals-to-make-mountain-array/
# 动态规划、动态规划、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1671.Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1671.%20Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array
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

# 解法 1 · 动态规划
# 山形数组在峰两侧严格升降。删最少元素等于留下最长山形子序列。 $n ≤ 1000$，可对每个峰算左侧 LIS 与右侧 LDS。 $left[i]$、 $right[i]$ 分别为以 $i$ 结尾的最长上升、以 $i$ 开头的最长下降；峰须满足两者都大于 $1$。 最少删除为 $n-max(left[i]+right[i]-1)$。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1671.Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array/README.md
class SolutionV1:
    def minimumMountainRemovals(self, nums: list[int]) -> int:
        n = len(nums)
        # 1. 样例 1 中的一步  n=3 → left=[1,1,1]。
        left = [1] * n
        right = [1] * n
        for i in range(1, n):
            for j in range(i):
                if nums[i] > nums[j]:
                    left[i] = max(left[i], left[j] + 1)
        for i in range(n - 2, -1, -1):
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                if nums[i] > nums[j]:
                    right[i] = max(right[i], right[j] + 1)
        return n - max(a + b - 1 for a, b in zip(left, right) if a > 1 and b > 1)

# 解法 2 · 动态规划、二分查找
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1671.%20Minimum%20Number%20of%20Removals%20to%20Make%20Mountain%20Array
class SolutionV2:
  def minimumMountainRemovals(self, nums: list[int]) -> int:
    left = self._lengthOfLIS(nums)
    right = self._lengthOfLIS(nums[::-1])[::-1]
    maxMountainSeq = 0

    for l, r in zip(left, right):
      if l > 1 and r > 1:
        # maxMountainSeq 是滚动维护的历史最大值。新候选 l + r - 1 不能改进时保留原值。
        maxMountainSeq = max(maxMountainSeq, l + r - 1)

    return len(nums) - maxMountainSeq

  # Similar to 300. Longest Increasing Subsequence
  def _lengthOfLIS(self, nums: list[int]) -> list[int]:
    # tails[i] := the minimum tail of all the increasing subsequences having
    # length i + 1
    tails = []
    # dp[i] := the length of LIS ending in nums[i]
    dp = []
    for num in nums:
      if not tails or num > tails[-1]:
        tails.append(num)
      else:
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        tails[bisect.bisect_left(tails, num)] = num
      dp.append(len(tails))
    return dp

Solution = SolutionV1



# 解法 3 · 二分查找
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-removals-to-make-mountain-array.cpp
# Time:  O(nlogn)
# Space: O(n)

import bisect


class SolutionV3(object):
    def minimumMountainRemovals(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        left_lis_len = [0]*len(nums)
        lis = []
        for i in range(len(nums)-1):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect.bisect_left(lis, nums[i])
            if j == len(lis):
                lis.append(nums[i])
            else:
                lis[j] = nums[i]
            left_lis_len[i] = j
        max_len = 0
        lis = []
        for i in reversed(range(1, len(nums))):
            # 1. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            j = bisect.bisect_left(lis, nums[i])
            if j == len(lis):
                lis.append(nums[i])
            else:
                lis[j] = nums[i]
            if i < len(nums)-1:
                # 2. max_len 是滚动维护的历史最大值。新候选 left_lis_len[i]+j 不能改进时保留原值。
                max_len = max(max_len, left_lis_len[i]+j)
        return len(nums) - (1+max_len)
