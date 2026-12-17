# LeetCode 63 · 不同路径 II / Unique Paths II · Medium
# 配套笔记  ../LT_0063_动态规划_不同路径_II.md
# 障碍把当前状态清零。
# 手算样例 1（参数列表 → 参考结果）  [[[0,0,0],[0,1,0],[0,0,0]]] → 2
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #145
# https://leetcode.cn/problems/unique-paths-ii/
# 记忆化搜索、动态规划、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0063.Unique%20Paths%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-paths-ii.md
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
# 以 dfs(i + 1, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 与「不同路径」相同，每步只能向下或向右。若直接递归搜索， $m, n ≤ 100$ 时同一格子会被反复展开，时间无法接受；网格中还有障碍，第一行、第一列也不再处处可达。 从 $(i, j)$ 出发，越界或遇到障碍则路径数为 $0$，到达终点则为 $1$，否则等于向下、向右两支之和。为 $dfs(i, j)$ 加上记忆化后，每个格子只计算一次，时间与空间均为 $O(mn)$。 我们设计一个函数 $dfs(i, j)$ 表示从网格 $(i, j)$ 到网格 $(m - 1, n - 1)$ 的路径数。其中 $m$ 和 $n$ 分别是网格的行数和列数。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0063.Unique%20Paths%20II/README.md
class SolutionV1:
    def uniquePathsWithObstacles(self, obstacleGrid: list[list[int]]) -> int:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> int:
            if i >= m or j >= n or obstacleGrid[i][j]:
                return 0
            if i == m - 1 and j == n - 1:
                return 1
            return dfs(i + 1, j) + dfs(i, j + 1)

        m, n = len(obstacleGrid), len(obstacleGrid[0])
        return dfs(0, 0)

# 解法 2 · 动态规划
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一记忆化后渐近复杂度已是 $O(mn)$，但仍依赖递归，调用栈较深，常系数也更大。障碍会切断边界上的通路，第一行与第一列不再整段为 $1$，自底向上按依赖顺序填表即可避开递归，并自然处理障碍格。 我们可以使用动态规划的方法，定义一个二维数组 $f$，其中 $f[i][j]$ 表示从网格 $(0,0)$ 到网格 $(i,j)$ 的路径数。 我们首先初始化 $f$ 的第一列和第一行的所有值，然后遍历其它行和列，有两种情况： - 若 $obstacleGrid[i][j] = 1$，说明路径数为 $0$，那么 $f[i][j] = 0$； - 若 $obstacleGrid[i][j] = 0$，则 $f[i][j] = f[i - 1][j] + f[i][j - 1]$。 最后返回 $f[m - 1][n - 1]$ 即可。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0063.Unique%20Paths%20II/README.md
class SolutionV2:
    def uniquePathsWithObstacles(self, obstacleGrid: list[list[int]]) -> int:
        m, n = len(obstacleGrid), len(obstacleGrid[0])
        f = [[0] * n for _ in range(m)]
        for i in range(m):
            if obstacleGrid[i][0] == 1:
                break
            f[i][0] = 1
        for j in range(n):
            if obstacleGrid[0][j] == 1:
                break
            f[0][j] = 1
        for i in range(1, m):
            for j in range(1, n):
                if obstacleGrid[i][j] == 0:
                    f[i][j] = f[i - 1][j] + f[i][j - 1]
        # 需要交出的状态是 f[-1][-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[-1][-1]

# 解法 3 · 动态规划 (自顶向下)
# 以 dfs(r, c) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# We want to count all possible paths from the top-left corner to the bottom-right corner, but some cells are blocked by obstacles. At any cell, we can only move right or down. This naturally leads to a recursive approach: the number of paths from a cell equals the sum of paths from the cell below and the cell to the right. If we hit an obstacle or go out of bounds, that path contributes `0`. Since many subproblems overlap (t…
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-paths-ii.md
class SolutionV3:
    def uniquePathsWithObstacles(self, grid: List[List[int]]) -> int:
        M, N = len(grid), len(grid[0])
        dp = {(M - 1, N - 1): 1}

        def dfs(r, c):
            if r == M or c == N or grid[r][c]:
                return 0
            if (r, c) in dp:
                # 需要交出的状态是 dp[(r, c)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[(r, c)]
            dp[(r, c)] = dfs(r + 1, c) + dfs(r, c + 1)
            return dp[(r, c)]

        return dfs(0, 0)

Solution = SolutionV1
