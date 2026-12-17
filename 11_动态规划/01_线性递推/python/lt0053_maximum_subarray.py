# LeetCode 53 · 最大子数组和 / Maximum Subarray · Medium
# 11_动态规划 / 01_线性递推 · 全局 #35
# https://leetcode.cn/problems/maximum-subarray/
# Kadane 维护以当前位置结尾的最佳和、分治合并跨中点区间、枚举区间并累计区间和
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/53.%20Maximum%20Subarray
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

# 解法 1 · Kadane 维护以当前位置结尾的最佳和
# We want the maximum sum of a contiguous subarray. Kadane’s Algorithm is based on one simple observation: - if the running sum becomes negative, keeping it will only reduce the sum of any future subarray So whenever the current sum drops below zero, we reset it and start a new subarray from the next element. As we scan the array once, we keep track of: - the best subarray sum ending at the current position - the best subarra…
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray.md
class SolutionV1:
    def maxSubArray(self, nums: List[int]) -> int:
        maxSub, curSum = nums[0], 0
        for num in nums:
            if curSum < 0:
                curSum = 0
            curSum += num
            maxSub = max(maxSub, curSum)
        return maxSub

# 解法 2 · 分治合并跨中点区间
# 完整实现位于本题的 Python 文件。返回处 `return max(dp)` 给出了这一版最终取值的位置。
# 时间 O(nlog n)，空间 O(log n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/53.%20Maximum%20Subarray
class SolutionV2:
  def maxSubArray(self, nums: list[int]) -> int:
    # dp[i] := the maximum sum subarray ending in i
    dp = [0] * len(nums)

    # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
    dp[0] = nums[0]
    for i in range(1, len(nums)):
      dp[i] = max(nums[i], dp[i - 1] + nums[i])

    return max(dp)

# 解法 3 · 枚举区间并累计区间和
# This problem asks us to find the maximum sum of any contiguous subarray. The most straightforward way to think about this is: - try every possible subarray - calculate its sum - keep track of the maximum sum we see A subarray is defined by a start index `i` and an end index `j`. By fixing `i` and expanding `j` to the right, we can compute the sum of all subarrays that start at `i`. This approach is easy to understand and wo…
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray.md
class SolutionV3:
    def maxSubArray(self, nums: List[int]) -> int:
        n, res = len(nums), nums[0]
        for i in range(n):
            cur = 0
            for j in range(i, n):
                cur += nums[j]
                res = max(res, cur)
        return res

Solution = SolutionV1
