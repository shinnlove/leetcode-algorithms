# LeetCode 305 · 岛屿数量 II / Number of Islands II · Hard
# 配套笔记  ../LT_0305_图与网格搜索_岛屿数量_II.md
# 手算样例 1（参数列表 → 参考结果）  [3,3,[[0,0],[0,1],[1,2],[2,1]]] → [1,1,2,3]
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #730
# https://leetcode.cn/problems/number-of-islands-ii/
# 并查集
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0305.Number%20of%20Islands%20II/README.md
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
# 陆地按时间逐格加入，每次需报告当前岛屿数。若每步对整图重新 DFS/BFS，总代价与操作次数、网格规模的乘积成正比。 新陆地先自成一岛，再与四邻已有陆地合并。并查集维护连通分量：仅当邻格已是陆地且分属不同集合时合并，同时将计数减一。重复加入同一格不改变图。因此每次操作近似常数，整体随 $k$ 线性增长。 我们用一个二维数组 $grid$ 来表示一个地图，其中 $0$ 和 $1$ 分别表示水和陆地。初始时 $grid$ 中的所有单元格都是水单元格（即所有单元格都是 $0$），用一个变量 $cnt$ 来记录岛屿的数量。而岛屿之间的连通关系可以用一个并查集 $uf$ 来维护。 接下来，我们遍历数组 $positions$ 中的每个位置 $(i, j)$，如果 $grid[i][j]$ 为 $1$，说明该位置已经是陆地，我们直接将 $cnt$ 添加到答案中；否则，我们将 $grid[i][j]$ 的值改为 $1$，并且将 $cnt$ 的值增加 $1$。
# 时间复杂度 O(k α(mn)) 或 O(k log(mn))。其中 k 是 positions 的长度，而 α 是阿克曼函数的反函数，本题中 α(m × n) 可以认为是一个很小的常数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0305.Number%20of%20Islands%20II/README.md
class UnionFindV1:
    def __init__(self, n: int):
        self.p = list(range(n))
        # 1. 样例 1 中的一步  n=9 → self.size=[1,1,1,1,1,1,1,1,1]。
        self.size = [1] * n

    def find(self, x: int):
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a: int, b: int) -> bool:
        pa, pb = self.find(a - 1), self.find(b - 1)
        if pa == pb:
            return False
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class SolutionV1:
    def numIslands2(self, m: int, n: int, positions: list[list[int]]) -> list[int]:
        uf = UnionFindV1(m * n)
        grid = [[0] * n for _ in range(m)]
        ans = []
        # 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        cnt = 0
        for i, j in positions:
            if grid[i][j]:
                ans.append(cnt)
                continue
            grid[i][j] = 1
            # 3. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            cnt += 1
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if (
                    0 <= x < m
                    and 0 <= y < n
                    and grid[x][y]
                    and uf.union(i * n + j, x * n + y)
                ):
                    cnt -= 1
            ans.append(cnt)
        return ans

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 时间 O(klog*k) ~= O(k), k is the length of the positions，空间 O(k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-islands-ii.cpp
# Time:  O(klog*k) ~= O(k), k is the length of the positions
# Space: O(k)

class SolutionV2(object):
    def numIslands2(self, m, n, positions):
        """
        :type m: int
        :type n: int
        :type positions: List[List[int]]
        :rtype: List[int]
        """
        def node_id(node, n):
            return node[0] * n + node[1]

        def find_set(x):
           if set[x] != x:
               set[x] = find_set(set[x])  # path compression.
           return set[x]

        def union_set(x, y):
            x_root, y_root = find_set(x), find_set(y)
            set[min(x_root, y_root)] = max(x_root, y_root)

        numbers = []
        number = 0
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [(0, -1), (0, 1), (-1, 0), (1, 0)]
        set = {}
        for position in positions:
            node = (position[0], position[1])
            set[node_id(node, n)] = node_id(node, n)
            number += 1

            for d in directions:
                neighbor = (position[0] + d[0], position[1] + d[1])
                if 0 <= neighbor[0] < m and 0 <= neighbor[1] < n and \
                   node_id(neighbor, n) in set:
                   if find_set(node_id(node, n)) != find_set(node_id(neighbor, n)):
                       # Merge different islands, amortised time: O(log*k) ~= O(1)
                       union_set(node_id(node, n), node_id(neighbor, n))
                       number -= 1
            numbers.append(number)

        return numbers




# 解法 3 · 动态规划、并查集
# 设 V 个节点、E 条关系。建索引并并查集合并，无秩信息时用 O((V+E)log(V+1)) 的保守摊还界，空间 O(V+E)。
# 参考 https://github.com/qiyuangong/leetcode/blob/a6f3b711afecd57ba6fdced8554af3f9f87cbaac/python/305_Number_of_Islands_II.py
class SolutionV3(object):
    def numIslands2(self, m, n, positions):
        """
        :type m: int
        :type n: int
        :type positions: List[List[int]]
        :rtype: List[int]
        """
        # quick union find with weights
        ans = []
        islands = UnionV3()
        for p in map(tuple, positions):
            islands.add(p)
            for dp in (0, 1), (0, -1), (1, 0), (-1, 0):
                q = (p[0] + dp[0], p[1] + dp[1])
                if q in islands.id:
                    islands.unite(p, q)
            # 本轮对 ans 的贡献是 [islands.count]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += [islands.count]
        return ans

class UnionV3(object):
    """
    quick union find with weights
    """
    def __init__(self):
        # use dic to reduce index operations
        self.id = {}
        self.sz = {}
        self.count = 0

    def add(self, p):
        self.id[p] = p
        self.sz[p] = 1
        self.count += 1

    def root(self, i):
        while i != self.id[i]:
            self.id[i] = self.id[self.id[i]]
            i = self.id[i]
        return i

    def unite(self, p, q):
        i, j = self.root(p), self.root(q)
        if i == j:
            return
        if self.sz[i] > self.sz[j]:
            i, j = j, i
        self.id[i] = j
        self.sz[j] += self.sz[i]
        self.count -= 1
