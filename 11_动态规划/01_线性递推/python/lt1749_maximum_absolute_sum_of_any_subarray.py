# LeetCode 1749 · 任意子数组和的绝对值的最大值 / Maximum Absolute Sum of Any Subarray · Medium
# 配套笔记  ../LT_1749_动态规划_任意子数组和的绝对值的最大值.md
# 手算样例 1（参数列表 → 参考结果）  [[1,-3,2,3,-4]] → 5
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #670
# https://leetcode.cn/problems/maximum-absolute-sum-of-any-subarray/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1749.Maximum%20Absolute%20Sum%20of%20Any%20Subarray/README.md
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
# 子数组和的绝对值最大，等于最大子段和与最小子段和绝对值之中的较大者。 Kadane 同时维护以当前位置结尾的最大和 $f$ 与最小和 $g$，答案取 $f$ 与 $|g|$ 的全程最大。 我们定义 $f[i]$ 表示以 $nums[i]$ 结尾的子数组的和的最大值，定义 $g[i]$ 表示以 $nums[i]$ 结尾的子数组的和的最小值。那么 $f[i]$ 和 $g[i]$ 的状态转移方程如下： $$ \begin{aligned} f[i] &= max(f[i - 1], 0) + nums[i] \\ g[i] &= min(g[i - 1], 0) + nums[i] \end{aligned} $$ 最后答案为 $max(f[i], |g[i]|)$ 的最大值。
# 由于 f[i] 和 g[i] 只与 f[i - 1] 和 g[i - 1] 有关，因此我们可以使用两个变量代替数组，将空间复杂度降低到 O(1)。 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1749.Maximum%20Absolute%20Sum%20of%20Any%20Subarray/README.md
class SolutionV1:
    def maxAbsoluteSum(self, nums: list[int]) -> int:
        f = g = 0
        ans = 0
        for x in nums:
            # 1. 样例 1 中的一步  f=0, x=1 → f=1。
            f = max(f, 0) + x
            g = min(g, 0) + x
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, f, abs(g))
        return ans

Solution = SolutionV1



# 解法 2 · Kadane's
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1749.%20Maximum%20Absolute%20Sum%20of%20Any%20Subarray
class SolutionV2:
  def maxAbsoluteSum(self, nums):
    summ = 0
    maxPrefix = 0
    minPrefix = 0

    for num in nums:
      summ += num
      # maxPrefix 是滚动维护的历史最大值。新候选 summ 不能改进时保留原值。
      maxPrefix = max(maxPrefix, summ)
      minPrefix = min(minPrefix, summ)

    return maxPrefix - minPrefix
