# LeetCode 2203 · 包含要求路径的最小带权子图 / Minimum Weighted Subgraph With the Required Paths · Hard
# 配套笔记  ../LT_2203_图与网格搜索_包含要求路径的最小带权子图.md
# 手算样例 1（参数列表 → 参考结果）  [6,[[0,2,2],[0,5,6],[1,0,3],[1,4,5],[2,1,1],[2,3,3],[2,3,4],[3,4,2],[4,5,1]],0,1,5] → 9
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #1290
# https://leetcode.cn/problems/minimum-weighted-subgraph-with-the-required-paths/
# 堆
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2203.%20Minimum%20Weighted%20Subgraph%20With%20the%20Required%20Paths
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

# 解法 1 · 堆
# 时间 O(／V／log ／E／)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2203.%20Minimum%20Weighted%20Subgraph%20With%20the%20Required%20Paths
class SolutionV1:
  def minimumWeight(
      self,
      n: int,
      edges: list[list[int]],
      src1: int,
      src2: int,
      dest: int,
  ) -> int:
    graph = [[] for _ in range(n)]
    reversedGraph = [[] for _ in range(n)]

    for u, v, w in edges:
      # 1. 样例 1 中的一步  v=2, w=2, graph[0]=[] → graph[0]=[(2,2)]。
      graph[u].append((v, w))
      reversedGraph[v].append((u, w))

    fromSrc1 = self._dijkstra(graph, src1)
    fromSrc2 = self._dijkstra(graph, src2)
    fromDest = self._dijkstra(reversedGraph, dest)
    minWeight = min(a + b + c for a, b, c in zip(fromSrc1, fromSrc2, fromDest))
    return -1 if minWeight == math.inf else minWeight

  def _dijkstra(
      self,
      graph: list[list[tuple[int, int]]],
      src: int,
  ) -> list[int]:
    dist = [math.inf] * len(graph)

    dist[src] = 0
    minHeap = [(dist[src], src)]  # (d, u)

    while minHeap:
      d, u = heapq.heappop(minHeap)
      # 2. 边界自测  令 d 恰好等于 dist[u]，不会进入这一分支。若改变比较符号，最小反例是什么？
      if d > dist[u]:
        continue
      for v, w in graph[u]:
        if d + w < dist[v]:
          dist[v] = d + w
          heapq.heappush(minHeap, (dist[v], v))

    return dist

Solution = SolutionV1



# 解法 2 · 枚举三条最短路的交汇点
# 需要一张同时包含 $src_1 \to dest$ 与 $src_2 \to dest$ 的子图，且权和最小。分别取两条最短路再并起来，会在交汇之前重复计权，也不保证全局最优。 $n, m ≤ 10^5$，不能枚举子图。 两条路径最终都到达 $dest$，因此必有某个交汇点 $p$（可以就是 $dest$）。最优子图由三条最短路拼成： $src_1 \to p$、 $src_2 \to p$ 以及 $p \to dest$。 为此在原图上从 $src_1$、 $src_2$ 各跑一次 Dijkstra，再把边反向后从 $dest$ 跑一次，得到 $d_1$、 $d_2$、 $d_3$。枚举每个点作为 $p$，取 $d_1[p]+d_2[p]+d_3[p]$ 的最小值；若仍为无穷则不存在。
# 时间复杂度 O(m log n)。其中 m 表示数组 edges 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2203.Minimum%20Weighted%20Subgraph%20With%20the%20Required%20Paths/README.md
class SolutionV2:
    def minimumWeight(
        self, n: int, edges: list[list[int]], src1: int, src2: int, dest: int
    ) -> int:
        def dijkstra(g, u):
            dist = [inf] * n
            dist[u] = 0
            q = [(0, u)]
            while q:
                d, u = heappop(q)
                # 边界自测  令 d 恰好等于 dist[u]，不会进入这一分支。若改变比较符号，最小反例是什么？
                if d > dist[u]:
                    continue
                for v, w in g[u]:
                    if dist[v] > dist[u] + w:
                        dist[v] = dist[u] + w
                        heappush(q, (dist[v], v))
            return dist

        g = defaultdict(list)
        rg = defaultdict(list)
        for f, t, w in edges:
            g[f].append((t, w))
            rg[t].append((f, w))
        d1 = dijkstra(g, src1)
        d2 = dijkstra(g, src2)
        d3 = dijkstra(rg, dest)
        ans = min(sum(v) for v in zip(d1, d2, d3))
        return -1 if ans >= inf else ans
