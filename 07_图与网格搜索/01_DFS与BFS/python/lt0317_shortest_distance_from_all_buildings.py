# LeetCode 317 · 离建筑物最近的距离 / Shortest Distance from All Buildings · Hard
# 配套笔记  ../LT_0317_图与网格搜索_离建筑物最近的距离.md
# 从每栋建筑分别 BFS，要求累计可达次数等于建筑数。
# 手算样例 1（参数列表 → 参考结果）  [[[1,0,2,0,1],[0,0,0,0,0],[0,0,1,0,0]]] → 7
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #484
# https://leetcode.cn/problems/shortest-distance-from-all-buildings/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0317.Shortest%20Distance%20from%20All%20Buildings/README.md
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

# 解法 1 · 从每栋楼累计可达距离
# 空地到所有房屋的距离之和最小，且路径不能穿过房屋或障碍。若对每个空地做一次多源搜索，房屋多时空地次数过多。 改为从每座房屋 BFS，把到达每个空地的距离累加到 $dist$，并把访问次数记入 $cnt$。最终只在 $cnt$ 等于房屋总数的空地上取 $dist$ 最小者；若无一格被全部房屋触及则返回 $-1$。
# b 栋建筑，m×n 网格。每栋建筑做一次搜索，时间 O(bmn)，累计距离和队列 O(mn)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0317.Shortest%20Distance%20from%20All%20Buildings/README.md
class SolutionV1:
    def shortestDistance(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        q = deque()
        total = 0
        cnt = [[0] * n for _ in range(m)]
        # 1. 样例 1 中的一步  n=5, m=3 → dist=[[0,0,0,0,0],[0,0,0,0,0],[0,0,0,0,0]]。
        dist = [[0] * n for _ in range(m)]
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    # 2. 本轮对 total 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    total += 1
                    q.append((i, j))
                    d = 0
                    vis = set()
                    while q:
                        d += 1
                        for _ in range(len(q)):
                            r, c = q.popleft()
                            for a, b in [[0, 1], [0, -1], [1, 0], [-1, 0]]:
                                x, y = r + a, c + b
                                if (
                                    0 <= x < m
                                    and 0 <= y < n
                                    and grid[x][y] == 0
                                    and (x, y) not in vis
                                ):
                                    cnt[x][y] += 1
                                    dist[x][y] += d
                                    q.append((x, y))
                                    vis.add((x, y))
        ans = inf
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0 and cnt[i][j] == total:
                    # 3. ans 是滚动维护的历史最小值。新候选 dist[i][j] 不能改进时保留原值。
                    ans = min(ans, dist[i][j])
        return -1 if ans == inf else ans

Solution = SolutionV1



# 解法 2 · 广度优先搜索 from Empty Land to All Houses
# For each empty land cell, we want to know the sum of distances to all houses. BFS from each empty cell finds the shortest path to each house. If an empty cell cannot reach all houses, we mark it as blocked to avoid checking it again in future iterations. This approach works well when there are many houses but few empty cells.
# 时间: O(N^2 · M^2) 空间: O(N · M)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-distance-from-all-buildings.md
class SolutionV2:
    def shortestDistance(self, grid: List[List[int]]) -> int:
        rows, cols = len(grid), len(grid[0])
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = [(1, 0), (-1, 0), (0, 1), (0, -1)]

        total_houses = 0
        for row in range(rows):
            for col in range(cols):
                if grid[row][col] == 1:
                    total_houses += 1

        def bfs(start_row, start_col):
            distance_sum = 0
            houses_reached = 0

            q = deque([(start_row, start_col)])
            vis = [[False] * cols for _ in range(rows)]
            vis[start_row][start_col] = True

            steps = 0
            while q and houses_reached != total_houses:
                for _ in range(len(q)):
                    row, col = q.popleft()

                    if grid[row][col] == 1:
                        distance_sum += steps
                        houses_reached += 1
                        continue

                    for dr, dc in dirs:
                        next_row, next_col = row + dr, col + dc
                        if 0 <= next_row < rows and 0 <= next_col < cols:
                            if not vis[next_row][next_col] and grid[next_row][next_col] != 2:
                                # 2. 记录已访问的位置 next_row, next_col。若其他路径也能到达这里，需要判断标记的有效期。
                                vis[next_row][next_col] = True
                                q.append((next_row, next_col))

                steps += 1

            if houses_reached != total_houses:
                for row in range(rows):
                    for col in range(cols):
                        if grid[row][col] == 0 and vis[row][col]:
                            grid[row][col] = 2
                return float('inf')

            return distance_sum

        min_distance = float('inf')
        for row in range(rows):
            for col in range(cols):
                if grid[row][col] == 0:
                    # 3. min_distance 是滚动维护的历史最小值。新候选 bfs(row, col) 不能改进时保留原值。
                    min_distance = min(min_distance, bfs(row, col))

        return -1 if min_distance == float('inf') else min_distance

# 解法 3 · 广度优先搜索
# 时间 O(k * m * n), k is the number of the buildings，空间 O(m * n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-distance-from-all-buildings.cpp
# Time:  O(k * m * n), k is the number of the buildings
# Space: O(m * n)

class SolutionV3(object):
    def shortestDistance(self, grid):
        """
        :type grid: List[List[int]]
        :rtype: int
        """
        def bfs(grid, dists, cnts, x, y):
            dist, m, n = 0, len(grid), len(grid[0])
            visited = [[False for _ in range(n)] for _ in range(m)]

            pre_level = [(x, y)]
            # 1. 记录已访问的位置 x, y。若其他路径也能到达这里，需要判断标记的有效期。
            visited[x][y] = True
            while pre_level:
                dist += 1
                cur_level = []
                for i, j in pre_level:
                    for dir in [(-1, 0), (1, 0), (0, -1), (0, 1)]:
                        I, J = i+dir[0], j+dir[1]
                        if 0 <= I < m and 0 <= J < n and grid[I][J] == 0 and not visited[I][J]:
                            cnts[I][J] += 1
                            dists[I][J] += dist
                            cur_level.append((I, J))
                            # 2. 记录已访问的位置 I, J。若其他路径也能到达这里，需要判断标记的有效期。
                            visited[I][J] = True

                pre_level = cur_level


        m, n, cnt = len(grid),  len(grid[0]), 0
        dists = [[0 for _ in range(n)] for _ in range(m)]
        cnts = [[0 for _ in range(n)] for _ in range(m)]
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    # 3. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
                    bfs(grid, dists, cnts, i, j)

        shortest = float("inf")
        for i in range(m):
            for j in range(n):
                if dists[i][j] < shortest and cnts[i][j] == cnt:
                    shortest = dists[i][j]

        return shortest if shortest != float("inf") else -1

