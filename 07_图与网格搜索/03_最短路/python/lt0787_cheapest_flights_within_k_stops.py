# LeetCode 787 · K 站中转内最便宜的航班 / Cheapest Flights Within K Stops · Medium
# 配套笔记  ../LT_0787_图与网格搜索_K_站中转内最便宜的航班.md
# 最多 K 次中转使步数成为状态，不能只保存一个距离。
# 手算样例 1（参数列表 → 参考结果）  [4,[[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]],0,3,1] → 700
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #208
# https://leetcode.cn/problems/cheapest-flights-within-k-stops/
# Bellman Ford 算法、DFS + 记忆化搜索、Dijkstra's Algorithm
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0787.Cheapest%20Flights%20Within%20K%20Stops/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cheapest-flight-path.md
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

# 解法 1 · Bellman Ford 算法
# 最多 $k$ 次中转的最便宜机票，边权非负但中转限制使普通 Dijkstra 要带上剩余步数。 $n≤ 100$，限制松弛轮次的 Bellman-Ford 更直接。 最多 $k$ 次中转即最多 $k+1$ 条边。每轮用上一轮的距离备份松弛，避免同一轮内走多条边。 $k+1$ 轮后 $dist[dst]$ 若仍为无穷则无解。 每轮只使用上一轮距离备份，保证增加至多一条航线；中转 k 次最多乘 k+1 段。直接原地用本轮更新值继续松弛会越过步数限制。
# 时间 O((k+1)(E+n))，空间 O(n)；每轮备份 n 个距离后松弛全部 E 条航线。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0787.Cheapest%20Flights%20Within%20K%20Stops/README.md
class SolutionV1:
    def findCheapestPrice(
        self, n: int, flights: list[list[int]], src: int, dst: int, k: int
    ) -> int:
        INF = 0x3F3F3F3F
        dist = [INF] * n
        # 样例 1 中的一步  src=0 → dist[0]=0。
        dist[src] = 0
        for _ in range(k + 1):
            backup = dist.copy()
            for f, t, p in flights:
                dist[t] = min(dist[t], backup[f] + p)
        return -1 if dist[dst] == INF else dist[dst]

# 解法 2 · DFS + 记忆化搜索
# Bellman-Ford 枚举全部边。从 $src$ 出发、还剩 $k$ 条边时的最小花费也可记忆化搜索：到达 $dst$ 为 $0$，边用尽为无穷。 $dfs(u,k)$ 枚举出边。边数仍是 $k+1$（含出发）。状态 $O(nk)$。 dfs(u,remaining) 表示从 u 出发、最多再走 remaining 条航线的最低成本。记忆化键必须同时含城市与剩余步数；走到终点返回零，额度耗尽且未到终点返回不可达。
# 时间 O((k+1)n²)，空间 O(n²)，邻接矩阵与记忆化数组均为平方规模。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0787.Cheapest%20Flights%20Within%20K%20Stops/README.md
class SolutionV2:
    def findCheapestPrice(
        self, n: int, flights: list[list[int]], src: int, dst: int, k: int
    ) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(u, k):
            if u == dst:
                return 0
            if k <= 0:
                return inf
            k -= 1
            ans = inf
            for v, p in g[u]:
                # 2. ans 是滚动维护的历史最小值。新候选 dfs(v, k) + p 不能改进时保留原值。
                ans = min(ans, dfs(v, k) + p)
            return ans

        g = defaultdict(list)
        for u, v, p in flights:
            g[u].append((v, p))
        ans = dfs(src, k + 1)
        return -1 if ans >= inf else ans

# 解法 3 · Dijkstra's Algorithm
# We want the cheapest cost to go from `src` to `dst`, but we can take at most `k` stops (so at most `k+1` flights/edges). Normal Dijkstra finds the cheapest path, but it ignores stop limits. So we treat a "state" as: (current city, how many stops used). That way, reaching the same city with different stop counts is considered different, and we can enforce the limit. We always expand the currently cheapest state first using a…
# 时间: O(n · K + m · K · log(m · K)), commonly written as O(m · k · log(m · k)) 空间: O(m + n · K + m · K)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cheapest-flight-path.md
class SolutionV3:
    def findCheapestPrice(self, n: int, flights: List[List[int]], src: int, dst: int, k: int) -> int:
        INF = float("inf")
        adj = [[] for _ in range(n)]
        dist = [[INF] * (k + 5) for _ in range(n)]
        for u, v, cst in flights:
            adj[u].append([v, cst])

        dist[src][0] = 0
        minHeap = [(0, src, -1)] # cost, node, stops
        while len(minHeap):
            cst, node, stops = heapq.heappop(minHeap)
            if dst == node: return cst
            if stops == k or dist[node][stops + 1] < cst:
                continue
            for nei, w in adj[node]:
                nextCst = cst + w
                nextStops = 1 + stops
                if dist[nei][nextStops + 1] > nextCst:
                    dist[nei][nextStops + 1] = nextCst
                    heapq.heappush(minHeap, (nextCst, nei, nextStops))

        return -1

Solution = SolutionV1
