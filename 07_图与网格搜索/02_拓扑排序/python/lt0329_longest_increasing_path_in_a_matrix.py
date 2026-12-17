# LeetCode 329 · 矩阵中的最长递增路径 / Longest Increasing Path in a Matrix · Hard
# 配套笔记  ../LT_0329_图与网格搜索_矩阵中的最长递增路径.md
# 严格递增保证无环，可记忆化搜索或按出度拓扑。
# 手算样例 1（参数列表 → 参考结果）  [[[9,9,4],[6,6,8],[2,1,1]]] → 4
# 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #286
# https://leetcode.cn/problems/longest-increasing-path-in-a-matrix/
# 记忆化搜索、动态规划 (自顶向下)、Topological Sort (Kahn's Algorithm)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0329.Longest%20Increasing%20Path%20in%20a%20Matrix/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-path-in-matrix.md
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
# 四向严格递增路径的最长长度。朴素 DFS 会在同一格子重复出发。路径无环（值严格增大），子问题无后效。 $dfs(i,j)$ 取四邻中更大格子的最长路径再加一。记忆化后每个格子只算一次，答案为所有起点的最大值。 我们设计一个函数 $dfs(i, j)$，它表示从矩阵中的坐标 $(i, j)$ 出发，可以得到的最长递增路径的长度。那么答案就是 $max_{i, j} dfs(i, j)$。 函数 $dfs(i, j)$ 的执行逻辑如下： - 如果 $(i, j)$ 已经被访问过，直接返回 $f(i, j)$； - 否则对 $(i, j)$ 进行搜索，搜索四个方向的坐标 $(x, y)$，如果满足 $0 ≤ x < m, 0 ≤ y < n$ 以及 $matrix[x][y] \gt matrix[i][j]$，那么对 $(x, y)$ 进行搜索。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0329.Longest%20Increasing%20Path%20in%20a%20Matrix/README.md
class SolutionV1:
    def longestIncreasingPath(self, matrix: list[list[int]]) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> int:
            ans = 0
            for a, b in pairwise((-1, 0, 1, 0, -1)):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and matrix[x][y] > matrix[i][j]:
                    # 2. ans 是滚动维护的历史最大值。新候选 dfs(x, y) 不能改进时保留原值。
                    ans = max(ans, dfs(x, y))
            return ans + 1

        m, n = len(matrix), len(matrix[0])
        return max(dfs(i, j) for i in range(m) for j in range(n))

# 解法 2 · 动态规划 (自顶向下)
# We want the length of the longest path in a grid where every move goes to a strictly larger value, and we can move in 4 directions (up, down, left, right). A plain `dfs` tries many paths repeatedly. The key improvement is to notice this: If we start from the same cell `(r, c)`, the best (longest) increasing path from that cell is always the same. So instead of recomputing it again and again, we store it in a cache (`dp`). T…
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-path-in-matrix.md
class SolutionV2:
    def longestIncreasingPath(self, matrix: List[List[int]]) -> int:
        ROWS, COLS = len(matrix), len(matrix[0])
        dp = {}  # (r, c) -> LIP

        def dfs(r, c, prevVal):
            if (r < 0 or r == ROWS or c < 0 or
                c == COLS or matrix[r][c] <= prevVal
            ):
                return 0
            if (r, c) in dp:
                return dp[(r, c)]

            res = 1
            # 1. res 是滚动维护的历史最大值。新候选 1 + dfs(r + 1, c, matrix[r][c]) 不能改进时保留原值。
            res = max(res, 1 + dfs(r + 1, c, matrix[r][c]))
            res = max(res, 1 + dfs(r - 1, c, matrix[r][c]))
            # 2. res 是滚动维护的历史最大值。新候选 1 + dfs(r, c + 1, matrix[r][c]) 不能改进时保留原值。
            res = max(res, 1 + dfs(r, c + 1, matrix[r][c]))
            res = max(res, 1 + dfs(r, c - 1, matrix[r][c]))
            dp[(r, c)] = res
            return res

        for r in range(ROWS):
            for c in range(COLS):
                dfs(r, c, -1)
        return max(dp.values())

# 解法 3 · Topological Sort (Kahn's Algorithm)
# We can think of the matrix as a directed graph: - each cell is a node - we draw a directed edge from a smaller value to a larger value (only for 4-direction neighbors) Because edges always go from smaller to larger, the graph has no cycles (values must strictly increase), so it is a DAG. In a DAG, the longest path length can be found using topological order. Kahn’s algorithm (BFS with indegrees) processes nodes level by level:
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-path-in-matrix.md
class SolutionV3:
    def longestIncreasingPath(self, matrix: List[List[int]]) -> int:
        ROWS, COLS = len(matrix), len(matrix[0])
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [[-1, 0], [1, 0], [0, -1], [0, 1]]
        indegree = [[0] * COLS for _ in range(ROWS)]

        for r in range(ROWS):
            for c in range(COLS):
                for d in directions:
                    nr, nc = d[0] + r, d[1] + c
                    if (0 <= nr < ROWS and 0 <= nc < COLS and
                        matrix[nr][nc] < matrix[r][c]
                    ):
                        indegree[r][c] += 1

        q = deque()
        for r in range(ROWS):
            for c in range(COLS):
                if indegree[r][c] == 0:
                    q.append([r, c])

        LIS = 0
        while q:
            for _ in range(len(q)):
                r, c = q.popleft()
                for d in directions:
                    nr, nc = r + d[0], c + d[1]
                    if (0 <= nr < ROWS and 0 <= nc < COLS and
                        matrix[nr][nc] > matrix[r][c]
                    ):
                        # 2. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                        indegree[nr][nc] -= 1
                        if indegree[nr][nc] == 0:
                            q.append([nr, nc])
            LIS += 1
        return LIS

Solution = SolutionV1
