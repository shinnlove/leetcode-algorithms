# LeetCode 3552 · 网格传送门旅游 / Grid Teleportation Traversal · Medium
# 配套笔记  ../LT_3552_图与网格搜索_网格传送门旅游.md
# 手算样例 1（参数列表 → 参考结果）  [["A..",".A.","..."]] → 2
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #1416
# https://leetcode.cn/problems/grid-teleportation-traversal/
# 0-1 BFS、堆、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3552.Grid%20Teleportation%20Traversal/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3552.%20Grid%20Teleportation%20Traversal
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

# 解法 1 · 0-1 BFS
# 普通四向移动代价为 $1$，同字母传送代价为 $0$，且墙不可入。这是边权仅含 $0$、 $1$ 的最短路，0-1 BFS 优于通用 Dijkstra。 传送门按字母建表，第一次走到某字母时把该字母全部出口从队头扩展并把该字母从表中删除，避免重复传送。队尾放普通一步，队头放零代价传送。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3552.Grid%20Teleportation%20Traversal/README.md
class SolutionV1:
    def minMoves(self, matrix: list[str]) -> int:
        m, n = len(matrix), len(matrix[0])
        g = defaultdict(list)
        for i, row in enumerate(matrix):
            for j, c in enumerate(row):
                if c.isalpha():
                    g[c].append((i, j))
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        dist = [[inf] * n for _ in range(m)]
        dist[0][0] = 0
        q = deque([(0, 0)])
        while q:
            i, j = q.popleft()
            d = dist[i][j]
            if i == m - 1 and j == n - 1:
                return d
            c = matrix[i][j]
            if c in g:
                for x, y in g[c]:
                    if d < dist[x][y]:
                        dist[x][y] = d
                        # 2. 样例 1 中的一步  x=1, y=1, q=[] → q=[(1,1)]。
                        q.appendleft((x, y))
                del g[c]
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if (
                    0 <= x < m
                    and 0 <= y < n
                    and matrix[x][y] != "#"
                    and d + 1 < dist[x][y]
                ):
                    dist[x][y] = d + 1
                    q.append((x, y))
        return -1

# 解法 2 · 堆、哈希集合
# 时间 O(mnlog mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3552.%20Grid%20Teleportation%20Traversal
class SolutionV2:
  # Similar to 3341. Find Minimum Time to Reach Last Room I
  def minMoves(self, matrix: list[str]) -> int:
    if matrix[-1][-1] == '#':
      return -1

    teleportPositions = [[] for _ in range(26)]

    for i, row in enumerate(matrix):
      for j, c in enumerate(row):
        if c not in ('.', '#'):
          teleportPositions[ord(c) - ord('A')].append((i, j))

    return self._dijkstra(matrix, teleportPositions,
                          (0, 0), (len(matrix) - 1, len(matrix[0]) - 1))

  def _dijkstra(
      self,
      matrix: list[str],
      teleportPositions: list[list[tuple[int, int]]],
      src: tuple[int, int],
      dst: tuple[int, int],
  ) -> int:
    DIRS = [(0, 1), (1, 0), (0, -1), (-1, 0)]
    m = len(matrix)
    n = len(matrix[0])
    dist = [[math.inf] * n for _ in range(m)]
    seen = set()

    dist[0][0] = 0
    minHeap = [(dist[0][0], src)]  # (d, u)

    while minHeap:
      d, u = heapq.heappop(minHeap)
      if u == dst:
        return d
      i, j = u
      if d > dist[i][j]:
        continue
      c = matrix[i][j]
      if c.isupper() and c not in seen:
        seen.add(c)
        for x, y in teleportPositions[ord(c) - ord('A')]:
          if d < dist[x][y]:
            dist[x][y] = d
            heapq.heappush(minHeap, (d, (x, y)))
      for dx, dy in DIRS:
        x = i + dx
        y = j + dy
        if x < 0 or x == m or y < 0 or y == n:
          continue
        if matrix[x][y] == '#':
          continue
        if d + 1 < dist[x][y]:
          dist[x][y] = d + 1
          heapq.heappush(minHeap, (d + 1, (x, y)))

    return -1

Solution = SolutionV1



# 解法 3 · 广度优先搜索
# 与首解相比，省去散列表。 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
# 时间 O(m * n)，空间 O(m * n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/grid-teleportation-traversal.cpp
# Time:  O(m * n)
# Space: O(m * n)

import collections


# 0-1 bfs
class SolutionV3(object):
    def minMoves(self, matrix):
        """
        :type matrix: List[str]
        :rtype: int
        """
        DIRECTIONS = [(0, -1), (0, 1), (-1, 0), (1, 0)]
        m, n = len(matrix), len(matrix[0])
        lookup = [[] for _ in range(26)]
        for i in range(m):
            for j in range(n):
                if matrix[i][j] in ".#":
                    continue
                lookup[ord(matrix[i][j])-ord('A')].append((i, j))
        lookup2 = [[False]*len(matrix[0]) for _ in range(m)]
        dq = collections.deque([(0, 0, 0)])
        while dq:
            step, i, j = dq.popleft()
            if lookup2[i][j]:
                continue
            lookup2[i][j] = True
            if (i, j) == (m-1, n-1):
                return step
            for di, dj in DIRECTIONS:
                ni, nj = i+di, j+dj
                if not (0 <= ni < m and 0 <= nj < n and matrix[ni][nj] != '#' and not lookup2[ni][nj]):
                    continue
                dq.append((step+1, ni, nj))
            if matrix[i][j] == '.':
                continue
            for ni, nj in lookup[ord(matrix[i][j])-ord('A')]:
                if lookup2[ni][nj]:
                    continue
                dq.appendleft((step, ni, nj))
            lookup[ord(matrix[i][j])-ord('A')] = []
        return -1
