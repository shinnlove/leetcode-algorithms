# LeetCode 1319 · 连通网络的操作次数 / Number of Operations to Make Network Connected · Medium
# 配套笔记  ../LT_1319_图与网格搜索_连通网络的操作次数.md
# 手算样例 1（参数列表 → 参考结果）  [4,[[0,1],[0,2],[1,2]]] → 1
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #547
# https://leetcode.cn/problems/number-of-operations-to-make-network-connected/
# 并查集
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1319.Number%20of%20Operations%20to%20Make%20Network%20Connected/README.md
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
# 用已有线缆把 $n$ 台机器连成一个网络，每次操作搬动一条线。 $n$、 $m$ 可达 $10^5$，不宜反复建图试连。连通分量数为 $k$ 时，至少需要 $k-1$ 条多余边才能拼成一棵生成树。 并查集扫描边：两端已在同一集合则记为冗余，否则合并并减少分量。若冗余边少于 $k-1$，无法连通，返回 $-1$；否则答案为 $k-1$。 我们可以用并查集维护计算机之间的联通关系。遍历所有的连接，对于每个连接 $(a, b)$，如果 $a$ 和 $b$ 已经联通，那么这个连接是多余的，我们将多余的连接数加一；否则，我们将 $a$ 和 $b$ 连通，然后将联通分量数减一。 最后，如果联通分量数减一大于多余的连接数，说明我们无法使所有计算机联通，返回 -1；否则，返回联通分量数减一。
# 时间复杂度 O(m log n)，空间复杂度 O(n)。其中 n 和 m 分别是计算机的数量和连接的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1319.Number%20of%20Operations%20to%20Make%20Network%20Connected/README.md
class SolutionV1:
    def makeConnected(self, n: int, connections: list[list[int]]) -> int:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        cnt = 0
        # 2. 样例 1 中的一步  n=4 → p=[0,1,2,3]。
        p = list(range(n))
        for a, b in connections:
            pa, pb = find(a), find(b)
            if pa == pb:
                # 3. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
            else:
                p[pa] = pb
                n -= 1
        return -1 if n - 1 > cnt else n - 1

Solution = SolutionV1



# 解法 2 · 深度优先搜索、哈希计数、哈希集合
# 以 dfs(i, lookup) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(／E／ + ／V／)，空间 O(／V／)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-operations-to-make-network-connected.cpp

class SolutionV2(object):
    def makeConnected(self, n, connections):
        """
        :type n: int
        :type connections: List[List[int]]
        :rtype: int
        """
        def dfs(i, lookup):
            if i in lookup:
                return 0
            lookup.add(i)
            if i in G:
                for j in G[i]:
                    dfs(j, lookup)
            return 1

        if len(connections) < n-1:
            return -1
        G = collections.defaultdict(list)
        for i, j in connections:
            G[i].append(j)
            G[j].append(i)
        lookup = set()
        return sum(dfs(i, lookup) for i in range(n)) - 1
