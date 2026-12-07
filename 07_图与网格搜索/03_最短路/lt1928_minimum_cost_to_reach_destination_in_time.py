# LeetCode 1928 · 规定时间内到达终点的最小花费 / Minimum Cost to Reach Destination in Time · Hard
# 07_图与网格搜索 / 03_最短路 · 全局 #891
# https://leetcode.cn/problems/minimum-cost-to-reach-destination-in-time/
# 动态规划、堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1928.Minimum%20Cost%20to%20Reach%20Destination%20in%20Time/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1928.%20Minimum%20Cost%20to%20Reach%20Destination%20in%20Time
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

# 解法 1 · 动态规划
# 边权含时间与过路费两维，最短路若只优化费用会超时限，只优化时间则费用不是最小。 $maxTime≤ 1000$、 $n≤ 1000$，可用时间作为一层 DP。 令 $f[i][j]$ 为恰好用时 $i$ 到达城市 $j$ 的最小费用。按时间升序，对每条边做一次松弛，相当于在「时间—城市」图上的最短路。 终点在所有可行时间上取最小费用，不存在则返回 $-1$。 我们定义 $f[i][j]$ 表示经过 $i$ 分钟，从城市 $0$ 到达城市 $j$ 的最小花费。初始时 $f[0][0] = passingFees[0]$，其余的 $f[0][j] = +\infty$。 接下来，我们在 $[1, maxTime]$ 的时间范围内，遍历所有的边，对于每一条边 $(x, y, t)$，如果 $t ≤ i$，那么我们：
# 时间复杂度 O(maxTime(m + n))，空间复杂度 O(maxTime n)。其中 m 和 n 分别是边的数量和城市的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1928.Minimum%20Cost%20to%20Reach%20Destination%20in%20Time/README.md
class SolutionV1:
    def minCost(
        self, maxTime: int, edges: list[list[int]], passingFees: list[int]
    ) -> int:
        m, n = maxTime, len(passingFees)
        f = [[inf] * n for _ in range(m + 1)]
        f[0][0] = passingFees[0]
        for i in range(1, m + 1):
            for x, y, t in edges:
                if t <= i:
                    f[i][x] = min(f[i][x], f[i - t][y] + passingFees[x])
                    f[i][y] = min(f[i][y], f[i - t][x] + passingFees[y])
        ans = min(f[i][n - 1] for i in range(m + 1))
        return ans if ans < inf else -1

# 解法 2 · 堆
# 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。
# 时间 O((／V／ + ／E／)log ／V／)，空间 O(／E／ + ／V／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1928.%20Minimum%20Cost%20to%20Reach%20Destination%20in%20Time
class SolutionV2:
  def minCost(
      self,
      maxTime: int,
      edges: list[list[int]],
      passingFees: list[int],
  ) -> int:
    n = len(passingFees)
    graph = [[] for _ in range(n)]

    for u, v, w in edges:
      graph[u].append((v, w))
      graph[v].append((u, w))

    return self._dijkstra(graph, 0, n - 1, maxTime, passingFees)

  def _dijkstra(
      self,
      graph: list[list[tuple[int, int]]],
      src: int,
      dst: int,
      maxTime: int,
      passingFees: list[int],
  ) -> int:
    # cost[i] := the minimum cost to reach the i-th city
    cost = [math.inf] * len(graph)
    # dist[i] := the minimum time to reach the i-th city
    dist = [maxTime + 1] * len(graph)

    cost[src] = passingFees[src]
    dist[src] = 0
    minHeap = [(cost[src], dist[src], src)]  # (cost[u], dist[u], u)

    while minHeap:
      # 取出当前优先级最高的候选，后续更新可能产生新的候选。
      currCost, d, u = heapq.heappop(minHeap)
      if u == dst:
        return cost[dst]
      if d > dist[u] and currCost > cost[u]:
        continue
      for v, w in graph[u]:
        if d + w > maxTime:
          continue
        # Go from u -> v.
        if currCost + passingFees[v] < cost[v]:
          cost[v] = currCost + passingFees[v]
          dist[v] = d + w
          heapq.heappush(minHeap, (cost[v], dist[v], v))
        elif d + w < dist[v]:
          dist[v] = d + w
          heapq.heappush(minHeap, (currCost + passingFees[v], dist[v], v))

    return -1

Solution = SolutionV1



# 解法 3 · Dijkstra's algorithm
# 代码使用优先队列、散列表。与首解相比，省去二维状态表。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O((／E／ + ／V／) * log／V／) = O(／E／ * log／V／),，空间 O(／E／ + ／V／) = O(／E／)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-cost-to-reach-destination-in-time.cpp
# Time:  O((|E| + |V|) * log|V|) = O(|E| * log|V|),
#        if we can further to use Fibonacci heap, it would be O(|E| + |V| * log|V|)
# Space: O(|E| + |V|) = O(|E|)

import collections
import heapq


# Dijkstra's algorithm
class SolutionV3(object):
    def minCost(self, maxTime, edges, passingFees):
        """
        :type maxTime: int
        :type edges: List[List[int]]
        :type passingFees: List[int]
        :rtype: int
        """        
        adj = [[] for i in range(len(passingFees))]
        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))
        best = collections.defaultdict(lambda:float("inf"))
        best[0] = 0
        min_heap = [(passingFees[0], 0, 0)]
        while min_heap:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            result, u, w = heapq.heappop(min_heap)
            if w > maxTime:  # state with best[u] < w can't be filtered, which may have less cost
                continue
            if u == len(passingFees)-1:
                return result
            for v, nw in adj[u]:
                if w+nw < best[v]:  # from less cost to more cost, only need to check state with less time
                    best[v] = w+nw
                    heapq.heappush(min_heap, (result+passingFees[v], v, w+nw))
        return -1
