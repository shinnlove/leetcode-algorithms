# LeetCode 2608 · 图中的最短环 / Shortest Cycle in a Graph · Hard
# 配套笔记  ../LT_2608_图与网格搜索_图中的最短环.md
# 手算样例 1（参数列表 → 参考结果）  [7,[[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]] → 3
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1618
# https://leetcode.cn/problems/shortest-cycle-in-a-graph/
# 枚举删除的边 + BFS、枚举点 + BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2608.Shortest%20Cycle%20in%20a%20Graph/README.md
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

# 解法 1 · 枚举删除的边 + BFS
# 无向图最短环可对每条边「删边后求两端最短路」。 $n ≤ 1000$、 $m ≤ 1000$，每次 BFS 为 $O(n+m)$，总时间 $O(m(n+m))$ 可接受。 环必然包含某条边 $(u,v)$，删去它后 $u$ 到 $v$ 的最短路长度加 $1$ 即含该边的最短环。对全部边取最小；若均不连通则无环。
# 时间复杂度 O(m^2)，空间复杂度 O(m + n)。其中 m 和 n 分别为数组 edges 的长度以及顶点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2608.Shortest%20Cycle%20in%20a%20Graph/README.md
class SolutionV1:
    def findShortestCycle(self, n: int, edges: list[list[int]]) -> int:
        def bfs(u: int, v: int) -> int:
            dist = [inf] * n
            dist[u] = 0
            q = deque([u])
            while q:
                i = q.popleft()
                for j in g[i]:
                    if (i, j) != (u, v) and (j, i) != (u, v) and dist[j] == inf:
                        dist[j] = dist[i] + 1
                        q.append(j)
            return dist[v] + 1

        g = defaultdict(set)
        for u, v in edges:
            # 样例 1 中的一步  v=1, g={}, u=0 → g[0]={1}。
            g[u].add(v)
            g[v].add(u)
        ans = min(bfs(u, v) for u, v in edges)
        return ans if ans < inf else -1

# 解法 2 · 枚举点 + BFS
# 方法一对每条边各做一次 BFS。改为以每个顶点为源做一次 BFS：首次遇到非父节点的已访问邻居，即闭合一条环，长度为两边距离之和加 $1$。 边数较大时源点次数更少，复杂度变为 $O(n(n+m))$，实现上无需反复删边。
# 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别为数组 edges 的长度以及顶点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2608.Shortest%20Cycle%20in%20a%20Graph/README.md
class SolutionV2:
    def findShortestCycle(self, n: int, edges: list[list[int]]) -> int:
        def bfs(u: int) -> int:
            dist = [-1] * n
            dist[u] = 0
            q = deque([(u, -1)])
            ans = inf
            while q:
                u, fa = q.popleft()
                for v in g[u]:
                    if dist[v] < 0:
                        dist[v] = dist[u] + 1
                        q.append((v, u))
                    elif v != fa:
                        # ans 是滚动维护的历史最小值。新候选 dist[u] + dist[v] + 1 不能改进时保留原值。
                        ans = min(ans, dist[u] + dist[v] + 1)
            return ans

        g = defaultdict(list)
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        ans = min(bfs(i) for i in range(n))
        return ans if ans < inf else -1

Solution = SolutionV1



# 解法 3 · 广度优先搜索
# 时间 O(n^2)，空间 O(n + e)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-cycle-in-a-graph.cpp
# Time:  O(n^2)
# Space: O(n + e)

# bfs
class SolutionV3(object):
    def findShortestCycle(self, n, edges):
        """
        :type n: int
        :type edges: List[List[int]]
        :rtype: int
        """
        INF = float("inf")
        def bfs(u):
            result = INF
            dist = [float("inf")]*len(adj)
            dist[u] = 0
            q = [u]
            while q:
                new_q = []
                for u in q:
                    for v in adj[u]:
                        if dist[v] != INF:
                            assert(abs(dist[v]-dist[u]) <= 1)
                            if dist[v] != dist[u]-1:
                                result = min(result, 1+dist[u]+dist[v])  # d = dist[u]+1 >= 2, check if any cycle of length 2*d-1 or 2*d exists
                            continue
                        dist[v] = dist[u]+1
                        new_q.append(v)
                if result != INF:  # a cycle of length 2*d-1 or 2*d was found, early return
                    break
                q = new_q
            return result

        adj = [[] for _ in range(n)]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
        result = min(bfs(u) for u in range(n))
        return result if result != INF else -1
