# LeetCode 931 · 下降路径最小和 / Minimum Falling Path Sum · Medium
# 配套笔记  ../LT_0931_动态规划_下降路径最小和.md
# 每步可走到下一行相邻三列。
# 手算样例 1（参数列表 → 参考结果）  [[[2,1,3],[6,5,4],[7,8,9]]] → 13
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #412
# https://leetcode.cn/problems/minimum-falling-path-sum/
# 动态规划（滚动数组）、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0931.Minimum%20Falling%20Path%20Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum.md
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

# 解法 1 · 动态规划（滚动数组）
# 下降路径每步只能走到下一行相邻三列， $n≤ 100$。枚举全部路径不可行。到达 $(i,j)$ 的最小和只依赖上一行 $j-1,j,j+1$。逐行递推，并用一维数组滚动，空间降为 $O(n)$。 定义 $f[i][j]$ 表示从第一行下降到第 $i$ 行第 $j$ 列的最小路径和： $$ f[i][j] = matrix[i][j] + min ≤ft\{ \begin{aligned} & f[i - 1][j - 1], & j > 0 \\ & f[i - 1][j], & 0 ≤ j < n \\ & f[i - 1][j + 1], & j + 1 < n \end{aligned} \right. $$ 答案为 $min_{0 ≤ j < n} f[n - 1][j]$。 $f[i][j]$ 只依赖上一行，因此只用两个长度为 $n$ 的一维数组 $f$、 $g$ 滚动即可。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是矩阵的边长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0931.Minimum%20Falling%20Path%20Sum/README.md
class SolutionV1:
    def minFallingPathSum(self, matrix: list[list[int]]) -> int:
        n = len(matrix)
        # 样例 1 中的一步  n=3 → f=[0,0,0]。
        f = [0] * n
        for row in matrix:
            g = [0] * n
            for j, x in enumerate(row):
                l, r = max(0, j - 1), min(n, j + 2)
                g[j] = min(f[l:r]) + x
            f = g
        return min(f)

# 解法 2 · 递归
# 以 dfs(r, c) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# A falling path starts at any cell in the first row and moves to an adjacent cell in the next row (directly below, diagonally left, or diagonally right). We want to find the path with the minimum sum. For each starting column in the first row, we recursively explore all valid paths and track the minimum total. This brute force approach considers all possible paths, leading to exponential time complexity.
# 时间: O(3 ^ n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum.md
class SolutionV2:
    def minFallingPathSum(self, matrix: List[List[int]]) -> int:
        N = len(matrix)

        def dfs(r, c):
            if r == N:
                return 0
            if c < 0 or c >= N:
                return float("inf")
            return matrix[r][c] + min(
                dfs(r + 1, c - 1),
                dfs(r + 1, c),
                dfs(r + 1, c + 1)
            )

        res = float("inf")
        for c in range(N):
            # res 是滚动维护的历史最小值。新候选 dfs(0, c) 不能改进时保留原值。
            res = min(res, dfs(0, c))
        return res

# 解法 3 · 动态规划 (自顶向下)
# The recursive solution has overlapping subproblems: the same `(r, c)` state is computed multiple times. By caching results in a `memoization` table, we avoid redundant calculations. Each unique `(r, c)` pair is computed only once, reducing time complexity from exponential to polynomial.
# 时间: O(n * n) 空间: O(n * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum.md
class SolutionV3:
    def minFallingPathSum(self, matrix: List[List[int]]) -> int:
        N = len(matrix)
        cache = {}

        def dfs(r, c):
            if r == N:
                return 0
            if c < 0 or c >= N:
                return float("inf")
            if (r, c) in cache:
                # 1. 需要交出的状态是 cache[(r, c)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return cache[(r, c)]
            cache[(r, c)] = matrix[r][c] + min(
                dfs(r + 1, c - 1),
                dfs(r + 1, c),
                dfs(r + 1, c + 1)
            )
            return cache[(r, c)]

        res = float("inf")
        for c in range(N):
            # 2. res 是滚动维护的历史最小值。新候选 dfs(0, c) 不能改进时保留原值。
            res = min(res, dfs(0, c))
        return res

Solution = SolutionV1
