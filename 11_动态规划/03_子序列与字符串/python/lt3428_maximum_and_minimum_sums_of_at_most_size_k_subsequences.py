# LeetCode 3428 · 最多 K 个元素的子序列的最值之和 / Maximum and Minimum Sums of at Most Size K Subsequences · Medium
# 配套笔记  ../LT_3428_动态规划_最多_K_个元素的子序列的最值之和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3],2] → 24
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1763
# https://leetcode.cn/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/
# 排序
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3428.%20Maximum%20and%20Minimum%20Sums%20of%20at%20Most%20Size%20K%20Subsequences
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
# 时间 O(nk)，空间 O(nk)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3428.%20Maximum%20and%20Minimum%20Sums%20of%20at%20Most%20Size%20K%20Subsequences
class SolutionV1:
  def minMaxSums(self, nums: list[int], k: int) -> int:
    # In a sorted array, nums[i] will be
    #   1. The maximum for subsequences formed by nums[0..i].
    #   2. The minimum for subsequences formed by nums[i..n - 1].
    #
    # The number of times nums[i] is the maximum is the same as the number of
    # times nums[n - 1 - i] is the minimum, due to the symmetry in subsequences
    # derived from the sorted order.
    #
    # To calculate the contribution of nums[i], we need to find the number of
    # ways to select at most (k - 1) elements from the range of indices where
    # nums[i] is the smallest or nums[n - 1 - i] is the largest.
    MOD = 1_000_000_007
    n = len(nums)

    def getComb(n: int, k: int) -> list[list[int]]:
      """C(n, k) = C(n - 1, k) + C(n - 1, k - 1)"""
      # 1. 样例 1 中的一步  k=1, n=3 → comb=[[0,0],[0,0],[0,0],[0,0]]。
      comb = [[0] * (k + 1) for _ in range(n + 1)]
      for i in range(n + 1):
        comb[i][0] = 1
      for i in range(1, n + 1):
        for j in range(1, k + 1):
          comb[i][j] = (comb[i - 1][j] + comb[i - 1][j - 1]) % MOD
      return comb

    comb = getComb(n, k - 1)
    ans = 0

    # 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    nums.sort()

    # i: available numbers from the left of nums[i] or
    #    available numbers from the right of nums[-1 - i]
    for i in range(n):
      count = 0
      for j in range(k):  # selected numbers
        count = (count + comb[i][j]) % MOD
      ans += nums[i] * count
      ans += nums[-1 - i] * count
      ans %= MOD

    return ans


Solution = SolutionV1
