# LeetCode 1631 · 最小体力消耗路径 / Path With Minimum Effort · Medium
# 配套笔记  ../LT_1631_图与网格搜索_最小体力消耗路径.md
# 给定体力阈值后判断可达。
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,2],[3,8,2],[5,3,5]]] → 2
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #418
# https://leetcode.cn/problems/path-with-minimum-effort/
# 并查集、二分查找 + BFS、堆优化的 Dijkstra 算法
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1631.Path%20With%20Minimum%20Effort/README.md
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
# 路径代价是相邻高度差的最大值，求左上到右下的最小可能代价。若二分答案，每次还要搜连通性；也可以把格子当点、高度差当边权，按权从小到大连边。 并查集按边权升序合并，一旦起点与终点连通，当前边权即为最小瓶颈。 先收集四连通边并排序，再依次 $union$，用 $connected(0,mn-1)$ 作为停止条件。 对于本题，我们可以把每个格子当做图的一个节点，把相邻两个格子的高度差绝对值当做边的权重，因此本题是求解从最左上角的节点到最右下角的节点的连通性问题。 我们先构建一个边集，然后按照边的权重从小到大进行排序，逐个添加边，直到最左上角的节点和最右下角的节点连通为止，此时的边的权重就是题目的最小体力消耗值。
# 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1631.Path%20With%20Minimum%20Effort/README.md
class UnionFindV1:
    def __init__(self, n):
        self.p = list(range(n))
        # 1. 样例 1 中的一步  n=9 → self.size=[1,1,1,1,1,1,1,1,1]。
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

    def connected(self, a, b):
        return self.find(a) == self.find(b)


class SolutionV1:
    def minimumEffortPath(self, heights: list[list[int]]) -> int:
        m, n = len(heights), len(heights[0])
        uf = UnionFindV1(m * n)
        e = []
        dirs = (0, 1, 0)
        for i in range(m):
            for j in range(n):
                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n:
                        e.append(
                            (abs(heights[i][j] - heights[x][y]), i * n + j, x * n + y)
                        )
        # 2. 直接重排 e 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        e.sort()
        for h, a, b in e:
            uf.union(a, b)
            if uf.connected(0, m * n - 1):
                return h
        return 0

# 解法 2 · 二分查找 + BFS
# 方法一需要排序全部边。代价 $h$ 可行当且仅当只走差值 $≤ h$ 的边能从起点到达终点，该判定关于 $h$ 单调。 在 $[0,10^6]$ 上二分 $h$，每次 BFS 检验，从而不必维护并查集。 我们注意到，如果一个路径的最大体力消耗值为 $x$，那么对于任意 $y > x$，该路径也是满足条件的，这存在着单调性，因此我们可以使用二分查找的方法，找到最小的满足条件的体力消耗值。 我们定义二分查找的左边界 $l=0$，右边界 $r=10^6$，每次取 $mid=(l+r)/2$，然后使用 BFS 判断是否存在一条从左上角到右下角的路径，使得路径上相邻节点的高度差绝对值都不大于 $mid$，如果存在，那么说明 $mid$ 还有可能是最小的满足条件的体力消耗值，因此令 $r=mid$，否则令 $l=mid+1$。
# 时间复杂度 O(mn log M)，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组的行数和列数，而 M 是二维数组中的最大值，本题中 M=10^6。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1631.Path%20With%20Minimum%20Effort/README.md
class SolutionV2:
    def minimumEffortPath(self, heights: list[list[int]]) -> int:
        def check(h: int) -> bool:
            q = deque([(0, 0)])
            vis = {(0, 0)}
            # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            dirs = (-1, 0, 1, 0, -1)
            while q:
                # 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                for _ in range(len(q)):
                    i, j = q.popleft()
                    if i == m - 1 and j == n - 1:
                        return True
                    for a, b in pairwise(dirs):
                        x, y = i + a, j + b
                        if (
                            0 <= x < m
                            and 0 <= y < n
                            and (x, y) not in vis
                            and abs(heights[i][j] - heights[x][y]) <= h
                        ):
                            q.append((x, y))
                            vis.add((x, y))
            return False

        m, n = len(heights), len(heights[0])
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(10**6), True, key=check)

# 解法 3 · 堆优化的 Dijkstra 算法
# 前两法分别依赖全局排序或反复搜图。把边权看成「走到邻格后的新瓶颈」，则是最短路，只是松弛用 $max$ 而非加法。 堆优化 Dijkstra 维护到各格的最小瓶颈 $dist$，弹出时向四邻松弛 $max(t,\lvert h_i-h_j \rvert)$，终点即为答案。 我们可以把每个格子当做图的一个节点，把相邻两个格子的高度差绝对值当做边的权重，因此本题是求解从最左上角的节点到最右下角的节点的最短路径问题。 我们用优先队列（堆）来存储节点，每次从优先队列（堆）中取出权重最小的节点，然后更新其相邻节点的权重，如果相邻节点的权重发生了改变，那么就把该节点加入优先队列（堆）中。当优先队列（堆）为空时，说明我们已经找到了最短路径。
# 时间复杂度 O(mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别是二维数组的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1631.Path%20With%20Minimum%20Effort/README.md
class SolutionV3:
    def minimumEffortPath(self, heights: list[list[int]]) -> int:
        m, n = len(heights), len(heights[0])
        dist = [[inf] * n for _ in range(m)]
        dist[0][0] = 0
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        q = [(0, 0, 0)]
        while q:
            t, i, j = heappop(q)
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if (
                    0 <= x < m
                    and 0 <= y < n
                    and (d := max(t, abs(heights[i][j] - heights[x][y]))) < dist[x][y]
                ):
                    dist[x][y] = d
                    heappush(q, (d, x, y))
        return int(dist[-1][-1])

Solution = SolutionV1
