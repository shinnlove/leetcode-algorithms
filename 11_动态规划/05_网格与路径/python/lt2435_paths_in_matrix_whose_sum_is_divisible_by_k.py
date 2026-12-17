# LeetCode 2435 · 矩阵中和能被 K 整除的路径 / Paths in Matrix Whose Sum Is Divisible by K · Hard
# 配套笔记  ../LT_2435_动态规划_矩阵中和能被_K_整除的路径.md
# 手算样例 1（参数列表 → 参考结果）  [[[5,2,4],[3,0,5],[0,7,2]],3] → 2
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #1603
# https://leetcode.cn/problems/paths-in-matrix-whose-sum-is-divisible-by-k/
# 动态规划、自顶向下、自底向上
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2435.Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2435.%20Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K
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
# 只能向右或向下，路径数与格子乘积同阶， $m n ≤ 5× 10^4$、 $k ≤ 50$。需要的是路径和模 $k$ 为 $0$ 的条数，故把余数纳入状态。 令 $f[i][j][r]$ 为走到 $(i,j)$ 且和模 $K$ 为 $r$ 的方案，由上方或左方余数 $r-grid[i][j]$ 转移。起点单独置 $1$。
# 时间复杂度 O(mn × K)，空间复杂度 O(mn × K)。其中 m 和 n 分别是矩阵 grid 的行数和列数，而 K 是题目中的整数 k。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2435.Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K/README.md
class SolutionV1:
    def numberOfPaths(self, grid: list[list[int]], K: int) -> int:
        mod = 10**9 + 7
        m, n = len(grid), len(grid[0])
        f = [[[0] * K for _ in range(n)] for _ in range(m)]
        # 1. 样例 1 中的一步  grid[0][0]=5, K=3 → f[0][0][2]=1。
        f[0][0][grid[0][0] % K] = 1
        for i in range(m):
            for j in range(n):
                for k in range(K):
                    k0 = ((k - grid[i][j] % K) + K) % K
                    if i:
                        f[i][j][k] += f[i - 1][j][k0]
                    if j:
                        f[i][j][k] += f[i][j - 1][k0]
                    f[i][j][k] %= mod
        # 2. 需要交出的状态是 f[m - 1][n - 1][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m - 1][n - 1][0]

# 解法 2 · 自顶向下
# 时间 O(mnk)，空间 O(mnk)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2435.%20Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K
class SolutionV2:
  def numberOfPaths(self, grid: list[list[int]], k: int) -> int:
    MOD = 1_000_000_007
    m = len(grid)
    n = len(grid[0])
    # dp[i][j][sum] := the number of paths to (i, j), where the sum / k == sum
    dp = [[[0] * k for j in range(n)] for i in range(m)]
    dp[0][0][grid[0][0] % k] = 1

    for i in range(m):
      for j in range(n):
        for summ in range(k):
          newSum = (summ + grid[i][j]) % k
          if i > 0:
            dp[i][j][newSum] += dp[i - 1][j][summ]
          if j > 0:
            dp[i][j][newSum] += dp[i][j - 1][summ]
          dp[i][j][newSum] %= MOD

    # 需要交出的状态是 dp[m - 1][n - 1][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
    return dp[m - 1][n - 1][0]

# 解法 3 · 自底向上
# 时间 O(mnk)，空间 O(mnk)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2435.%20Paths%20in%20Matrix%20Whose%20Sum%20Is%20Divisible%20by%20K
class SolutionV3:
  def numberOfPaths(self, grid: list[list[int]], k: int) -> int:
    MOD = 1_000_000_007
    m = len(grid)
    n = len(grid[0])

    @functools.lru_cache(None)
    def dp(i: int, j: int, summ: int) -> int:
      """
      Returns the number of paths to (i, j), where the sum / k == `summ`.
      """
      if i == m or j == n:
        return 0
      if i == m - 1 and j == n - 1:
        return 1 if (summ + grid[i][j]) % k == 0 else 0
      newSum = (summ + grid[i][j]) % k
      return (dp(i + 1, j, newSum) + dp(i, j + 1, newSum)) % MOD

    return dp(0, 0, 0)

Solution = SolutionV1
