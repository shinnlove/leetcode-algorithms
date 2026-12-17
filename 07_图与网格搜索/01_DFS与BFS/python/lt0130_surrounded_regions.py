# LeetCode 130 · 被围绕的区域 / Surrounded Regions · Medium
# 配套笔记  ../LT_0130_图与网格搜索_被围绕的区域.md
# 从边界保留未被包围的区域。
# 手算样例 2（参数列表 → 参考结果）  [[["X"]]] → [["X"]]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #125
# https://leetcode.cn/problems/surrounded-regions/
# DFS、并查集、广度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0130.Surrounded%20Regions/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/surrounded-regions.md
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

# 解法 1 · DFS
# 以 dfs(i + a, j + b) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 被包围的 `'O'` 要改成 `'X'`，与边界连通的 `'O'` 必须保留。 $m,n≤ 200$。从内部出发判断「是否被围住」要处理整片连通块，且边界情况容易漏。 与其找被围住的，不如标记与边界相连的：从四条边上的 `'O'` 做 DFS，能走到的都先改成占位，其余 `'O'` 一律变成 `'X'`，占位再改回 `'O'`。 我们可以从矩阵的边界开始，将矩阵边界上的每个 `O` 作为起始点，开始进行深度优先搜索。将搜索到的 `O` 全部替换成 `.`。 然后我们再遍历这个矩阵，对于每个位置： - 如果是 `.`，则替换成 `O`； - 否则如果是 `O`，则替换成 `X`。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0130.Surrounded%20Regions/README.md
class SolutionV1:
    def solve(self, board: list[list[str]]) -> None:
        def dfs(i: int, j: int):
            if not (0 <= i < m and 0 <= j < n and board[i][j] == "O"):
                return
            board[i][j] = "."
            for a, b in pairwise((-1, 0, 1, 0, -1)):
                dfs(i + a, j + b)

        m, n = len(board), len(board[0])
        for i in range(m):
            dfs(i, 0)
            dfs(i, n - 1)
        for j in range(n):
            dfs(0, j)
            dfs(m - 1, j)
        for i in range(m):
            for j in range(n):
                if board[i][j] == ".":
                    board[i][j] = "O"
                elif board[i][j] == "O":
                    board[i][j] = "X"

# 解法 2 · 并查集
# 方法一用 DFS 染色区分「与边界连通」。并查集把相邻 `'O'` 连成块，并另设一个超级节点连上所有边界 `'O'`。最后不与超级节点同根的 `'O'` 即被包围。避免递归栈，连通关系更直观。 我们也可以使用并查集，将矩阵边界上的每个 `O` 与一个超级节点 $m × n$ 相连，将矩阵中的每个 `O` 与其上下左右的 `O` 相连。 然后我们遍历这个矩阵，对于每个位置，如果是 `O`，并且其与超级节点不相连，则将其替换成 `X`。
# 时间复杂度 O(mn α(mn))，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数， α 是阿克曼函数的反函数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0130.Surrounded%20Regions/README.md
class SolutionV2:
    def solve(self, board: list[list[str]]) -> None:
        def find(x: int) -> int:
            if p[x] != x:
                # 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        m, n = len(board), len(board[0])
        p = list(range(m * n + 1))
        for i in range(m):
            for j in range(n):
                if board[i][j] == "O":
                    if i in (0, m - 1) or j in (0, n - 1):
                        p[find(i * n + j)] = find(m * n)
                    else:
                        for a, b in pairwise((-1, 0, 1, 0, -1)):
                            x, y = i + a, j + b
                            if board[x][y] == "O":
                                p[find(x * n + y)] = find(i * n + j)
        for i in range(m):
            for j in range(n):
                if board[i][j] == "O" and find(i * n + j) != find(m * n):
                    board[i][j] = "X"

# 解法 3 · 广度优先搜索
# Same idea as DFS, but we use BFS with a queue. - Any `'O'` that is connected to the border can "escape", so it should NOT be flipped. - Start BFS from all border `'O'` cells and mark every reachable `'O'` as temporary `'T'` (safe). - After that: - leftover `'O'` cells are fully surrounded → flip to `'X'` - `'T'` cells are safe → change back to `'O'`
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/surrounded-regions.md
class SolutionV3:
    def solve(self, board: List[List[str]]) -> None:
        ROWS, COLS = len(board), len(board[0])
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [(1, 0), (-1, 0), (0, 1), (0, -1)]

        def capture():
            q = deque()
            for r in range(ROWS):
                for c in range(COLS):
                    if (r == 0 or r == ROWS - 1 or
                        c == 0 or c == COLS - 1) and board[r][c] == "O":
                        q.append((r, c))
            while q:
                r, c = q.popleft()
                if board[r][c] == "O":
                    board[r][c] = "T"
                    for dr, dc in directions:
                        nr, nc = r + dr, c + dc
                        if 0 <= nr < ROWS and 0 <= nc < COLS:
                            q.append((nr, nc))

        capture()
        for r in range(ROWS):
            for c in range(COLS):
                if board[r][c] == "O":
                    board[r][c] = "X"
                elif board[r][c] == "T":
                    board[r][c] = "O"

Solution = SolutionV1
