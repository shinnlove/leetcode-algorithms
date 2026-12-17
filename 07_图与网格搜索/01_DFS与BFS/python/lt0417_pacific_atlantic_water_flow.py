# LeetCode 417 · 太平洋大西洋水流问题 / Pacific Atlantic Water Flow · Medium
# 配套笔记  ../LT_0417_图与网格搜索_太平洋大西洋水流问题.md
# 从两片海岸反向走向不低的格子，取两次可达集合的交集。
# 手算样例 2（参数列表 → 参考结果）  [[[1]]] → [[0,0]]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #240
# https://leetcode.cn/problems/pacific-atlantic-water-flow/
# BFS、深度优先搜索、枚举所有候选 (回溯) (Time Limit Exceeded)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0417.Pacific%20Atlantic%20Water%20Flow/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pacific-atlantic-water-flow.md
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

# 解法 1 · BFS
# 从每个格子沿下降路径流向海洋，同一格子会被反复搜索。 $m,n≤ 200$，正向搜索重复过多。 水往低处流的逆过程，是从海洋向「高度不低于当前」的格子爬。从太平洋、大西洋的边界分别 BFS，两份访问集合的交即为答案。 逆流时邻格高度需 $≥$ 当前高度；从边界出发保证到达的格子一定能流回对应海洋。 我们可以从太平洋和大西洋的边界出发，分别进行广度优先搜索（BFS），找到所有能够流向太平洋和大西洋的单元格。最后，我们取两个结果的交集，即为既能流向太平洋又能流向大西洋的单元格。 具体地，我们定义一个队列 $q_1$ 来存储所有与太平洋相邻的单元格，并定义一个布尔矩阵 $vis_1$ 来记录哪些单元格能够流向太平洋。类似地，我们定义队列 $q_2$ 和布尔矩阵 $vis_2$ 来处理大西洋。初始时，我们将所有与太平洋相邻的单元格加入队列 $q_1$，并将它们在 $vis_1$ 中标记为已访问。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0417.Pacific%20Atlantic%20Water%20Flow/README.md
class SolutionV1:
    def pacificAtlantic(self, heights: list[list[int]]) -> list[list[int]]:
        def bfs(q: Deque[Tuple[int, int]], vis: list[list[bool]]) -> None:
            while q:
                x, y = q.popleft()
                for dx, dy in pairwise(dirs):
                    nx, ny = x + dx, y + dy
                    if (
                        0 <= nx < m
                        and 0 <= ny < n
                        and not vis[nx][ny]
                        and heights[nx][ny] >= heights[x][y]
                    ):
                        # 1. 记录已访问的位置 nx, ny。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[nx][ny] = True
                        q.append((nx, ny))

        m, n = len(heights), len(heights[0])
        vis1 = [[False] * n for _ in range(m)]
        vis2 = [[False] * n for _ in range(m)]
        q1: Deque[Tuple[int, int]] = deque()
        q2: Deque[Tuple[int, int]] = deque()
        # 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)

        for i in range(m):
            # 3. 样例 1 中的一步  i=0, q1=[] → q1=[(0,0)]。
            q1.append((i, 0))
            vis1[i][0] = True
            q2.append((i, n - 1))
            vis2[i][n - 1] = True

        for j in range(n):
            q1.append((0, j))
            vis1[0][j] = True
            q2.append((m - 1, j))
            vis2[m - 1][j] = True

        bfs(q1, vis1)
        bfs(q2, vis2)

        return [[i, j] for i in range(m) for j in range(n) if vis1[i][j] and vis2[i][j]]

# 解法 2 · 深度优先搜索
# 以 dfs(r, c, visit, prevHeight) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Instead of starting DFS from every cell (slow), we reverse the thinking: A cell can reach an ocean if water can flow from that cell to the ocean (downhill/flat). Reverse it: start from the ocean borders and move uphill/flat (to neighbors with height >= current). If you can climb from the ocean to a cell, then that cell can flow down to that ocean. So we do 2 DFS runs: - From all Pacific border cells (top row + left column) …
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pacific-atlantic-water-flow.md
class SolutionV2:
    def pacificAtlantic(self, heights: List[List[int]]) -> List[List[int]]:
        ROWS, COLS = len(heights), len(heights[0])
        pac, atl = set(), set()

        def dfs(r, c, visit, prevHeight):
            if ((r, c) in visit or
                r < 0 or c < 0 or
                r == ROWS or c == COLS or
                heights[r][c] < prevHeight
            ):
                return
            visit.add((r, c))
            dfs(r + 1, c, visit, heights[r][c])
            dfs(r - 1, c, visit, heights[r][c])
            dfs(r, c + 1, visit, heights[r][c])
            dfs(r, c - 1, visit, heights[r][c])

        for c in range(COLS):
            dfs(0, c, pac, heights[0][c])
            dfs(ROWS - 1, c, atl, heights[ROWS - 1][c])

        for r in range(ROWS):
            dfs(r, 0, pac, heights[r][0])
            dfs(r, COLS - 1, atl, heights[r][COLS - 1])

        res = []
        for r in range(ROWS):
            for c in range(COLS):
                if (r, c) in pac and (r, c) in atl:
                    res.append([r, c])
        return res

# 解法 3 · 枚举所有候选 (回溯) (Time Limit Exceeded)
# 以 dfs(r, c, prevVal) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# For each cell, we try to see where water can flow if it starts there. Rule: water can flow from a cell to a neighbor only if the neighbor’s height is <= current height (downhill or flat). So for every (r, c): - Run DFS exploring all paths that keep going to same or lower heights. - If during DFS we ever step out of the grid: - Out of top/left boundary ⇒ it can reach the Pacific. - Out of bottom/right boundary ⇒ it can reach…
# 时间: O(m * n * 4 ^ {m * n}) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pacific-atlantic-water-flow.md
class SolutionV3:
    def pacificAtlantic(self, heights: List[List[int]]) -> List[List[int]]:
        ROWS, COLS = len(heights), len(heights[0])
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [(1, 0), (-1, 0), (0, 1), (0, -1)]

        pacific = atlantic = False

        def dfs(r, c, prevVal):
            nonlocal pacific, atlantic
            if r < 0 or c < 0:
                pacific = True
                return
            if r >= ROWS or c >= COLS:
                atlantic = True
                return
            if heights[r][c] > prevVal:
                return

            tmp = heights[r][c]
            heights[r][c] = float('inf')
            for dx, dy in directions:
                dfs(r + dx, c + dy, tmp)
                if pacific and atlantic:
                    break
            heights[r][c] = tmp

        res = []
        for r in range(ROWS):
            for c in range(COLS):
                pacific = False
                atlantic = False
                dfs(r, c, float('inf'))
                if pacific and atlantic:
                    res.append([r, c])
        return res

Solution = SolutionV1
