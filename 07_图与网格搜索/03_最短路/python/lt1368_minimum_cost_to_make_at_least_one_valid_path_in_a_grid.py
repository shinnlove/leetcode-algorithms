# LeetCode 1368 · 使网格图至少有一条有效路径的最小代价 / Minimum Cost to Make at Least One Valid Path in a Grid · Hard
# 配套笔记  ../LT_1368_图与网格搜索_使网格图至少有一条有效路径的最小代价.md
# 双端队列 BFS：顺着箭头走权重0，修改箭头后走权重1。0边入队首、1边入队尾，使首次正式弹出的节点拥有最小代价；过期重复节点跳过。
# 手算样例 1（参数列表 → 参考结果）  [[[1,1,1,1],[2,2,2,2],[1,1,1,1],[2,2,2,2]]] → 3
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #658
# https://leetcode.cn/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/
# 双端队列 BFS、BFS、DFS、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1368.Minimum%20Cost%20to%20Make%20at%20Least%20One%20Valid%20Path%20in%20a%20Grid/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1368.%20Minimum%20Cost%20to%20Make%20at%20Least%20One%20Valid%20Path%20in%20a%20Grid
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

# 解法 1 · 双端队列 BFS
# 顺着箭头走权重0，修改箭头后走权重1。0边入队首、1边入队尾，使首次正式弹出的节点拥有最小代价；过期重复节点跳过。 本题实际上也是最短路模型，只不过求解的是改变方向的最小次数。 在一个边权只有 0、1 的无向图中搜索最短路径可以使用双端队列进行 BFS。其原理是当前可以扩展到的点的权重为 0 时，将其加入队首；权重为 1 时，将其加入队尾。 > 如果某条边权值为 0，那么新拓展出的节点权值就和当前队首节点权值相同，显然可以作为下一次拓展的起点。
# m×n网格，时间O(mn)，辅助空间O(mn)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1368.Minimum%20Cost%20to%20Make%20at%20Least%20One%20Valid%20Path%20in%20a%20Grid/README.md
class SolutionV1:
    def minCost(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = [[0, 0], [0, 1], [0, -1], [1, 0], [-1, 0]]
        q = deque([(0, 0, 0)])
        vis = set()
        while q:
            i, j, d = q.popleft()
            if (i, j) in vis:
                continue
            # 2. 样例 1 中的一步  i=0, j=0, vis=set() → vis={(0,0)}。
            vis.add((i, j))
            if i == m - 1 and j == n - 1:
                return d
            for k in range(1, 5):
                x, y = i + dirs[k][0], j + dirs[k][1]
                if 0 <= x < m and 0 <= y < n:
                    if grid[i][j] == k:
                        q.appendleft((x, y, d))
                    else:
                        q.append((x, y, d + 1))
        return -1

# 解法 2 · BFS、DFS、动态规划
# 以 dfs(i + dx, j + dy, cost) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1368.%20Minimum%20Cost%20to%20Make%20at%20Least%20One%20Valid%20Path%20in%20a%20Grid
class SolutionV2:
  def minCost(self, grid: list[list[int]]) -> int:
    m = len(grid)
    n = len(grid[0])
    DIRS = ((0, 1), (0, -1), (1, 0), (-1, 0))
    dp = [[-1] * n for _ in range(m)]
    q = collections.deque()

    def dfs(i: int, j: int, cost: int) -> None:
      if i < 0 or i == m or j < 0 or j == n:
        return
      if dp[i][j] != -1:
        return
      dp[i][j] = cost
      q.append((i, j))
      dx, dy = DIRS[grid[i][j] - 1]
      dfs(i + dx, j + dy, cost)

    dfs(0, 0, 0)

    cost = 0
    while q:
      cost += 1
      # 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
      for _ in range(len(q)):
        i, j = q.popleft()
        for dx, dy in DIRS:
          dfs(i + dx, j + dy, cost)

    return dp[-1][-1]

Solution = SolutionV1



# 解法 3 · 哈希集合
# 时间 O(m * n)，空间 O(m * n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-cost-to-make-at-least-one-valid-path-in-a-grid.cpp
# Time:  O(m * n)
# Space: O(m * n)

# A* Search Algorithm without heap
class SolutionV3(object):
    def minCost(self, grid):
        """
        :type grid: List[List[int]]
        :rtype: int
        """
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [(0, 1), (0, -1), (1, 0), (-1, 0)]
        def a_star(grid, b, t):
            f, dh = 0, 1
            closer, detour = [b], []
            lookup = set()
            while closer or detour:
                if not closer:
                    f += dh
                    closer, detour = detour, closer
                b = closer.pop()
                if b in lookup:
                    continue
                lookup.add(b)
                if b == t:
                    return f
                for nd, (dr, dc) in enumerate(directions, 1):
                    nb = (b[0]+dr, b[1]+dc)
                    if not (0 <= nb[0] < len(grid) and 0 <= nb[1] < len(grid[0]) and nb not in lookup):
                        continue
                    (closer if nd == grid[b[0]][b[1]] else detour).append(nb)
            return -1

        return a_star(grid, (0, 0), (len(grid)-1, len(grid[0])-1))


# Time:  O(m * n)
# Space: O(m * n)
import collections


#  0-1 bfs solution
