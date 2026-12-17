# LeetCode 994 · 腐烂的橘子 / Rotting Oranges · Medium
# 配套笔记  ../LT_0994_图与网格搜索_腐烂的橘子.md
# 手算样例 1（参数列表 → 参考结果）  [[[2,1,1],[1,1,0],[0,1,1]]] → 4
# 自测  所有初始烂橘子在第 0 分钟同时传播。隔着空格无法感染的鲜橘子会令答案为 −1。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #20
# https://leetcode.cn/problems/rotting-oranges/
# 多源 BFS 按层传播、按分钟重新扫描网格、从每个新鲜橘子反向寻找最近腐烂源
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0994.Rotting%20Oranges/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotting-fruit.md
# 本版依据题面条件独立编写
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 多源 BFS 按层传播
# 腐烂每分钟向四邻扩散，求全部变烂的最短时间。多源同时扩散，属于无权最短路。先把所有烂橘入队并统计鲜橘，按层 BFS；鲜橘计数归零时的层数即为答案，队列空仍有鲜橘则返回 $-1$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0994.Rotting%20Oranges/README.md
class SolutionV1:
    def orangesRotting(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        cnt = 0
        q = deque()
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x == 2:
                    q.append((i, j))
                elif x == 1:
                    cnt += 1
        ans = 0
        dirs = (-1, 0, 1, 0, -1)
        while q and cnt:
            ans += 1
            # 1. 锁定本分钟可传播的橘子数量，新感染的要到下一分钟才能向外传播。
            for _ in range(len(q)):
                i, j = q.popleft()
                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n and grid[x][y] == 1:
                        # 2. 入队时立即染色，避免两个邻居同时发现它而重复减少鲜橘子数。
                        grid[x][y] = 2
                        q.append((x, y))
                        cnt -= 1
                        if cnt == 0:
                            return ans
        return -1 if cnt else 0

# 解法 2 · 按分钟重新扫描网格
# This is still BFS by levels, but instead of using a queue, we simulate "minutes" with grid marking. Think of each loop iteration as 1 minute: - Cells with value 2 are the oranges that are rotten _at the start of this minute_. - Any fresh neighbor they rot during this minute is temporarily marked as 3 (meaning "will become rotten next minute"). - After scanning the whole grid, we convert all 3 → 2 to prepare for the next min…
# 时间: O((m * n) ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotting-fruit.md
class SolutionV2:
    def orangesRotting(self, grid: List[List[int]]) -> int:
        ROWS, COLS = len(grid), len(grid[0])
        fresh = 0
        time = 0

        for r in range(ROWS):
            for c in range(COLS):
                if grid[r][c] == 1:
                    fresh += 1

        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [[0, 1], [0, -1], [1, 0], [-1, 0]]

        while fresh > 0:
            flag = False
            for r in range(ROWS):
                for c in range(COLS):
                    if grid[r][c] == 2:
                        for dr, dc in directions:
                            row, col = r + dr, c + dc
                            if (row in range(ROWS) and
                                col in range(COLS) and
                                grid[row][col] == 1):
                                grid[row][col] = 3
                                fresh -= 1
                                flag = True

            if not flag:
                return -1

            for r in range(ROWS):
                for c in range(COLS):
                    if grid[r][c] == 3:
                        grid[r][c] = 2

            time += 1

        return time

# 解法 3 · 从每个新鲜橘子反向寻找最近腐烂源
# 原图中每个新鲜格子的变坏时刻等于它到任意初始腐烂格子的最短距离。分别做 BFS，取这些最近距离的最大值。有格子找不到源就返回 −1。
# 设 V 为格子数，F 为新鲜橘子数。时间 O(FV)，辅助 O(V)。
# 本版依据题面条件独立编写
class SolutionV3:
    def orangesRotting(self, grid):
        m, n = len(grid), len(grid[0])
        def nearest(i, j):
            queue = deque([(i, j, 0)])
            seen = {(i, j)}
            while queue:
                y, x, dist = queue.popleft()
                if grid[y][x] == 2: return dist
                for a, b in ((y-1,x),(y+1,x),(y,x-1),(y,x+1)):
                    if 0<=a<m and 0<=b<n and grid[a][b] and (a,b) not in seen:
                        seen.add((a,b)); queue.append((a,b,dist+1))
            return -1
        longest = 0
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    time = nearest(i,j)
                    if time < 0: return -1
                    # longest 是滚动维护的历史最大值。新候选 time 不能改进时保留原值。
                    longest = max(longest,time)
        return longest

Solution = SolutionV1
