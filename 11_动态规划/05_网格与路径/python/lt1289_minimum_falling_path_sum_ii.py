# LeetCode 1289 · 下降路径最小和 II / Minimum Falling Path Sum II · Hard
# 配套笔记  ../LT_1289_动态规划_下降路径最小和_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → 13
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #1664
# https://leetcode.cn/problems/minimum-falling-path-sum-ii/
# 动态规划（滚动数组）、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1289.Minimum%20Falling%20Path%20Sum%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum-ii.md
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
# 下降路径相邻行不能同列。 $n ≤ 200$，朴素 $O(n^3)$ 可过。第 $i$ 行选列 $j$ 的最优值是上一行除 $j$ 外的最小路径和加上 $grid[i][j]$。 只保留上一行的 $n$ 个值，当前行现场加上「除本列外的最小前缀」。滚动数组去掉行维。
# 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 为矩阵的行数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1289.Minimum%20Falling%20Path%20Sum%20II/README.md
class SolutionV1:
    def minFallingPathSum(self, grid: list[list[int]]) -> int:
        n = len(grid)
        # 样例 1 中的一步  n=3 → f=[0,0,0]。
        f = [0] * n
        for row in grid:
            g = row[:]
            for i in range(n):
                g[i] += min((f[j] for j in range(n) if j != i), default=0)
            f = g
        return min(f)

# 解法 2 · 递归
# Unlike the standard falling path problem where we can move to adjacent columns, here we must pick a different column in each row. For each cell in a row, we recursively try all columns in the next row except the current one. This constraint increases complexity since we need to consider more transitions. The brute force approach explores all valid paths.
# 时间: O(n ^ n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum-ii.md
class SolutionV2:
    def minFallingPathSum(self, grid: List[List[int]]) -> int:
        N = len(grid)

        def helper(r, c):
            if r == N - 1:
                # 1. 需要交出的状态是 grid[r][c]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return grid[r][c]
            res = float("inf")
            for next_col in range(N):
                if c != next_col:
                    res = min(res, grid[r][c] + helper(r + 1, next_col))
            return res

        res = float("inf")
        for c in range(N):
            # 2. res 是滚动维护的历史最小值。新候选 helper(0, c) 不能改进时保留原值。
            res = min(res, helper(0, c))
        return res

# 解法 3 · 动态规划 (自顶向下)
# The recursive solution recomputes the same `(r, c)` states multiple times. By storing computed results in a memoization table, we ensure each state is solved only once. This reduces time complexity from exponential to O(n^3), since for each of the n^2 cells, we may consider up to n transitions.
# 时间: O(n ^ 3) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-falling-path-sum-ii.md
class SolutionV3:
    def minFallingPathSum(self, grid: List[List[int]]) -> int:
        N = len(grid)
        cache = {}

        def helper(r, c):
            if r == N - 1:
                # 1. 需要交出的状态是 grid[r][c]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return grid[r][c]
            if (r, c) in cache:
                # 2. 需要交出的状态是 cache[(r, c)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return cache[(r, c)]

            res = float("inf")
            for next_col in range(N):
                if c != next_col:
                    res = min(res, grid[r][c] + helper(r + 1, next_col))
            cache[(r, c)] = res
            return res

        res = float("inf")
        for c in range(N):
            # 3. res 是滚动维护的历史最小值。新候选 helper(0, c) 不能改进时保留原值。
            res = min(res, helper(0, c))
        return res

Solution = SolutionV1
