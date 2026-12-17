# LeetCode 3651 · 带传送的最小路径成本 / Minimum Cost Path with Teleportations · Hard
# 配套笔记  ../LT_3651_动态规划_带传送的最小路径成本.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,3,3],[2,5,4],[4,3,5]],2] → 7
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #1049
# https://leetcode.cn/problems/minimum-cost-path-with-teleportations/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3651.Minimum%20Cost%20Path%20with%20Teleportations/README.md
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
# 除向右、向下付格子代价外，还可从值较大的格子传送到值较小的格子，至多 $k$ 次。状态须带剩余传送次数。 $f[t][i][j]$ 为使用 $t$ 次传送到达 $(i,j)$ 的最小代价。 $t=0$ 时只做网格转移。传送要求起点值不小于终点，按值从大到小扫描，把上一层到达同值或更大值格子的最小代价赋给本层。 赋值后再做一次右下转移，使传送后仍可继续走路。答案取各 $t$ 下终点代价的最小者。 我们定义 $f[t][i][j]$ 表示使用了 $t$ 次传送到达单元格 $(i, j)$ 的最小成本，初始时 $f[0][0][0] = 0$，其余状态均为无穷大。 接下来，我们需要初始化 $f[0][i][j]$，在没有使用传送的情况下，我们只能通过向右或向下移动到达单元格 $(i, j)$。
# 时间复杂度 O(mn(k + log mn))，空间复杂度 O(kmn)。其中 m 和 n 分别是网格的行数和列数，而 k 是允许的最大传送次数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3651.Minimum%20Cost%20Path%20with%20Teleportations/README.md
class SolutionV1:
    def minCost(self, grid: list[list[int]], k: int) -> int:
        m, n = len(grid), len(grid[0])
        f = [[[inf] * n for _ in range(m)] for _ in range(k + 1)]
        f[0][0][0] = 0
        for i in range(m):
            for j in range(n):
                if i:
                    # 1. 写入 f[0][i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[0][i][j] = min(f[0][i][j], f[0][i - 1][j] + grid[i][j])
                if j:
                    # 2. 样例 1 中的一步  j=1, f[0][0][1]=inf, i=0 → f[0][0][1]=3。
                    f[0][i][j] = min(f[0][i][j], f[0][i][j - 1] + grid[i][j])
        g = defaultdict(list)
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                g[x].append((i, j))
        keys = sorted(g, reverse=True)
        for t in range(1, k + 1):
            mn = inf
            for key in keys:
                pos = g[key]
                for i, j in pos:
                    # 3. mn 是滚动维护的历史最小值。新候选 f[t - 1][i][j] 不能改进时保留原值。
                    mn = min(mn, f[t - 1][i][j])
                for i, j in pos:
                    f[t][i][j] = mn
            for i in range(m):
                for j in range(n):
                    if i:
                        # 4. 写入 f[t][i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[t][i][j] = min(f[t][i][j], f[t][i - 1][j] + grid[i][j])
                    if j:
                        f[t][i][j] = min(f[t][i][j], f[t][i][j - 1] + grid[i][j])
        return min(f[t][m - 1][n - 1] for t in range(k + 1))

Solution = SolutionV1



# 解法 2 · 动态规划, 前缀和
# 推演 dp[r][c] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 时间 O(k * (m * n + r))，空间 O(m * n + r)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-cost-path-with-teleportations.cpp
# Time:  O(k * (m * n + r))
# Space: O(m * n + r)

# dp, prefix sum
class SolutionV2(object):
    def minCost(self, grid, k):
        """
        :type grid: List[List[int]]
        :type k: int
        :rtype: int
        """
        m = len(grid)
        n = len(grid[0])
        dp = [[float("inf")]*n for _ in range(m)]
        dp[-1][-1] = 0
        mx = max(max(row) for row in grid)
        prefix = [float("inf")]*(mx+1)
        for i in range(k+1):
            for r in reversed(range(m)):
                for c in reversed(range(n)):
                    if r+1 < m:
                        if dp[r+1][c]+grid[r+1][c] < dp[r][c]:
                            dp[r][c] = dp[r+1][c]+grid[r+1][c]
                    if c+1 < n:
                        if dp[r][c+1]+grid[r][c+1] < dp[r][c]:
                            dp[r][c] = dp[r][c+1]+grid[r][c+1]
                    if prefix[grid[r][c]] < dp[r][c]:
                        dp[r][c] = prefix[grid[r][c]]
            for r in range(m):
                for c in range(n):
                    if dp[r][c] < prefix[grid[r][c]]:
                        prefix[grid[r][c]] = dp[r][c]
            for i in range(mx):
                if prefix[i] < prefix[i+1]:
                    prefix[i+1] = prefix[i]
        # 需要交出的状态是 dp[0][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[0][0]


