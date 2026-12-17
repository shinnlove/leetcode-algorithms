# LeetCode 1905 · 统计子岛屿 / Count Sub Islands · Medium
# 配套笔记  ../LT_1905_图与网格搜索_统计子岛屿.md
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1562
# https://leetcode.cn/problems/count-sub-islands/
# DFS、显式栈、广度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1905.Count%20Sub%20Islands/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-sub-islands.md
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
# 对 $grid2$ 的每一座岛，需判断其全部陆地是否也落在 $grid1$ 的陆地上。若对每个格子单独比对而不连通，无法以岛为单位计数。 一次 DFS（或 BFS）即可遍历一座岛，并在遍历中把 $grid2$ 置零以免重复访问；同时用 $grid1$ 对应格是否为陆地把该岛标记为合法或非法。 对整张图扫描，每遇到 $grid2$ 中仍为 $1$ 的格子便启动一次搜索，返回值累加即为子岛屿个数。时间与格数成线性。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 grid1 和 grid2 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1905.Count%20Sub%20Islands/README.md
class SolutionV1:
    def countSubIslands(self, grid1: list[list[int]], grid2: list[list[int]]) -> int:
        def dfs(i: int, j: int) -> int:
            ok = grid1[i][j]
            # 1. 样例 1 中的一步  j=3 → grid2[1][3]=0。
            grid2[i][j] = 0
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and grid2[x][y] and not dfs(x, y):
                    ok = 0
            return ok

        m, n = len(grid1), len(grid1[0])
        # 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        return sum(dfs(i, j) for i in range(m) for j in range(n) if grid2[i][j])

# 解法 2 · 显式栈
# $grid2$ 的一座岛是子岛屿，当且仅当其中每个陆地格在 $grid1$ 里也是陆地。格子若不按连通块归并，就无法按岛计数。 从一块陆地递归走向下一个邻居时，一条 $1000$ 格的蛇形岛就会超出递归上限，而 $m,n≤ 500$ 容得下这条蛇。 判定只要求走完整座岛，把 $grid2$ 置零，并把 $grid1$ 对应格按位与起来。这不依赖递归返回。 因此遇到仍为 $1$ 的格子就压入显式栈。弹出后与上 $grid1$ 的值，再把四个方向上的陆地标零并入栈。每次搜索的结果累加，就是子岛屿个数。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵 grid1 和 grid2 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1905.Count%20Sub%20Islands/README.md
class SolutionV2:
    def countSubIslands(self, grid1: list[list[int]], grid2: list[list[int]]) -> int:
        def flood(i: int, j: int) -> int:
            ok = 1
            grid2[i][j] = 0
            stk = [(i, j)]
            while stk:
                i, j = stk.pop()
                ok &= grid1[i][j]
                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n and grid2[x][y]:
                        grid2[x][y] = 0
                        stk.append((x, y))
            return ok

        m, n = len(grid1), len(grid1[0])
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        return sum(flood(i, j) for i in range(m) for j in range(n) if grid2[i][j])

# 解法 3 · 广度优先搜索
# Similar to DFS, we can use BFS to explore islands in `grid2`. Starting from any unvisited land cell, we use a queue to visit all connected land cells level by level. During the traversal, we check if each cell also exists as land in `grid1`. If any cell fails this check, the island is not a sub-island, but we continue exploring to mark all cells as visited.
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-sub-islands.md
class SolutionV3:
    def countSubIslands(self, grid1: List[List[int]], grid2: List[List[int]]) -> int:
        ROWS, COLS = len(grid1), len(grid1[0])
        visit = [[False] * COLS for _ in range(ROWS)]
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [1, 0, -1, 0, 1]

        def bfs(r, c):
            queue = deque([(r, c)])
            visit[r][c] = True
            res = True

            while queue:
                r, c = queue.popleft()
                if grid1[r][c] == 0:
                    res = False

                for i in range(4):
                    nr, nc = r + directions[i], c + directions[i + 1]
                    if 0 <= nr < ROWS and 0 <= nc < COLS and not visit[nr][nc] and grid2[nr][nc]:
                        visit[nr][nc] = True
                        queue.append((nr, nc))
            return res

        count = 0
        for r in range(ROWS):
            for c in range(COLS):
                if grid2[r][c] == 1 and not visit[r][c]:
                    if bfs(r, c):
                        # 2. 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        count += 1
        return count

Solution = SolutionV1
