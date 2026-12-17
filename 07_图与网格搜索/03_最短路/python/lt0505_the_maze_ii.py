# LeetCode 505 · 迷宫 II / The Maze II · Medium
# 配套笔记  ../LT_0505_图与网格搜索_迷宫_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]],[0,4],[4,4]] → 12
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #564
# https://leetcode.cn/problems/the-maze-ii/
# BFS、深度优先搜索、Dijkstra's Algorithm
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0505.The%20Maze%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/the-maze-ii.md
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
# 球会沿一个方向滚到墙边才停下，因此边不是单步网格，而是「一次滚动」。朴素搜索若按格子逐步走，会把同一条滚动重复展开。 状态应是停止点。从起点 BFS，每次向四向滚到尽头，用新路径长度松弛该停止点；更短才入队。由于滚动长度不一，这是按停点松弛的最短路，而不是无权 BFS。到达终点的最短停点距离即为答案，不可达则为 $-1$。 我们定义一个二维数组 $dist$，其中 $dist[i][j]$ 表示从起始位置到达 $(i,j)$ 的最短路径长度。初始时， $dist$ 中的所有元素都被初始化为一个很大的数，除了起始位置，因为起始位置到自身的距离是 $0$。 然后，我们定义一个队列 $q$，将起始位置加入队列。随后不断进行以下操作：弹出队列中的首元素，将其四个方向上可以到达的位置加入队列中，并且在 $dist$ 中记录这些位置的距离，直到队列为空。
# 时间复杂度 O(mn max(m, n))，空间复杂度 O(mn)。其中 m 和 n 分别是迷宫的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0505.The%20Maze%20II/README.md
class SolutionV1:
    def shortestDistance(
        self, maze: list[list[int]], start: list[int], destination: list[int]
    ) -> int:
        m, n = len(maze), len(maze[0])
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        si, sj = start
        di, dj = destination
        # 2. 样例 1 中的一步  si=0, sj=4 → q=[(0,4)]。
        q = deque([(si, sj)])
        dist = [[inf] * n for _ in range(m)]
        dist[si][sj] = 0
        while q:
            i, j = q.popleft()
            for a, b in pairwise(dirs):
                x, y, k = i, j, dist[i][j]
                while 0 <= x + a < m and 0 <= y + b < n and maze[x + a][y + b] == 0:
                    x, y, k = x + a, y + b, k + 1
                if k < dist[x][y]:
                    dist[x][y] = k
                    q.append((x, y))
        return -1 if dist[di][dj] == inf else dist[di][dj]

# 解法 2 · 深度优先搜索
# Unlike Maze I where we just need to determine reachability, here we need to find the shortest distance. The ball rolls until it hits a wall, and each cell it passes counts as one unit of distance. We can use DFS with distance tracking: maintain a distance matrix where each cell stores the shortest known distance to reach it. When we find a shorter path to a stopping position, update the distance and continue exploring from …
# 时间: O(m · n · max(m,n)) 空间: O(m · n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/the-maze-ii.md
class SolutionV2:
    def shortestDistance(self, maze: List[List[int]], start: List[int], destination: List[int]) -> int:
        m, n = len(maze), len(maze[0])
        distance = [[float('inf')] * n for _ in range(m)]
        distance[start[0]][start[1]] = 0
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = [(0, 1), (0, -1), (-1, 0), (1, 0)]

        def dfs(sr, sc):
            for dr, dc in dirs:
                x, y = sr + dr, sc + dc
                count = 0
                while 0 <= x < m and 0 <= y < n and maze[x][y] == 0:
                    x += dr
                    y += dc
                    # 2. 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    count += 1
                if distance[sr][sc] + count < distance[x - dr][y - dc]:
                    distance[x - dr][y - dc] = distance[sr][sc] + count
                    dfs(x - dr, y - dc)

        dfs(start[0], start[1])
        res = distance[destination[0]][destination[1]]
        return -1 if res == float('inf') else res

# 解法 3 · Dijkstra's Algorithm
# Since edge weights (rolling distances) vary, Dijkstra's algorithm is a natural fit. The key insight is that once we process a position with Dijkstra (after extracting it with the minimum distance), we have found the shortest path to that position. This version uses a simple implementation where we scan the entire distance matrix to find the unvisited position with minimum distance. While correct, this approach is slower tha…
# 时间: O((mn)^2) 空间: O(mn)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/the-maze-ii.md
class SolutionV3:
    def shortestDistance(self, maze: List[List[int]], start: List[int], destination: List[int]) -> int:
        m, n = len(maze), len(maze[0])
        distance = [[float('inf')] * n for _ in range(m)]
        visited = [[False] * n for _ in range(m)]
        distance[start[0]][start[1]] = 0
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = [(0, 1), (0, -1), (-1, 0), (1, 0)]

        def min_distance():
            min_cell = (-1, -1)
            min_val = float('inf')
            for i in range(m):
                for j in range(n):
                    if not visited[i][j] and distance[i][j] < min_val:
                        min_cell = (i, j)
                        min_val = distance[i][j]
            return min_cell

        while True:
            sr, sc = min_distance()
            if sr < 0:
                break
            # 2. 记录已访问的位置 sr, sc。若其他路径也能到达这里，需要判断标记的有效期。
            visited[sr][sc] = True
            for dr, dc in dirs:
                x, y = sr + dr, sc + dc
                count = 0
                while 0 <= x < m and 0 <= y < n and maze[x][y] == 0:
                    x += dr
                    y += dc
                    # 3. 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    count += 1

                if distance[sr][sc] + count < distance[x - dr][y - dc]:
                    distance[x - dr][y - dc] = distance[sr][sc] + count

        res = distance[destination[0]][destination[1]]
        return -1 if res == float('inf') else res

Solution = SolutionV1
