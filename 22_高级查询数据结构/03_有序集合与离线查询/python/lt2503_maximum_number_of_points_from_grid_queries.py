# LeetCode 2503 · 矩阵查询可获得的最大分数 / Maximum Number of Points From Grid Queries · Hard
# 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1213
# https://leetcode.cn/problems/maximum-number-of-points-from-grid-queries/
# 离线查询 + BFS + 优先队列（小根堆）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2503.Maximum%20Number%20of%20Points%20From%20Grid%20Queries/README.md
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

# 解法 1 · 离线查询 + BFS + 优先队列（小根堆）
# 每个查询要求从左上角出发，只能进入值严格小于查询值的格子，统计可达格数。若对每个查询单独做搜索， $k$ 与网格规模同阶时会重复访问大量格子。 查询相互独立且对阈值单调：阈值更大时可达集合只会扩张。将查询离线排序后，用小根堆维护当前边界上最小的格子，阈值升高时弹出所有小于该阈值的格子并扩展四邻。每个格子入堆一次，答案按原下标写回。
# 时间复杂度 O(k log k + mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数，而 k 为查询的个数。我们需要对 queries 数组进行排序，时间复杂度为 O(k log k)。矩阵中的每个单元格最多只会被访问一次，每一次入队和出队的时间复杂度为 O(log(mn))。因此，总时间复杂度为 O(k log k + mn log(mn))。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2503.Maximum%20Number%20of%20Points%20From%20Grid%20Queries/README.md
class SolutionV1:
    def maxPoints(self, grid: list[list[int]], queries: list[int]) -> list[int]:
        m, n = len(grid), len(grid[0])
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        qs = sorted((v, i) for i, v in enumerate(queries))
        ans = [0] * len(qs)
        q = [(grid[0][0], 0, 0)]
        cnt = 0
        vis = [[False] * n for _ in range(m)]
        vis[0][0] = True
        for v, k in qs:
            while q and q[0][0] < v:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                _, i, j = heappop(q)
                cnt += 1
                for a, b in pairwise((-1, 0, 1, 0, -1)):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n and not vis[x][y]:
                        heappush(q, (grid[x][y], x, y))
                        vis[x][y] = True
            ans[k] = cnt
        return ans

Solution = SolutionV1



# 解法 2 · 堆、排序
# 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(mnlog mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2503.%20Maximum%20Number%20of%20Points%20From%20Grid%20Queries
from dataclasses import dataclass


@dataclass(frozen=True)
class IndexedQueryV2:
  queryIndex: int
  query: int

  def __iter__(self):
    yield self.queryIndex
    yield self.query


class SolutionV2:
  def maxPoints(self, grid: list[list[int]], queries: list[int]) -> list[int]:
    DIRS = ((0, 1), (1, 0), (0, -1), (-1, 0))
    m = len(grid)
    n = len(grid[0])
    ans = [0] * len(queries)
    minHeap = [(grid[0][0], 0, 0)]  # (grid[i][j], i, j)
    seen = {(0, 0)}
    accumulate = 0

    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    for queryIndex, query in sorted([IndexedQueryV2(i, query)
                                     for i, query in enumerate(queries)],
                                    key=lambda x: x.query):
      while minHeap:
        # 取出当前优先级最高的候选，后续更新可能产生新的候选。
        val, i, j = heapq.heappop(minHeap)
        if val >= query:
          # The smallest neighbor is still larger than `query`, so no need to
          # keep exploring. Re-push (i, j, grid[i][j]) back to the `minHeap`.
          heapq.heappush(minHeap, (val, i, j))
          break
        accumulate += 1
        for dx, dy in DIRS:
          x = i + dx
          y = j + dy
          if x < 0 or x == m or y < 0 or y == n:
            continue
          if (x, y) in seen:
            continue
          heapq.heappush(minHeap, (grid[x][y], x, y))
          seen.add((x, y))
      ans[queryIndex] = accumulate

    return ans

# 解法 3 · 广度优先搜索, 堆, 前缀和, 二分查找
# 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。
# 时间 O((m * n + q) * log(m * n))，空间 O(m * n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-points-from-grid-queries.cpp
# Time:  O((m * n + q) * log(m * n))
# Space: O(m * n)

import heapq


# bfs, heap, prefix sum, binary search
class SolutionV3(object):
    def maxPoints(self, grid, queries):
        """
        :type grid: List[List[int]]
        :type queries: List[int]
        :rtype: List[int]
        """
        directions = [(0, 1), (0, -1), (1, 0), (-1, 0)]
        min_heap = [(grid[0][0], 0, 0)]
        lookup = [[False]*len(grid[0]) for _ in range(len(grid))]
        lookup[0][0] = True
        mx = 0
        cnt = collections.Counter()
        while min_heap:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            curr, i, j = heapq.heappop(min_heap)
            mx = max(mx, curr)
            cnt[mx] += 1
            for di, dj in directions:
                ni, nj = i+di, j+dj
                if not (0 <= ni < len(grid) and
                        0 <= nj < len(grid[0]) and
                        not lookup[ni][nj]):
                    continue
                lookup[ni][nj] = True
                heapq.heappush(min_heap, (grid[ni][nj], ni, nj))
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        vals = sorted(cnt.keys())
        prefix = [0]*(len(vals)+1)
        for i in range(len(vals)):
            prefix[i+1] += prefix[i]+cnt[vals[i]]
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return map(lambda x: prefix[bisect.bisect_left(vals, x)], queries)
