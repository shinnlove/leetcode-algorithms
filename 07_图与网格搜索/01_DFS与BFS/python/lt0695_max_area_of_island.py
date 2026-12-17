# LeetCode 695 · 岛屿的最大面积 / Max Area of Island · Medium
# 配套笔记  ../LT_0695_图与网格搜索_岛屿的最大面积.md
# 每个连通块还要累计面积。
# 手算样例 2（参数列表 → 参考结果）  [[[0,0,0,0,0,0,0,0]]] → 0
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #235
# https://leetcode.cn/problems/max-area-of-island/
# DFS、广度优先搜索、并查集
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0695.Max%20Area%20of%20Island/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-area-of-island.md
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
# 岛屿面积是四连通陆地格数，求最大。每个格子至多访问一次。 遇到陆地就 DFS，把格子改成 $0$ 并累加四向递归结果。对所有起点取最大。 我们可以遍历每一个格子 $(i, j)$，从每个格子开始进行深度优先搜索，如果搜索到的格子是陆地，就将当前格子标记为已访问，并且继续搜索上、下、左、右四个方向的格子。搜索结束后，计算标记的陆地的数量，即为岛屿的面积。我们找出最大的岛屿面积即为答案。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0695.Max%20Area%20of%20Island/README.md
class SolutionV1:
    def maxAreaOfIsland(self, grid: list[list[int]]) -> int:
        def dfs(i: int, j: int) -> int:
            if grid[i][j] == 0:
                return 0
            ans = 1
            grid[i][j] = 0
            # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            dirs = (-1, 0, 1, 0, -1)
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n:
                    # 2. 样例 1 中的一步  ans=1, x=1, y=7 → ans=4。
                    ans += dfs(x, y)
            return ans

        m, n = len(grid), len(grid[0])
        return max(dfs(i, j) for i in range(m) for j in range(n))

# 解法 2 · 广度优先搜索
# An island is a group of connected `1`s. To find the maximum area, we explore each island completely and count how many cells it has. Using Breadth First Search (`bfs`): - Start from a land cell (`1`) - Visit all connected land cells level by level - Count each visited cell as part of the island - Mark cells as `0` to avoid revisiting - Track the largest island size found
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-area-of-island.md
class SolutionV2:
    def maxAreaOfIsland(self, grid: List[List[int]]) -> int:
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [[1, 0], [-1, 0], [0, 1], [0, -1]]
        ROWS, COLS = len(grid), len(grid[0])
        area = 0

        def bfs(r, c):
            q = deque()
            grid[r][c] = 0
            q.append((r, c))
            res = 1

            while q:
                row, col = q.popleft()
                for dr, dc in directions:
                    nr, nc = dr + row, dc + col
                    if (nr < 0 or nc < 0 or nr >= ROWS or
                        nc >= COLS or grid[nr][nc] == 0
                    ):
                        continue
                    q.append((nr, nc))
                    grid[nr][nc] = 0
                    # 2. 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += 1
            return res

        for r in range(ROWS):
            for c in range(COLS):
                if grid[r][c] == 1:
                    # 3. area 是滚动维护的历史最大值。新候选 bfs(r, c) 不能改进时保留原值。
                    area = max(area, bfs(r, c))

        return area

# 解法 3 · 并查集
# Think of each land cell (`1`) as a node in a graph. If two land cells are adjacent (up, down, left, right), they belong to the same island. Using Disjoint Set Union (Union-Find): - Each land cell starts as its own component - When two neighboring land cells are found, we union them - The size of a connected component represents the area of that island - Track the maximum component size This approach is useful when you want …
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/max-area-of-island.md
class DSUV3:
    def __init__(self, n):
        self.Parent = list(range(n + 1))
        self.Size = [1] * (n + 1)

    def find(self, node):
        if self.Parent[node] != node:
            self.Parent[node] = self.find(self.Parent[node])
        return self.Parent[node]

    def union(self, u, v):
        pu = self.find(u)
        pv = self.find(v)
        if pu == pv:
            return False
        if self.Size[pu] >= self.Size[pv]:
            self.Size[pu] += self.Size[pv]
            self.Parent[pv] = pu
        else:
            self.Size[pv] += self.Size[pu]
            self.Parent[pu] = pv
        return True

    def getSize(self, node):
        par = self.find(node)
        return self.Size[par]

class SolutionV3:
    def maxAreaOfIsland(self, grid: List[List[int]]) -> int:
        ROWS, COLS = len(grid), len(grid[0])
        dsu = DSUV3(ROWS * COLS)

        def index(r, c):
            return r * COLS + c

        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [(1, 0), (-1, 0), (0, 1), (0, -1)]
        area = 0

        for r in range(ROWS):
            for c in range(COLS):
                if grid[r][c] == 1:
                    for dr, dc in directions:
                        nr, nc = r + dr, c + dc
                        if (nr < 0 or nc < 0 or nr >= ROWS or
                            nc >= COLS or grid[nr][nc] == 0
                        ):
                            continue

                        dsu.union(index(r, c), index(nr, nc))

                    # 2. area 是滚动维护的历史最大值。新候选 dsu.getSize(index(r, c)) 不能改进时保留原值。
                    area = max(area, dsu.getSize(index(r, c)))

        return area

Solution = SolutionV1
