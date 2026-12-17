# LeetCode 684 · 冗余连接 / Redundant Connection · Medium
# 配套笔记  ../LT_0684_图与网格搜索_冗余连接.md
# 并查集合并失败的边构成环。
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[1,3],[2,3]]] → [2,3]
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #415
# https://leetcode.cn/problems/redundant-connection/
# 并查集、并查集（模板做法）、Cycle Detection (DFS)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0684.Redundant%20Connection/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/redundant-connection.md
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

# 解法 1 · 并查集
# 无向图由树加一条边而成，要删掉使图重新成树的那条（输入中最后出现的）。DFS 找环再比边序偏繁。 按输入顺序并查集连边：两端已连通则这条边在环上，即为答案；否则合并。第一次冲突就是最后那条多余边。 根据题意，我们需要找到一条可以删去的边，删除后剩余部分是一个有着 $n$ 个节点的树。我们可以遍历每一条边，判断这条边是否在同一个连通分量中。如果在同一个连通分量中，则说明这条边是多余的，可以删除，直接返回这条边即可。否则，我们将这条边所连接的两个节点合并到同一个连通分量中。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为边的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0684.Redundant%20Connection/README.md
class SolutionV1:
    def findRedundantConnection(self, edges: list[list[int]]) -> list[int]:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        # 2. 样例 1 中的一步  edges=[[1,2],[1,3],[2,3]] → p=[0,1,2]。
        p = list(range(len(edges)))
        for a, b in edges:
            pa, pb = find(a - 1), find(b - 1)
            if pa == pb:
                return [a, b]
            p[pa] = pb

# 解法 2 · 并查集（模板做法）
# 方法一内嵌 `find`。抽出带按秩合并的 `UnionFind`，`union` 返回是否成功，主循环只判断失败即返回，逻辑相同、常数更好。 这里给出一个并查集的模板做法，供大家参考。
# 时间复杂度 O(n α(n))，空间复杂度 O(n)。其中 n 为边的数量，而 α(n) 是阿克曼函数的反函数，可以认为是一个很小的常数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0684.Redundant%20Connection/README.md
class UnionFindV2:
    __slots__ = "p", "size"

    def __init__(self, n: int):
        self.p: list[int] = list(range(n))
        self.size: list[int] = [1] * n

    def find(self, x: int) -> int:
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a: int, b: int) -> bool:
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class SolutionV2:
    def findRedundantConnection(self, edges: list[list[int]]) -> list[int]:
        uf = UnionFindV2(len(edges))
        for a, b in edges:
            if not uf.union(a - 1, b - 1):
                return [a, b]

# 解法 3 · 三色 DFS 判环
# 以 dfs(node, par) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# A tree cannot contain a cycle. While adding edges one by one, the first edge that creates a cycle is the redundant connection. For each new edge `(u, v)`: - Temporarily add it to the graph - Run `dfs` to check if a cycle exists - If `dfs` revisits a node (not coming from its parent), a cycle is formed → that edge is the answer
# 时间: O(E * (V + E)) 空间: O(V + E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/redundant-connection.md
class SolutionV3:
    def findRedundantConnection(self, edges: List[List[int]]) -> List[int]:
        n = len(edges)
        adj = [[] for _ in range(n + 1)]

        def dfs(node, par):
            if visit[node]:
                return True

            visit[node] = True
            for nei in adj[node]:
                if nei == par:
                    continue
                if dfs(nei, node):
                    return True
            return False

        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
            visit = [False] * (n + 1)

            if dfs(u, -1):
                return [u, v]
        return []

Solution = SolutionV1
