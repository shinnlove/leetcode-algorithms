# LeetCode 1444 · 切披萨的方案数 / Number of Ways of Cutting a Pizza · Hard
# 配套笔记  ../LT_1444_动态规划_切披萨的方案数.md
# 手算样例 1（参数列表 → 参考结果）  [["A..","AAA","..."],3] → 3
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #1887
# https://leetcode.cn/problems/number-of-ways-of-cutting-a-pizza/
# 二维前缀和 + 记忆化搜索、记忆化、动态规划、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1444.Number%20of%20Ways%20of%20Cutting%20a%20Pizza/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1444.%20Number%20of%20Ways%20of%20Cutting%20a%20Pizza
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

# 解法 1 · 二维前缀和 + 记忆化搜索
# 每次横切或竖切，且切下的部分必须含苹果。 $rows,cols≤ 50$， $k≤ 10$，枚举切法树会重复计算同一剩余矩形与剩余刀数。 二维前缀和在 $O(1)$ 内判断一块是否含苹果。 $dfs(i,j,k)$ 表示左上角为 $(i,j)$ 的剩余披萨再切 $k$ 刀的方案：枚举合法水平/垂直切线，递归右下块。 $k=0$ 时剩余块有苹果则计 $1$。
# 时间复杂度 O(mnk(m + n))，空间复杂度 O(mnk)。其中 m, n 分别是矩形的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1444.Number%20of%20Ways%20of%20Cutting%20a%20Pizza/README.md
class SolutionV1:
    def ways(self, pizza: list[str], k: int) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int, k: int) -> int:
            if k == 0:
                return int(s[m][n] - s[i][n] - s[m][j] + s[i][j] > 0)
            ans = 0
            for x in range(i + 1, m):
                if s[x][n] - s[i][n] - s[x][j] + s[i][j] > 0:
                    ans += dfs(x, j, k - 1)
            for y in range(j + 1, n):
                if s[m][y] - s[i][y] - s[m][j] + s[i][j] > 0:
                    ans += dfs(i, y, k - 1)
            return ans % mod

        mod = 10**9 + 7
        m, n = len(pizza), len(pizza[0])
        s = [[0] * (n + 1) for _ in range(m + 1)]
        for i, row in enumerate(pizza, 1):
            for j, c in enumerate(row, 1):
                # 2. 样例 1 中的一步  j=1, s[0][1]=0, i=1 → s[1][1]=1。
                s[i][j] = s[i - 1][j] + s[i][j - 1] - s[i - 1][j - 1] + int(c == 'A')
        return dfs(0, 0, k - 1)

# 解法 2 · 记忆化、动态规划、前缀和
# 时间 O(MNk · (M + N))，空间 O(MNk)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1444.%20Number%20of%20Ways%20of%20Cutting%20a%20Pizza
class SolutionV2:
  def ways(self, pizza: list[str], k: int) -> int:
    MOD = 1_000_000_007
    M = len(pizza)
    N = len(pizza[0])
    prefix = [[0] * (N + 1) for _ in range(M + 1)]

    for i in range(M):
      for j in range(N):
        prefix[i + 1][j + 1] = ((pizza[i][j] == 'A') + prefix[i][j + 1] +
                                prefix[i + 1][j] - prefix[i][j])

    def hasApple(row1: int, row2: int, col1: int, col2: int) -> bool:
      """Returns True if pizza[row1..row2)[col1..col2) has apple."""
      return (prefix[row2][col2] - prefix[row1][col2] -
              prefix[row2][col1] + prefix[row1][col1]) > 0

    @functools.lru_cache(None)
    def dp(m: int, n: int, k: int) -> int:
      """Returns the number of ways to cut pizza[m..M)[n..N) with k cuts."""
      if k == 0:
        return 1 if hasApple(m, M, n, N) else 0

      res = 0

      for i in range(m + 1, M):  # Cut horizontally.
        if hasApple(m, i, n, N) and hasApple(i, M, n, N):
          res += dp(i, n, k - 1)

      for j in range(n + 1, N):  # Cut vertically.
        if hasApple(m, M, n, j) and hasApple(m, M, j, N):
          res += dp(m, j, k - 1)

      return res % MOD

    return dp(0, 0, k - 1)

Solution = SolutionV1



# 解法 3 · 动态规划、前缀和
# 推演 dp[i][j][m] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 时间 O(m * n * k * (m + n))，空间 O(m * n * k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-ways-of-cutting-a-pizza.cpp
# Time:  O(m * n * k * (m + n))
# Space: O(m * n * k)

class SolutionV3(object):
    def ways(self, pizza, k):
        """
        :type pizza: List[str]
        :type k: int
        :rtype: int
        """
        MOD = 10**9+7
        prefix = [[0]*len(pizza[0]) for _ in range(len(pizza))]
        for j in reversed(range(len(pizza[0]))):
            accu = 0
            for i in reversed(range(len(pizza))):
                accu += int(pizza[i][j] == 'A')
                prefix[i][j] = (prefix[i][j+1] if (j+1 < len(pizza[0])) else 0) + accu
        dp = [[[0]*k for _ in range(len(pizza[0]))] for _ in range(len(pizza))]
        for i in reversed(range(len(pizza))):
            for j in reversed(range(len(pizza[0]))):
                dp[i][j][0] = 1
                for m in range(1, k):
                    for n in range(i+1, len(pizza)):
                        if prefix[i][j] == prefix[n][j]:
                            continue
                        if prefix[n][j] == 0:
                            break
                        dp[i][j][m] = (dp[i][j][m] + dp[n][j][m-1]) % MOD
                    for n in range(j+1, len(pizza[0])):
                        if prefix[i][j] == prefix[i][n]:
                            continue
                        if prefix[i][n] == 0:
                            break
                        dp[i][j][m] = (dp[i][j][m] + dp[i][n][m-1]) % MOD
        # 需要交出的状态是 dp[0][0][k-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[0][0][k-1]
