# LeetCode 407 · 接雨水 II / Trapping Rain Water II · Hard
# 配套笔记  ../LT_0407_图与网格搜索_接雨水_II.md
# 二维无法独立预处理两侧，最小堆维护外边界。
# 手算样例 1（参数列表 → 参考结果）  [[[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]] → 4
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #506
# https://leetcode.cn/problems/trapping-rain-water-ii/
# 优先队列（小根堆）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0407.Trapping%20Rain%20Water%20II/README.md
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

# 解法 1 · 优先队列（小根堆）
# 一维接雨水可用左右最高柱，二维无法用两根指针。水从边界溢出，某格最终水位由「从边界进入的最低瓶颈」决定。 把边界高度放入小根堆并向内扩展：弹出当前最低围栏 $h$，邻格若更矮则积 $h-height$，再以 $max(h,height)$ 作为新围栏入堆。 小根堆保证先处理最矮瓶颈，水位单调不降，每个格子只入堆一次。 接雨水问题的变种，由于矩阵的边界上的高度是确定的，因此可以将矩阵的边界上的高度加入优先队列，然后从优先队列中取出最小的高度，然后将其四周的高度与其比较，如果四周的高度小于当前高度，则可以接雨水，接雨水的体积为当前高度减去四周的高度，然后将较大的高度加入优先队列，重复上述过程，直到优先队列为空。
# 时间复杂度 O(mn log (mn))，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0407.Trapping%20Rain%20Water%20II/README.md
class SolutionV1:
    def trapRainWater(self, heightMap: list[list[int]]) -> int:
        m, n = len(heightMap), len(heightMap[0])
        vis = [[False] * n for _ in range(m)]
        pq = []
        for i in range(m):
            for j in range(n):
                if i == 0 or i == m - 1 or j == 0 or j == n - 1:
                    heappush(pq, (heightMap[i][j], i, j))
                    # 1. 记录已访问的位置 i, j。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[i][j] = True
        ans = 0
        # 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        while pq:
            h, i, j = heappop(pq)
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if x >= 0 and x < m and y >= 0 and y < n and not vis[x][y]:
                    ans += max(0, h - heightMap[x][y])
                    # 3. 记录已访问的位置 x, y。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[x][y] = True
                    heappush(pq, (max(h, heightMap[x][y]), x, y))
        return ans

Solution = SolutionV1



# 解法 2 · 堆、哈希集合
# 时间 O(mnlog mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/407.%20Trapping%20Rain%20Water%20II
class SolutionV2:
  def trapRainWater(self, heightMap: list[list[int]]) -> int:
    DIRS = ((0, 1), (1, 0), (0, -1), (-1, 0))
    m = len(heightMap)
    n = len(heightMap[0])
    ans = 0
    minHeap = []
    seen = set()

    for i in range(m):
      heapq.heappush(minHeap, (heightMap[i][0], i, 0))
      heapq.heappush(minHeap, (heightMap[i][n - 1], i, n - 1))
      seen.add((i, 0))
      seen.add((i, n - 1))

    for j in range(1, n - 1):
      heapq.heappush(minHeap, (heightMap[0][j], 0, j))
      heapq.heappush(minHeap, (heightMap[m - 1][j], m - 1, j))
      seen.add((0, j))
      seen.add((m - 1, j))

    while minHeap:
      h, i, j = heapq.heappop(minHeap)
      for dx, dy in DIRS:
        x = i + dx
        y = j + dy
        if x < 0 or x == m or y < 0 or y == n:
          continue
        if (x, y) in seen:
          continue
        if heightMap[x][y] < h:
          # 本轮对 ans 的贡献是 h - heightMap[x][y]。手推时保留累加前后的两个值，检查是否多算了一次。
          ans += h - heightMap[x][y]
          # Fill water in grid[x][y].
          heapq.heappush(minHeap, (h, x, y))
        else:
          heapq.heappush(minHeap, (heightMap[x][y], x, y))
        seen.add((x, y))

    return ans
