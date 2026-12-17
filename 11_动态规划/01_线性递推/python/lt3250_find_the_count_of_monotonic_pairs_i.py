# LeetCode 3250 · 单调数组对的数目 I / Find the Count of Monotonic Pairs I · Hard
# 配套笔记  ../LT_3250_动态规划_单调数组对的数目_I.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,2]] → 4
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1922
# https://leetcode.cn/problems/find-the-count-of-monotonic-pairs-i/
# 动态规划 + 前缀和优化、动态规划、前缀和优化 DP
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3250.Find%20the%20Count%20of%20Monotonic%20Pairs%20I/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3250.%20Find%20the%20Count%20of%20Monotonic%20Pairs%20I
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/410/d/README.md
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

# 解法 1 · 动态规划 + 前缀和优化
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 要把 $nums[i]$ 拆成 $arr1[i]+arr2[i]$，且 $arr1$ 不降、 $arr2$ 不升。 $n≤ 2000$、 $nums[i]≤ 50$，若每位枚举拆法再校验则指数。状态可取「考虑到 $i$ 且 $arr1[i]=j$」。 $arr1$ 不降要求上一值 $j'≤ j$； $arr2$ 不升给出 $j'≤ j+nums[i-1]-nums[i]$。右端是一段前缀，对 $f[i-1]$ 做前缀和后 $O(1)$ 转移。答案为最后一行合法 $j$ 之和。
# 时间复杂度 O(nm)，空间复杂度 O(nm)。其中 n 表示数组 nums 的长度，而 m 表示数组 nums 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3250.Find%20the%20Count%20of%20Monotonic%20Pairs%20I/README.md
class SolutionV1:
    def countOfPairs(self, nums: list[int]) -> int:
        mod = 10**9 + 7
        n, m = len(nums), max(nums)
        # 样例 1 中的一步  m=3, n=3 → f=[[0,0,0,0],[0,0,0,0],[0,0,0,0]]。
        f = [[0] * (m + 1) for _ in range(n)]
        for j in range(nums[0] + 1):
            f[0][j] = 1
        for i in range(1, n):
            s = list(accumulate(f[i - 1]))
            for j in range(nums[i] + 1):
                k = min(j, j + nums[i - 1] - nums[i])
                if k >= 0:
                    f[i][j] = s[k] % mod
        return sum(f[-1][: nums[-1] + 1]) % mod

# 解法 2 · 动态规划
# 时间 O(n · max(nums))，空间 O(n · max(nums))
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3250.%20Find%20the%20Count%20of%20Monotonic%20Pairs%20I
class SolutionV2:
  def countOfPairs(self, nums: list[int]) -> int:
    MOD = 1_000_000_007
    MAX = 1000
    n = len(nums)
    # dp[i][num] := the number of valid ways to fill the arrays up to index i
    # with arr1[i] = num
    dp = [[0] * (MAX + 1) for _ in range(n)]

    for num in range(nums[0] + 1):
      dp[0][num] = 1

    for i in range(1, n):
      ways = 0
      prevNum = 0
      # To satisfy arr1, prevNum <= num.
      # To satisfy arr2, nums[i - 1] - prevNum >= nums[i] - num.
      #               => prevNum <= min(num, num - (nums[i] - nums[i - 1])).
      # As we move from `num` to `num + 1`, the range of valid `prevNum` values
      # becomes prevNum <= min(num + 1, num + 1 - (nums[i] - nums[i - 1])).
      # Since the range of `prevNum` can only increase by at most 1, there's
      # no need to iterate through all possible values of `prevNum`. We can
      # simply increment `prevNum` by 1 if it meets the condition.
      for num in range(nums[i] + 1):
        if prevNum <= min(num, num - (nums[i] - nums[i - 1])):
          ways = (ways + dp[i - 1][prevNum]) % MOD
          prevNum += 1
        dp[i][num] = ways

    return sum(dp[n - 1]) % MOD


Solution = SolutionV1
