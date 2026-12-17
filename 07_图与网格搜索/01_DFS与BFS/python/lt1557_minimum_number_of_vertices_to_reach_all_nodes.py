# LeetCode 1557 · 可以到达所有点的最少点数目 / Minimum Number of Vertices to Reach All Nodes · Medium
# 配套笔记  ../LT_1557_图与网格搜索_可以到达所有点的最少点数目.md
# 手算样例 1（参数列表 → 参考结果）  [6,[[0,1],[0,2],[2,5],[3,4],[4,2]]] → [0,3]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1279
# https://leetcode.cn/problems/minimum-number-of-vertices-to-reach-all-nodes/
# 统计入度为 0 的点、深度优先搜索、迭代 DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1557.Minimum%20Number%20of%20Vertices%20to%20Reach%20All%20Nodes/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-vertices-to-reach-all-nodes.md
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

# 解法 1 · 统计入度为 0 的点
# 在有向无环图中选尽量少的点，使从它们出发能到达全部节点。 $n$ 与边数达 $10^5$，不能枚举点集。 入度为 $0$ 的点无法被其他点到达，必须选入。其余点都有入边，沿 DAG 一定能从某个零入度点走到。因此答案恰好是全部入度为 $0$ 的顶点。
# 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别是节点数和边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1557.Minimum%20Number%20of%20Vertices%20to%20Reach%20All%20Nodes/README.md
class SolutionV1:
    def findSmallestSetOfVertices(self, n: int, edges: list[list[int]]) -> list[int]:
        cnt = Counter(t for _, t in edges)
        return [i for i in range(n) if cnt[i] == 0]

# 解法 2 · 深度优先搜索
# 以 dfs(node) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# We want to find the smallest set of vertices from which all other vertices are reachable. A vertex must be in this set if no other vertex can reach it, meaning it has no incoming edges. Using `dfs`, we traverse from each unvisited `node` and mark all reachable nodes. Any `node` that gets reached from another `node` can be removed from our candidate set. The nodes that remain are those with no incoming edges.
# 时间: O(V + E) 空间: O(V + E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-vertices-to-reach-all-nodes.md
class SolutionV2:
    def findSmallestSetOfVertices(self, n: int, edges: List[List[int]]) -> List[int]:
        adj = [[] for _ in range(n)]
        for u, v in edges:
            adj[u].append(v)

        res = set(range(n))
        visited = [False] * n

        def dfs(node):
            # 记录已访问的位置 node。若其他路径也能到达这里，需要判断标记的有效期。
            visited[node] = True
            for nei in adj[node]:
                if not visited[nei]:
                    dfs(nei)
                res.discard(nei)

        for i in range(n):
            if not visited[i]:
                dfs(i)
        return list(res)

# 解法 3 · 迭代 DFS
# This is the same approach as recursive `dfs` but uses an explicit `stack` to avoid recursion. We process nodes iteratively, marking each visited `node` and removing any `node` that has an incoming edge from our candidate set.
# 时间: O(V + E) 空间: O(V + E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-vertices-to-reach-all-nodes.md
class SolutionV3:
    def findSmallestSetOfVertices(self, n: int, edges: List[List[int]]) -> List[int]:
        adj = [[] for _ in range(n)]
        for u, v in edges:
            adj[u].append(v)

        res = [True] * n
        visited = [False] * n
        stack = []

        for i in range(n):
            if not visited[i]:
                stack.append(i)
                while stack:
                    node = stack.pop()
                    if visited[node]:
                        continue
                    # 记录已访问的位置 node。若其他路径也能到达这里，需要判断标记的有效期。
                    visited[node] = True
                    for nei in adj[node]:
                        if not visited[nei]:
                            stack.append(nei)
                        res[nei] = False

        return [i for i in range(n) if res[i]]

Solution = SolutionV1
