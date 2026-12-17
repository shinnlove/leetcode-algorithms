# LeetCode 1971 · 寻找图中是否存在路径 / Find if Path Exists in Graph · Easy
# 配套笔记  ../LT_1971_图与网格搜索_寻找图中是否存在路径.md
# 无向图连通性，可 DFS/BFS 或并查集。
# 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[1,2],[2,0]],0,2] → true
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #421
# https://leetcode.cn/problems/find-if-path-exists-in-graph/
# DFS、BFS、并查集
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1971.Find%20if%20Path%20Exists%20in%20Graph/README.md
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

# 解法 1 · DFS
# 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 无向图上判断两点是否连通。建邻接表后 DFS，用访问集合避免环路，到达终点即成功。时间与点数边数线性。 我们首先将 $edges$ 转换成邻接表 $g$，然后使用 DFS，判断是否存在从 $source$ 到 $destination$ 的路径。 过程中，我们用数组 $vis$ 记录已经访问过的顶点，避免重复访问。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1971.Find%20if%20Path%20Exists%20in%20Graph/README.md
class SolutionV1:
    def validPath(
        self, n: int, edges: list[list[int]], source: int, destination: int
    ) -> bool:
        def dfs(i: int) -> bool:
            if i == destination:
                return True
            vis.add(i)
            for j in g[i]:
                if j not in vis and dfs(j):
                    return True
            return False

        # 样例 1 中的一步  n=3 → g=[[],[],[]]。
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        vis = set()
        return dfs(source)

# 解法 2 · BFS
# 方法一用递归按深度优先扩展。队列按层扩展同样能判断连通：起点入队并标记，取出的点若是终点即成功，否则把未访问邻居入队。队列空则不可达。 我们也可以使用 BFS，判断是否存在从 $source$ 到 $destination$ 的路径。 具体地，我们定义一个队列 $q$，初始时将 $source$ 加入队列。另外，我们用一个集合 $vis$ 记录已经访问过的顶点，避免重复访问。 接下来，我们不断从队列中取出顶点 $i$，如果 $i = destination$，则说明存在从 $source$ 到 $destination$ 的路径，返回 $true$。否则，我们遍历 $i$ 的所有邻接顶点 $j$，如果 $j$ 没有被访问过，我们将 $j$ 加入队列 $q$，并且标记 $j$ 为已访问。 最后，如果队列为空，说明不存在从 $source$ 到 $destination$ 的路径，返回 $false$。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1971.Find%20if%20Path%20Exists%20in%20Graph/README.md
class SolutionV2:
    def validPath(
        self, n: int, edges: list[list[int]], source: int, destination: int
    ) -> bool:
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        q = deque([source])
        vis = {source}
        while q:
            i = q.popleft()
            if i == destination:
                return True
            for j in g[i]:
                if j not in vis:
                    vis.add(j)
                    q.append(j)
        return False

# 解法 3 · 并查集
# 只需连通性、不要路径本身时，并查集把每条边两端合并，最后比较两点根是否相同。不必再在图上行走。 并查集是一种树形的数据结构，顾名思义，它用于处理一些不交集的合并及查询问题。 它支持两种操作： 对于本题，我们可以利用并查集，将 `edges` 中的边进行合并，然后判断 `source` 和 `destination` 是否在同一个集合中。
# 1. 查找（Find）：确定某个元素处于哪个子集，单次操作时间复杂度 O(α(n)) 1. 合并（Union）：将两个子集合并成一个集合，单次操作时间复杂度 O(α(n)) 时间复杂度 O(n log n + m) 或 O(n α(n) + m)，空间复杂度 O(n)。其中 n 和 m 分别是节点数和边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1971.Find%20if%20Path%20Exists%20in%20Graph/README.md
class UnionFindV3:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a, b):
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


class SolutionV3:
    def validPath(
        self, n: int, edges: list[list[int]], source: int, destination: int
    ) -> bool:
        uf = UnionFindV3(n)
        for u, v in edges:
            uf.union(u, v)
        return uf.find(source) == uf.find(destination)

Solution = SolutionV1
