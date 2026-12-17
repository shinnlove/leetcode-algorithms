# LeetCode 1514 · 概率最大的路径 / Path with Maximum Probability · Medium
# 配套笔记  ../LT_1514_图与网格搜索_概率最大的路径.md
# 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[1,2],[0,2]],[0.5,0.5,0.2],0,2] → 0.25
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #1009
# https://leetcode.cn/problems/path-with-maximum-probability/
# 堆优化 Dijkstra 算法、Dijkstra's Algorithm - I、Bellman Ford Algorithm
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1514.Path%20with%20Maximum%20Probability/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-with-maximum-probability.md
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

# 解法 1 · 堆优化 Dijkstra 算法
# 在无向带权图上求从起点到终点的最大成功概率，边权为乘法意义下的成功率。 $n≤ 10^4$、 $m≤ 2× 10^4$，枚举全部简单路径不可行。 若把边权看成代价的相反数，问题与最短路同构：概率沿路径相乘，且均在 $(0,1]$ 内，越长通常越小，满足最优子结构。用最大堆按当前概率松弛邻接边，即 Dijkstra 的最大化版本；堆中以相反数模拟大根堆，首次确定终点时即为答案。 我们可以使用 Dijkstra 算法求解最短路径，这里我们稍微修改一下，求解最大概率路径。 我们可以使用一个优先队列（大根堆） $pq$ 来存储从起点到各个节点的概率以及节点编号。初始时我们将起点的概率设为 $1$，其余节点的概率设为 $0$，然后将起点加入到 $pq$ 中。 在每一次的迭代中，我们取出 $pq$ 中概率最大的节点 $a$，以及 $a$ 的概率 $w$。如果节点 $a$ 的概率已经大于 $w$，那么我们就可以跳过这个节点。
# 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为边的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1514.Path%20with%20Maximum%20Probability/README.md
class SolutionV1:
    def maxProbability(
        self,
        n: int,
        edges: list[list[int]],
        succProb: list[float],
        start_node: int,
        end_node: int,
    ) -> float:
        g: list[list[Tuple[int, float]]] = [[] for _ in range(n)]
        for (a, b), p in zip(edges, succProb):
            # 1. 样例 1 中的一步  b=1, p=0.5, g[0]=[] → g[0]=[(1,0.5)]。
            g[a].append((b, p))
            g[b].append((a, p))
        pq = [(-1, start_node)]
        dist = [0] * n
        dist[start_node] = 1
        while pq:
            w, a = heappop(pq)
            w = -w
            # 2. 边界自测  令 dist[a] 恰好等于 w，不会进入这一分支。若改变比较符号，最小反例是什么？
            if dist[a] > w:
                continue
            for b, p in g[a]:
                if (t := w * p) > dist[b]:
                    dist[b] = t
                    heappush(pq, (-t, b))
        return dist[end_node]

# 解法 2 · Dijkstra's Algorithm - I
# This problem asks for the path with maximum probability, which is similar to finding the shortest path but with multiplication instead of addition. Since probabilities are between 0 and 1, multiplying them gives smaller values, so we want to maximize the product. Dijkstra's algorithm works here because we can negate probabilities (or use a max-heap) to always process the most promising path first. Once we reach the destinat…
# 时间: O((V + E) log V) 空间: O(V + E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-with-maximum-probability.md
class SolutionV2:
    def maxProbability(self, n: int, edges: List[List[int]], succProb: List[float], start_node: int, end_node: int) -> float:
        adj = collections.defaultdict(list)
        for i in range(len(edges)):
            src, dst = edges[i]
            adj[src].append((dst, succProb[i]))
            adj[dst].append((src, succProb[i]))

        pq = [(-1, start_node)]
        visit = set()

        while pq:
            prob, cur = heapq.heappop(pq)
            visit.add(cur)

            if cur == end_node:
                return -prob

            for nei, edgeProb in adj[cur]:
                if nei not in visit:
                    heapq.heappush(pq, (prob * edgeProb, nei))

        return 0.0

# 解法 3 · Bellman Ford Algorithm
# The Bellman-Ford algorithm can find the best path by relaxing all edges repeatedly. For this problem, we relax edges to maximize probability instead of minimizing distance. Since the graph is undirected, we check both directions for each edge. The algorithm runs for at most `n` iterations, but we can stop early if no updates occur in a round, meaning we have found the optimal solution.
# 时间: O(V * E) 空间: O(V)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/path-with-maximum-probability.md
class SolutionV3:
    def maxProbability(self, n: int, edges: List[List[int]], succProb: List[float], start_node: int, end_node: int) -> float:
        maxProb = [0.0] * n
        maxProb[start_node] = 1.0

        for i in range(n):
            updated = False
            for j in range(len(edges)):
                src, dst = edges[j]
                if maxProb[src] * succProb[j] > maxProb[dst]:
                    maxProb[dst] = maxProb[src] * succProb[j]
                    updated = True

                if maxProb[dst] * succProb[j] > maxProb[src]:
                    maxProb[src] = maxProb[dst] * succProb[j]
                    updated = True

            if not updated:
                break

        return maxProb[end_node]

Solution = SolutionV1
