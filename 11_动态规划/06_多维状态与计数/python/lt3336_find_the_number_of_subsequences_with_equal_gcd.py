# LeetCode 3336 · 最大公约数相等的子序列数量 / Find the Number of Subsequences With Equal GCD · Hard
# 配套笔记  ../LT_3336_动态规划_最大公约数相等的子序列数量.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 10
# 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
# 11_动态规划 / 06_多维状态与计数 · 全局 #963
# https://leetcode.cn/problems/find-the-number-of-subsequences-with-equal-gcd/
# 记忆化搜索、动态规划、自顶向下
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3336.Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3336.%20Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD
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

# 解法 1 · 记忆化搜索
# 以 dfs(i - 1, j, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 要统计两段不相交子序列 GCD 相等的方案。 $n,M ≤ 200$，按「下标、第一段 GCD、第二段 GCD」记忆化，状态约为 $n M^2$。 每个元素有三种去向：不选、进入第一段、进入第二段，GCD 用 $\gcd(nums[i], ·)$ 更新；空段的 GCD 约定为 $0$。 终点要求两段 GCD 相等。初始调用含两个空段，答案需减 $1$ 后再取模。 我们设计一个函数 $dfs(i, j, k)$，表示考虑数组下标 $0 \sim i$ 的元素，当前第一个子序列的 GCD 为 $j$、第二个子序列的 GCD 为 $k$ 时的方案数。约定空子序列的 GCD 为 $0$，且 $\gcd(x, 0) = x$。
# 时间复杂度 O(nm^2 log m)，空间复杂度 O(nm^2)。其中 n 是数组长度， m 是数组中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3336.Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD/README.md
class SolutionV1:
    def subsequencePairCount(self, nums: list[int]) -> int:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int, k: int) -> int:
            if i < 0:
                return int(j == k)
            return (
                dfs(i - 1, j, k)
                + dfs(i - 1, gcd(nums[i], j), k)
                + dfs(i - 1, j, gcd(nums[i], k))
            ) % mod

        mod = 10**9 + 7
        return (dfs(len(nums) - 1, 0, 0) - 1) % mod

# 解法 2 · 动态规划
# 方法一的递归深度与三维缓存带来额外常数。同一转移可写成滚动数组：处理 $x$ 时用新表 $g$ 接收三种去向。 空间从 $O(n M^2)$ 降为 $O(M^2)$，且避免递归开销。答案仍为对角元之和减 $1$。 跳过 $f[j][k]=0$ 的格子，实际常数往往更小。 我们可以将方法一的记忆化搜索改写为递推形式。 定义 $f[j][k]$ 表示已处理当前元素后，第一个子序列 GCD 为 $j$、第二个子序列 GCD 为 $k$ 的方案数。初始时 $f[0][0] = 1$。
# 时间复杂度 O(nm^2 log m)，空间复杂度 O(m^2)。其中 n 是数组长度， m 是数组中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3336.Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD/README.md
class SolutionV2:
    def subsequencePairCount(self, nums: list[int]) -> int:
        mod = 10**9 + 7
        m = max(nums)
        f = [[0] * (m + 1) for _ in range(m + 1)]
        f[0][0] = 1
        for x in nums:
            g = [[0] * (m + 1) for _ in range(m + 1)]
            for j in range(m + 1):
                for k in range(m + 1):
                    if f[j][k] == 0:
                        continue
                    v = f[j][k]
                    g[j][k] = (g[j][k] + v) % mod
                    gj, gk = gcd(j, x), gcd(k, x)
                    g[gj][k] = (g[gj][k] + v) % mod
                    g[j][gk] = (g[j][gk] + v) % mod
            f = g
        return (sum(f[i][i] for i in range(m + 1)) - 1) % mod

# 解法 3 · 自顶向下
# 时间 O(n · max(nums)^2)，空间 O(n · max(nums)^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3336.%20Find%20the%20Number%20of%20Subsequences%20With%20Equal%20GCD
class SolutionV3:
  def subsequencePairCount(self, nums: list[int]) -> int:
    MOD = 1_000_000_007
    maxNum = max(nums)
    # dp[i][x][y] := number of disjoint pairs `seq1` and `seq2` of
    # nums[0..i - 1], where GCD(seq1) == x and GCD(seq2) == y
    dp = [[[0] * (maxNum + 1)
          for _ in range(maxNum + 1)]
          for _ in range(len(nums) + 1)]
    dp[0][0][0] = 1

    for i, num in enumerate(nums):
      for x in range(maxNum + 1):
        for y in range(maxNum + 1):
          # 1. Skip nums[i].
          dp[i + 1][x][y] += dp[i][x][y]
          dp[i + 1][x][y] %= MOD
          # 2. Pick nums[i] in the first subsequence.
          newX = math.gcd(x, num)
          dp[i + 1][newX][y] += dp[i][x][y]
          dp[i + 1][newX][y] %= MOD
          # 3. Pick nums[i] in the second subsequence.
          newY = math.gcd(y, num)
          dp[i + 1][x][newY] += dp[i][x][y]
          dp[i + 1][x][newY] %= MOD

    return sum(dp[-1][g][g]
               for g in range(1, maxNum + 1)) % MOD

Solution = SolutionV1
