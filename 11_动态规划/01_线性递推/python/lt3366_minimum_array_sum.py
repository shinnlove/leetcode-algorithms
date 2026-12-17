# LeetCode 3366 · 最小数组和 / Minimum Array Sum · Medium
# 配套笔记  ../LT_3366_动态规划_最小数组和.md
# 手算样例 1（参数列表 → 参考结果）  [[2,8,3,19,3],3,1,1] → 23
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1441
# https://leetcode.cn/problems/minimum-array-sum/
# 动态规划、自顶向下、自底向上
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3366.Minimum%20Array%20Sum/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3366.%20Minimum%20Array%20Sum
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
# 对每个数可使用「除二向上取整」与「减 $d$」两种操作，次数分别不超过 $op1,op2$，求最小数组和。 $n ≤ 100$，三维 DP 可行。 $f[i][j][k]$ 为处理前 $i$ 个数、用了 $j$ 次操作一与 $k$ 次操作二的最小和。单个数还可两种操作连用，顺序不同结果不同，需都枚举。 答案为最后一层所有 $(j,k)$ 的最小值。
# 时间复杂度 O(n op1 op2)，空间复杂度 O(n op1 op2)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3366.Minimum%20Array%20Sum/README.md
class SolutionV1:
    def minArraySum(self, nums: list[int], d: int, op1: int, op2: int) -> int:
        n = len(nums)
        f = [[[inf] * (op2 + 1) for _ in range(op1 + 1)] for _ in range(n + 1)]
        f[0][0][0] = 0
        for i, x in enumerate(nums, 1):
            for j in range(op1 + 1):
                for k in range(op2 + 1):
                    # 1. 样例 1 中的一步  k=0, f[0][0][0]=0, i=1 → f[1][0][0]=2。
                    f[i][j][k] = f[i - 1][j][k] + x
                    if j > 0:
                        # 2. 写入 f[i][j][k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j][k] = min(f[i][j][k], f[i - 1][j - 1][k] + (x + 1) // 2)
                    if k > 0 and x >= d:
                        f[i][j][k] = min(f[i][j][k], f[i - 1][j][k - 1] + (x - d))
                    if j > 0 and k > 0:
                        y = (x + 1) // 2
                        if y >= d:
                            f[i][j][k] = min(f[i][j][k], f[i - 1][j - 1][k - 1] + y - d)
                        if x >= d:
                            f[i][j][k] = min(
                                f[i][j][k], f[i - 1][j - 1][k - 1] + (x - d + 1) // 2
                            )
        ans = inf
        for j in range(op1 + 1):
            for k in range(op2 + 1):
                # 3. ans 是滚动维护的历史最小值。新候选 f[n][j][k] 不能改进时保留原值。
                ans = min(ans, f[n][j][k])
        return ans

# 解法 2 · 自顶向下
# 推演 dp[n][i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 时间 O(k · op1 · op2)，空间 O(k · op1 · op2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3366.%20Minimum%20Array%20Sum
class SolutionV2:
  def minArraySum(self, nums: list[int], k: int, op1: int, op2: int) -> int:
    n = len(nums)
    # dp[i][j][k] := the minimum sum of nums[i..n - 1] with j operations of op1
    # and k operations of op2
    dp = [[[math.inf] * (op2 + 1)
          for _ in range(op1 + 1)]
          for _ in range(n + 1)]

    # Base case: When index reaches the end of the array, the result is 0.
    for i in range(op1 + 1):
      for j in range(op2 + 1):
        dp[n][i][j] = 0

    for i in range(n - 1, -1, -1):
      for o1 in range(op1 + 1):
        for o2 in range(op2 + 1):
          summ = nums[i] + dp[i + 1][o1][o2]
          if o1 > 0:
            summ = min(summ, (nums[i] + 1) // 2 + dp[i + 1][o1 - 1][o2])
          if o2 > 0 and nums[i] >= k:
            summ = min(summ, nums[i] - k + dp[i + 1][o1][o2 - 1])
          if o1 > 0 and o2 > 0:
            if (nums[i] + 1) // 2 >= k:
              summ = min(summ,
                         (nums[i] + 1) // 2 - k + dp[i + 1][o1 - 1][o2 - 1])
            if nums[i] >= k:
              summ = min(summ,
                         (nums[i] - k + 1) // 2 + dp[i + 1][o1 - 1][o2 - 1])
          dp[i][o1][o2] = summ

    # 需要交出的状态是 dp[0][op1][op2]。从这一格反推，检查最小输入时是否已经填入了正确初值。
    return dp[0][op1][op2]

# 解法 3 · 自底向上
# 时间 O(k · op1 · op2)，空间 O(k · op1 · op2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3366.%20Minimum%20Array%20Sum
class SolutionV3:
  def minArraySum(self, nums: list[int], k: int, op1: int, op2: int) -> int:
    @functools.lru_cache(None)
    def dp(i: int, op1: int, op2: int) -> int:
      """
      Returns the minimum sum of nums[i..n - 1] with `op1` operations of op1 and
      `op2` operations of op2.
      """
      if i == len(nums):
        return 0
      res = nums[i] + dp(i + 1, op1, op2)
      # 边界自测  令 op1 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
      if op1 > 0:
        res = min(res, (nums[i] + 1) // 2 + dp(i + 1, op1 - 1, op2))
      if op2 > 0 and nums[i] >= k:
        res = min(res, nums[i] - k + dp(i + 1, op1, op2 - 1))
      if op1 > 0 and op2 > 0:
        if (nums[i] + 1) // 2 >= k:
          res = min(res, (nums[i] + 1) // 2 - k + dp(i + 1, op1 - 1, op2 - 1))
        if nums[i] >= k:
          res = min(res, (nums[i] - k + 1) // 2 + dp(i + 1, op1 - 1, op2 - 1))
      return res

    return dp(0, op1, op2)

Solution = SolutionV1
