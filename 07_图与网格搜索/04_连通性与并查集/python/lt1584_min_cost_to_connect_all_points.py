# LeetCode 1584 · 连接所有点的最小费用 / Min Cost to Connect All Points · Medium
# 配套笔记  ../LT_1584_图与网格搜索_连接所有点的最小费用.md
# 求所有点连通的最小总边权，是 MST 而非单源最短路。
# 手算样例 1（参数列表 → 参考结果）  [[[0,0],[2,2],[3,10],[5,2],[7,0]]] → 20
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #365
# https://leetcode.cn/problems/min-cost-to-connect-all-points/
# 朴素 Prim 算法、Kruskal 算法
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1584.Min%20Cost%20to%20Connect%20All%20Points/README.md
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

# 解法 1 · 朴素 Prim 算法
# 用曼哈顿距离连接全部点，求最小生成树。点数 $n≤ 1000$，完全图有 $O(n^2)$ 条边，适合稠密图算法。 朴素 Prim：维护每个点到当前树的距离，每次选未访问的最近顶点加入，并用它更新其余点。 $n$ 轮、每轮扫 $n$ 个点，时间为 $O(n^2)$。 我们定义一个数组 $dist$，其中 $dist[i]$ 表示点 $i$ 到当前生成树的距离，初始时 $dist[0] = 0$，其余均为 $+\infty$，定义一个数组 $vis$，其中 $vis[i]$ 表示点 $i$ 是否在生成树中，初始时所有点均不在生成树中，定义一个二维数组 $g$，其中 $g[i][j]$ 表示点 $i$ 到点 $j$ 的距离，那么我们的目标是将所有点都加入到生成树中，且总费用最小。 我们每次从不在生成树中的点中选取一个距离最小的点 $i$，将点 $i$ 加入到生成树中，并将 $i$ 到其它点的距离更新到 $dist$ 数组中，直到所有点都在生成树中为止。
# 该算法适用于稠密图，时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1584.Min%20Cost%20to%20Connect%20All%20Points/README.md
class SolutionV1:
    def minCostConnectPoints(self, points: list[list[int]]) -> int:
        n = len(points)
        g = [[0] * n for _ in range(n)]
        dist = [inf] * n
        vis = [False] * n
        for i, (x1, y1) in enumerate(points):
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                x2, y2 = points[j]
                t = abs(x1 - x2) + abs(y1 - y2)
                # 2. 样例 1 中的一步  j=4, i=1, t=7 → g[1][4]=7, g[4][1]=7。
                g[i][j] = g[j][i] = t
        dist[0] = 0
        ans = 0
        for _ in range(n):
            i = -1
            for j in range(n):
                if not vis[j] and (i == -1 or dist[j] < dist[i]):
                    i = j
            # 3. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = True
            ans += dist[i]
            for j in range(n):
                if not vis[j]:
                    dist[j] = min(dist[j], g[i][j])
        return ans

# 解法 2 · Kruskal 算法
# Prim 始终维护切边，实现依赖邻接矩阵。Kruskal 则把全部边按权排序，用并查集按序加边，连通时即停。边数为 $O(n^2)$，排序占主导，适合希望按边处理的写法。 我们先将所有边按照长度由小到大进行排序，循环遍历每条边，逐个加入到图中，当所有点达到一个连通状态时，退出循环，返回此时的总费用即可。
# 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为边的数量，本题中 m = n^2。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1584.Min%20Cost%20to%20Connect%20All%20Points/README.md
class SolutionV2:
    def minCostConnectPoints(self, points: list[list[int]]) -> int:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        n = len(points)
        g = []
        for i, (x1, y1) in enumerate(points):
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                x2, y2 = points[j]
                t = abs(x1 - x2) + abs(y1 - y2)
                g.append((t, i, j))
        p = list(range(n))
        ans = 0
        for cost, i, j in sorted(g):
            pa, pb = find(i), find(j)
            if pa == pb:
                continue
            p[pa] = pb
            # 3. 本轮对 ans 的贡献是 cost。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cost
            n -= 1
            if n == 1:
                break
        return ans

Solution = SolutionV1



# 解法 3 · 并查集、哈希集合、栈
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/min-cost-to-connect-all-points.cpp
# Time:  O(n^2)
# Space: O(n)

class SolutionV3(object):
    def minCostConnectPoints(self, points):
        """
        :type points: List[List[int]]
        :rtype: int
        """
        result, u = 0, 0  # we can start from any node as u
        dist = [float("inf")]*len(points)
        lookup = set()
        for _ in range(len(points)-1):
            x0, y0 = points[u]
            lookup.add(u)
            for v, (x, y) in enumerate(points):
                if v in lookup:
                    continue
                dist[v] = min(dist[v], abs(x-x0) + abs(y-y0))
            val, u = min((val, v) for v, val in enumerate(dist)) 
            dist[u] = float("inf")  # used
            result += val
        return result



# Time:  O(eloge) = O(n^2 * logn)
# Space: O(e) = O(n^2)
# kruskal's algorithm
class UnionFindV3(object):  # Time: O(n * α(n)), Space: O(n)
    def __init__(self, n):
        self.set = range(n)
        self.rank = [0]*n

    def find_set(self, x):
        stk = []
        while self.set[x] != x:  # path compression
            stk.append(x)
            x = self.set[x]
        while stk:
            self.set[stk.pop()] = x
        return x

    def union_set(self, x, y):
        x_root, y_root = map(self.find_set, (x, y))
        if x_root == y_root:
            return False
        if self.rank[x_root] < self.rank[y_root]:  # union by rank
            self.set[x_root] = y_root
        elif self.rank[x_root] > self.rank[y_root]:
            self.set[y_root] = x_root
        else:
            self.set[y_root] = x_root
            self.rank[x_root] += 1
        return True


