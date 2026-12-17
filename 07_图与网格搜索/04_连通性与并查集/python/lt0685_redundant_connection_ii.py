# LeetCode 685 · 冗余连接 II / Redundant Connection II · Hard
# 配套笔记  ../LT_0685_图与网格搜索_冗余连接_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[1,3],[2,3]]] → [2,3]
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1884
# https://leetcode.cn/problems/redundant-connection-ii/
# 并查集、并查集（模板做法）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0685.Redundant%20Connection%20II/README.md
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
# 有向树多一条边后，可能出现入度为 $2$ 的点，或指向根形成环，或二者兼有。无向并查集不能直接处理双入边。 先找入度为 $2$ 的两条边。若存在，尝试丢掉较后的那条再并查：仍成环则应删较早的。若没有双入边，则按无向情形删掉成环的那条。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为边的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0685.Redundant%20Connection%20II/README.md
class SolutionV1:
    def findRedundantDirectedConnection(self, edges: list[list[int]]) -> list[int]:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        n = len(edges)
        # 2. 样例 1 中的一步  n=3 → ind=[0,0,0]。
        ind = [0] * n
        for _, v in edges:
            ind[v - 1] += 1
        dup = [i for i, (_, v) in enumerate(edges) if ind[v - 1] == 2]
        p = list(range(n))
        if dup:
            for i, (u, v) in enumerate(edges):
                if i == dup[1]:
                    continue
                pu, pv = find(u - 1), find(v - 1)
                if pu == pv:
                    return edges[dup[0]]
                p[pu] = pv
            return edges[dup[1]]
        for i, (u, v) in enumerate(edges):
            pu, pv = find(u - 1), find(v - 1)
            if pu == pv:
                return edges[i]
            p[pu] = pv

# 解法 2 · 并查集（模板做法）
# 判定逻辑与方法一相同，只是把路径压缩与按秩合并收进模板类，主函数只处理 `dup` 与 `union` 失败。
# 时间复杂度 O(n α(n))，空间复杂度 O(n)。其中 n 为边的数量，而 α(n) 是阿克曼函数的反函数，可以认为是一个很小的常数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0685.Redundant%20Connection%20II/README.md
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
    def findRedundantDirectedConnection(self, edges: list[list[int]]) -> list[int]:
        n = len(edges)
        ind = [0] * n
        for _, v in edges:
            ind[v - 1] += 1
        dup = [i for i, (_, v) in enumerate(edges) if ind[v - 1] == 2]
        uf = UnionFindV2(n)
        if dup:
            for i, (u, v) in enumerate(edges):
                if i == dup[1]:
                    continue
                if not uf.union(u - 1, v - 1):
                    return edges[dup[0]]
            return edges[dup[1]]
        for i, (u, v) in enumerate(edges):
            if not uf.union(u - 1, v - 1):
                return edges[i]

Solution = SolutionV1
