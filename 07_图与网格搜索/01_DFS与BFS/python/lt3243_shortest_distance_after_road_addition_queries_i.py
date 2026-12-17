# LeetCode 3243 · 新增道路查询后的最短距离 I / Shortest Distance After Road Addition Queries I · Medium
# 配套笔记  ../LT_3243_图与网格搜索_新增道路查询后的最短距离_I.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[2,4],[0,2],[0,4]]] → [3,2,1]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1564
# https://leetcode.cn/problems/shortest-distance-after-road-addition-queries-i/
# BFS、按节点编号做 DAG 最短路、增量传播发生改善的距离
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3243.Shortest%20Distance%20After%20Road%20Addition%20Queries%20I/README.md
# 本版依据题面独立实现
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

# 解法 1 · BFS
# 初始为链 $0\to 1\to…\to n-1$，每次加一条向前的边后问 $0$ 到 $n-1$ 的最短路。 $n,q≤ 500$，每次重新最短路可以接受。 边权为 $1$，BFS 即可。加边后从 $0$ 再搜一层，把距离写入答案。总时间 $O(q(n+q))$。
# 时间复杂度 O(q(n + q))，空间复杂度 O(n + q)。其中 n 和 q 分别为城市数量和查询数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3243.Shortest%20Distance%20After%20Road%20Addition%20Queries%20I/README.md
class SolutionV1:
    def shortestDistanceAfterQueries(
        self, n: int, queries: list[list[int]]
    ) -> list[int]:
        def bfs(i: int) -> int:
            q = deque([i])
            vis = [False] * n
            # 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = True
            d = 0
            while 1:
                # 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                for _ in range(len(q)):
                    u = q.popleft()
                    if u == n - 1:
                        return d
                    for v in g[u]:
                        if not vis[v]:
                            # 3. 记录已访问的位置 v。若其他路径也能到达这里，需要判断标记的有效期。
                            vis[v] = True
                            q.append(v)
                d += 1

        g = [[i + 1] for i in range(n - 1)]
        ans = []
        for u, v in queries:
            # 4. 样例 1 中的一步  v=4, g[2]=[3], u=2 → g[2]=[3,4]。
            g[u].append(v)
            ans.append(bfs(0))
        return ans

# 解法 2 · 按节点编号做 DAG 最短路
# 道路一律从小编号指向大编号，节点编号本身就是拓扑序。每次插边后从左向右松弛一次，交叉捷径也能正确处理。
# q 次查询总时间 O(q(n+q))，辅助 O(n+q)。
# 本版依据题面独立实现
class SolutionV2:
    def shortestDistanceAfterQueries(self,n,queries):
        graph = [[i+1] if i+1<n else [] for i in range(n)]
        ans = []
        for u,v in queries:
            graph[u].append(v)
            dist = list(range(n))
            for a, dests in enumerate(graph):
                for b in dests:
                    dist[b] = min(dist[b], dist[a]+1)
            ans.append(dist[-1])
        return ans

# 解法 3 · 增量传播发生改善的距离
# 保留从 0 到每个节点的最短距离。新边无法让终点更近时直接返回；只有插边终点的距离下降才需要更新后续节点。按编号扫描可保证每轮每条后续边至多处理一次。
# 每次最坏 O(n+q)，总时间 O(q(n+q))，辅助 O(n+q)。
# 本版依据题面独立实现
class SolutionV3:
    def shortestDistanceAfterQueries(self,n,queries):
        g=[[] for _ in range(n)]
        for i in range(n-1): g[i].append(i+1)
        dist=list(range(n)); ans=[]
        for a,b in queries:
            g[a].append(b)
            if dist[a]+1 < dist[b]:
                dist[b]=dist[a]+1
                for u in range(b,n):
                    for v in g[u]:
                        dist[v]=min(dist[v],dist[u]+1)
            ans.append(dist[-1])
        return ans

Solution = SolutionV1
