# LeetCode 1786 · 从第一个节点出发到最后一个节点的受限路径数 / Number of Restricted Paths From First to Last Node · Medium
# 配套笔记  ../LT_1786_图与网格搜索_从第一个节点出发到最后一个节点的受限路径数.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[1,2,3],[1,3,3],[2,3,1],[1,4,2],[5,2,2],[3,5,1],[5,4,10]]] → 3
# 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #1643
# https://leetcode.cn/problems/number-of-restricted-paths-from-first-to-last-node/
# 堆优化 Dijkstra + 记忆化搜索、堆优化 Dijkstra + 动态规划、堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1786.Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1786.%20Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node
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

# 解法 1 · 堆优化 Dijkstra + 记忆化搜索
# 限制路径要求沿途到 $n$ 的最短路严格下降。先要求出每个点到 $n$ 的距离，再在这张「距离递减」的 DAG 上计数。 从 $n$ 做堆优化 Dijkstra 得到 $dist$。记忆化 $dfs(i)$：走向 $dist$ 更小的邻居，到达 $n$ 计 $1$，对 $10^9+7$ 取模。
# V 个点、E 条边。堆 Dijkstra 与按距离做递推或记忆化，时间 O((V+E)log(V+E))，辅助 O(V+E)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1786.Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node/README.md
class SolutionV1:
    def countRestrictedPaths(self, n: int, edges: list[list[int]]) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i):
            if i == n:
                return 1
            ans = 0
            for j, _ in g[i]:
                if dist[i] > dist[j]:
                    ans = (ans + dfs(j)) % mod
            return ans

        g = defaultdict(list)
        for u, v, w in edges:
            # 2. 样例 1 中的一步  v=2, w=3, g={} → g[1]=[(2,3)]。
            g[u].append((v, w))
            g[v].append((u, w))
        q = [(0, n)]
        dist = [inf] * (n + 1)
        dist[n] = 0
        mod = 10**9 + 7
        while q:
            _, u = heappop(q)
            for v, w in g[u]:
                if dist[v] > dist[u] + w:
                    dist[v] = dist[u] + w
                    heappush(q, (dist[v], v))
        return dfs(1)

# 解法 2 · 堆优化 Dijkstra + 动态规划
# 限制路径要求沿途到 $n$ 的最短路严格下降。若对每个点记忆化搜索，只走向距离更小的邻居，一条 $n$ 个点的链会把调用栈拉到 $2× 10^4$，超出递归上限。 瓶颈在这条下降链本身：每一步都进入尚未算完的更近点，搜索深度与 $n$ 同阶。 这些下降边构成有向无环图，点 $i$ 的方案数只依赖距离严格更小的邻居。 因此先从 $n$ 做堆优化 Dijkstra 得到 $dist$，再把节点按 $dist$ 升序处理。令 $f[n]=1$，对其余点把已算完的 $f[j]$ 加进来，并对 $10^9+7$ 取模。距离更小的点排在前面，依赖在累加时已经就绪。
# V 个点、E 条边。堆 Dijkstra 与按距离做递推或记忆化，时间 O((V+E)log(V+E))，辅助 O(V+E)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1786.Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node/README.md
class SolutionV2:
    def countRestrictedPaths(self, n: int, edges: list[list[int]]) -> int:
        g = defaultdict(list)
        for u, v, w in edges:
            g[u].append((v, w))
            g[v].append((u, w))
        dist = [inf] * (n + 1)
        dist[n] = 0
        q = [(0, n)]
        mod = 10**9 + 7
        while q:
            _, u = heappop(q)
            for v, w in g[u]:
                if dist[v] > dist[u] + w:
                    dist[v] = dist[u] + w
                    heappush(q, (dist[v], v))
        arr = list(range(1, n + 1))
        arr.sort(key=lambda i: dist[i])
        f = [0] * (n + 1)
        f[n] = 1
        for i in arr:
            for j, _ in g[i]:
                if dist[i] > dist[j]:
                    f[i] = (f[i] + f[j]) % mod
        return f[1]

# 解法 3 · 堆
# 时间 O((／V／ + ／E／)log ／V／)，空间 O(／E／ + ／V／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1786.%20Number%20of%20Restricted%20Paths%20From%20First%20to%20Last%20Node
class SolutionV3:
  def countRestrictedPaths(self, n: int, edges: list[list[int]]) -> int:
    graph = [[] for _ in range(n)]

    for u, v, w in edges:
      graph[u - 1].append((v - 1, w))
      graph[v - 1].append((u - 1, w))

    return self._dijkstra(graph, 0, n - 1)

  def _dijkstra(
      self,
      graph: list[list[tuple[int, int]]],
      src: int,
      dst: int,
  ) -> int:
    MOD = 10**9 + 7
    # ways[i] := the number of restricted path from i to n
    ways = [0] * len(graph)
    # dist[i] := the distance to the last node of i
    dist = [math.inf] * len(graph)

    ways[dst] = 1
    dist[dst] = 0
    minHeap = [(dist[dst], dst)]  # (d, u)

    while minHeap:
      d, u = heapq.heappop(minHeap)
      # 边界自测  令 d 恰好等于 dist[u]，不会进入这一分支。若改变比较符号，最小反例是什么？
      if d > dist[u]:
        continue
      for v, w in graph[u]:
        if d + w < dist[v]:
          dist[v] = d + w
          heapq.heappush(minHeap, (dist[v], v))
        if dist[v] < dist[u]:
          ways[u] += ways[v]
          ways[u] %= MOD

    return ways[src]

Solution = SolutionV1
