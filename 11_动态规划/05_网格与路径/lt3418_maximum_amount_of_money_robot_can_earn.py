# LeetCode 3418 · 机器人可以获得的最大金币数 / Maximum Amount of Money Robot Can Earn · Medium
# 11_动态规划 / 05_网格与路径 · 全局 #1697
# https://leetcode.cn/problems/maximum-amount-of-money-robot-can-earn/
# 记忆化搜索、动态规划、二、1:1 翻译成递推
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3418.Maximum%20Amount%20of%20Money%20Robot%20Can%20Earn/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3418.%20Maximum%20Amount%20of%20Money%20Robot%20Can%20Earn
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/b/README.md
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
# 机器人从左上走到右下，只能向右或向下，并至多感化两次强盗（把负格当作 $0$）。网格 $500× 500$，若再乘上感化次数，状态量约为 $500× 500× 3$，记忆化可行。 朴素路径计数不含「在此格是否动用一次感化」这一维，会把不同剩余次数的最优混在一起。 状态 $(i,j,k)$ 表示从该格出发、仍可感化 $k$ 次的最大收益。转移先加上本格金币再走向下或右；若本格为负且 $k>0$，还可不取本格金币并消耗一次感化。终点按剩余次数决定是否把负数抬成 $0$。
# 时间复杂度 O(mnk)，空间复杂度 O(mnk)。其中 m 和 n 分别是二维数组 coins 的行数和列数，而 k 是感化机会的状态数，本题中 k = 3。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3418.Maximum%20Amount%20of%20Money%20Robot%20Can%20Earn/README.md
class SolutionV1:
    def maximumAmount(self, coins: list[list[int]]) -> int:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(i: int, j: int, k: int) -> int:
            if i >= m or j >= n:
                return -inf
            if i == m - 1 and j == n - 1:
                return max(coins[i][j], 0) if k else coins[i][j]
            ans = coins[i][j] + max(dfs(i + 1, j, k), dfs(i, j + 1, k))
            if coins[i][j] < 0 and k:
                ans = max(ans, dfs(i + 1, j, k - 1), dfs(i, j + 1, k - 1))
            return ans

        m, n = len(coins), len(coins[0])
        ans = dfs(0, 0, 2)
        dfs.cache_clear()
        return ans

# 解法 2 · 动态规划
# 完整实现位于本题的 Python 文件。返回处 `return max(dp[-1][-1])` 给出了这一版最终取值的位置。
# 时间 O(mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3418.%20Maximum%20Amount%20of%20Money%20Robot%20Can%20Earn
class SolutionV2:
  def maximumAmount(self, coins: list[list[int]]) -> int:
    m = len(coins)
    n = len(coins[0])
    # dp[i][j][k] := the maximum profit at position (i, j) with k remaining
    # neutralizations
    dp = [[[-math.inf] * 4 for _ in range(n)] for _ in range(m)]

    # Base case: the robot starts at the top-left corner.
    # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
    dp[0][0][2] = coins[0][0]
    if coins[0][0] < 0:
      dp[0][0][1] = 0  # Neutralize the robber.

    for i in range(m):
      for j in range(n):
        for k in range(3):  # for each number of remaining neutralizations
          if i > 0:
            dp[i][j][k] = max(dp[i][j][k],
                              dp[i - 1][j][k] + coins[i][j],
                              dp[i - 1][j][k + 1])
          if j > 0:
            dp[i][j][k] = max(dp[i][j][k],
                              dp[i][j - 1][k] + coins[i][j],
                              dp[i][j - 1][k + 1])

    return max(dp[-1][-1])

# 解法 3 · 二、1:1 翻译成递推
# - 时间复杂度：$O(mn)$，其中 $m$ 和 $n$ 分别为 $coins$ 的行数和列数。由于每个状态只会计算一次，动态规划的时间复杂度 $=$ 状态个数 $×$ 单个状态的计算时间。本题状态个数等于 $O(mn)$，单个状态的计算时间为 $O(1)$，所以总的时间复杂度为 $O(mn)$。 - 空间复杂度：$O(mn)$。保存多少状态，就需要多少空间。 1:1 地把记忆化搜索翻译成递推，见 讲解。 代码实现时，可以把 $f[0][1][k]$ 初始化成 $0$，这样我们无需单独计算 $f[1][1]$。
# 时间复杂度：O(mn)，其中 m 和 n 分别为 coins 的行数和列数。 空间复杂度：O(mn)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/b/README.md
class SolutionV3:
    def maximumAmount(self, coins: List[List[int]]) -> int:
        m, n = len(coins), len(coins[0])
        f = [[[-inf] * 3 for _ in range(n + 1)] for _ in range(m + 1)]
        f[0][1] = [0] * 3
        for i, row in enumerate(coins):
            for j, x in enumerate(row):
                f[i + 1][j + 1][0] = max(f[i + 1][j][0], f[i][j + 1][0]) + x
                f[i + 1][j + 1][1] = max(f[i + 1][j][1] + x, f[i][j + 1][1] + x,
                                         f[i + 1][j][0], f[i][j + 1][0])
                f[i + 1][j + 1][2] = max(f[i + 1][j][2] + x, f[i][j + 1][2] + x,
                                         f[i + 1][j][1], f[i][j + 1][1])
        return f[m][n][2]

Solution = SolutionV1
