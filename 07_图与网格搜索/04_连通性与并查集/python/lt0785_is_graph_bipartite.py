# LeetCode 785 · 判断二分图 / Is Graph Bipartite? · Medium
# 配套笔记  ../LT_0785_图与网格搜索_判断二分图.md
# 相邻节点必须不同色，遍历所有连通分量。
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[0,2],[0,1,3],[0,2]]] → false
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #282
# https://leetcode.cn/problems/is-graph-bipartite/
# 染色法判定二分图、并查集、广度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0785.Is%20Graph%20Bipartite/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-graph-bipartite.md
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

# 解法 1 · 染色法判定二分图
# 以 dfs(b, -c) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 判断无向图是否二分。 $n≤ 100$，从每个未染色点用两种颜色 DFS，邻点必须异色；若已染色且同色则失败。 图可能不连通，要对每个连通块都染一遍。 遍历所有节点进行染色，比如初始为白色，DFS 对节点相邻的点染上另外一种颜色。如果要染色某节点时，要染的目标颜色和该节点的已经染过的颜色不同，则说明不能构成二分图。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0785.Is%20Graph%20Bipartite/README.md
class SolutionV1:
    def isBipartite(self, graph: list[list[int]]) -> bool:
        def dfs(a: int, c: int) -> bool:
            color[a] = c
            for b in graph[a]:
                if color[b] == c or (color[b] == 0 and not dfs(b, -c)):
                    return False
            return True

        n = len(graph)
        # 样例 1 中的一步  n=4 → color=[0,0,0,0]。
        color = [0] * n
        for i in range(n):
            if color[i] == 0 and not dfs(i, 1):
                return False
        return True

# 解法 2 · 并查集
# 染色可用并查集改写：一个点的所有邻居应在同一部，且不与该点同部。 若某点与邻居已在同一集合则不是二分图；否则把该点的邻居互相合并。 对于本题，如果是二分图，那么图中每个顶点的所有邻接点都应该属于同一集合，且不与顶点处于同一集合，因此我们可以使用并查集。遍历图中每个顶点，如果发现存在当前顶点与对应的邻接点处于同一个集合，说明不是二分图。否则将当前节点的邻接点相互进行合并。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0785.Is%20Graph%20Bipartite/README.md
class SolutionV2:
    def isBipartite(self, graph: list[list[int]]) -> bool:
        def find(x: int) -> int:
            if p[x] != x:
                # 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        p = list(range(len(graph)))
        for a, bs in enumerate(graph):
            for b in bs:
                pa, pb = find(a), find(b)
                if pa == pb:
                    return False
                p[pb] = find(bs[0])
        return True

# 解法 3 · 广度优先搜索
# BFS provides another way to check 2-colorability. Starting from an uncolored node, we assign it a color and add it to a queue. For each node we process, we check all neighbors: if a neighbor has the same color, the graph is not bipartite; if uncolored, we assign it the opposite color and enqueue it. BFS naturally explores the graph level by level, alternating colors between levels.
# 时间: O(V + E) 空间: O(V)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-graph-bipartite.md
class SolutionV3:
    def isBipartite(self, graph: List[List[int]]) -> bool:
        color = [0] * len(graph)  # Map node i -> odd=1, even=-1

        def bfs(i):
            if color[i]:
                return True
            q = deque([i])
            color[i] = -1
            while q:
                i = q.popleft()
                for nei in graph[i]:
                    if color[i] == color[nei]:
                        return False
                    elif not color[nei]:
                        q.append(nei)
                        color[nei] = -1 * color[i]
            return True

        for i in range(len(graph)):
            if not bfs(i):
                return False
        return True

Solution = SolutionV1
