# LeetCode 743 · 网络延迟时间 / Network Delay Time · Medium
# 配套笔记  ../LT_0743_图与网格搜索_网络延迟时间.md
# 非负边权 Dijkstra，丢弃过期堆条目。
# 手算样例 1（参数列表 → 参考结果）  [[[2,1,1],[2,3,1],[3,4,1]],4,2] → 2
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #417
# https://leetcode.cn/problems/network-delay-time/
# 朴素 Dijkstra 算法、堆优化 Dijkstra 算法、深度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0743.Network%20Delay%20Time/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/network-delay-time.md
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

# 解法 1 · 朴素 Dijkstra 算法
# 有向带权图上从 $k$ 出发，使所有节点都收到信号的最短时间，即最长那条最短路。 $n≤ 100$，朴素 Dijkstra 的 $O(n^2)$ 可以通过。 每次在未访问点中取当前距离最小者并松弛其出边，与非负边权的最短路标准过程一致。用邻接矩阵存边，无边为 $+\infty$。 全部松弛后取 $dist$ 的最大值；若仍为无穷则有点不可达，返回 $-1$。 我们定义 $g[u][v]$ 表示节点 $u$ 到节点 $v$ 的边权，如果节点 $u$ 到节点 $v$ 之间没有边，则 $g[u][v] = +\infty$。 我们维护一个数组 $dist$，其中 $dist[i]$ 表示节点 $k$ 到节点 $i$ 的最短路径长度。初始时，我们将 $dist[i]$ 全部初始化为 $+\infty$，但 $dist[k - 1] = 0$。
# 时间复杂度 O(n^2 + m)，空间复杂度 O(n^2)。其中 n 和 m 分别为节点数和边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0743.Network%20Delay%20Time/README.md
class SolutionV1:
    def networkDelayTime(self, times: list[list[int]], n: int, k: int) -> int:
        g = [[inf] * n for _ in range(n)]
        for u, v, w in times:
            # 1. 样例 1 中的一步  v=1, w=1 → g[1][0]=1。
            g[u - 1][v - 1] = w
        dist = [inf] * n
        dist[k - 1] = 0
        vis = [False] * n
        for _ in range(n):
            t = -1
            for j in range(n):
                if not vis[j] and (t == -1 or dist[t] > dist[j]):
                    t = j
            # 2. 记录已访问的位置 t。若其他路径也能到达这里，需要判断标记的有效期。
            vis[t] = True
            for j in range(n):
                dist[j] = min(dist[j], dist[t] + g[t][j])
        ans = max(dist)
        return -1 if ans == inf else ans

# 解法 2 · 堆优化 Dijkstra 算法
# 方法一每次线性扫点找最小距离，边稀疏时浪费。 $m$ 最多 $6000$，用堆按距离弹出可以降到 $O(m log m)$。 邻接表存边，优先队列弹出 $(d,u)$，若 $d$ 已不是当前最优则跳过，否则松弛邻居并入堆。答案同样取距离最大值。 我们可以使用优先队列（堆）来优化朴素 Dijkstra 算法。 我们定义 $g[u]$ 表示节点 $u$ 的所有邻接边，而 $dist[u]$ 表示节点 $k$ 到节点 $u$ 的最短路径长度。初始时，我们将 $dist[u]$ 全部初始化为 $+\infty$，但 $dist[k - 1] = 0$。 定义一个优先队列 $pq$，其中每个元素为 $(d, u)$，表示节点 $u$ 到节点 $k$ 的距离为 $d$。我们每次从 $pq$ 中取出距离最小的节点 $(d, u)$。如果 $d > dist[u]$，则跳过该节点。
# 时间复杂度 O(m log m + n)，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0743.Network%20Delay%20Time/README.md
class SolutionV2:
    def networkDelayTime(self, times: list[list[int]], n: int, k: int) -> int:
        g = [[] for _ in range(n)]
        for u, v, w in times:
            g[u - 1].append((v - 1, w))
        dist = [inf] * n
        dist[k - 1] = 0
        pq = [(0, k - 1)]
        while pq:
            d, u = heappop(pq)
            # 边界自测  令 d 恰好等于 dist[u]，不会进入这一分支。若改变比较符号，最小反例是什么？
            if d > dist[u]:
                continue
            for v, w in g[u]:
                if (nd := d + w) < dist[v]:
                    dist[v] = nd
                    heappush(pq, (nd, v))
        ans = max(dist)
        return -1 if ans == inf else ans

# 解法 3 · 深度优先搜索
# 以 dfs(node, time) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# We want to know how long it takes for a signal to reach all nodes starting from node `k`. Using DFS, we try all possible paths from `k` and keep track of the minimum time needed to reach each node. - If we reach a node with a better (smaller) time, we update it. - If the current path is already worse than a known path, we stop exploring it (pruning). After exploring all reachable paths: - The answer is the maximum time amon…
# 时间: O(V * E) 空间: O(V + E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/network-delay-time.md
class SolutionV3:
    def networkDelayTime(self, times: List[List[int]], n: int, k: int) -> int:
        adj = defaultdict(list)
        for u, v, w in times:
            adj[u].append((v, w))

        dist = {node: float("inf") for node in range(1, n + 1)}

        def dfs(node, time):
            if time >= dist[node]:
                return

            dist[node] = time
            for nei, w in adj[node]:
                dfs(nei, time + w)

        dfs(k, 0)
        res = max(dist.values())
        return res if res < float('inf') else -1

Solution = SolutionV1
