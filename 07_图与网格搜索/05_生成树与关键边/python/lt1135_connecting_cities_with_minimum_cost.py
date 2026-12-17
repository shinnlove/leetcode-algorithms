# LeetCode 1135 · 最低成本连通所有城市 / Connecting Cities With Minimum Cost · Medium
# 配套笔记  ../LT_1135_图与网格搜索_最低成本连通所有城市.md
# 手算样例 1（参数列表 → 参考结果）  [3,[[1,2,5],[1,3,6],[2,3,1]]] → 6
# 自测  有多条等权边时，换用其中另一条边后，先检查是否仍然连通，再比较总权重。
# 07_图与网格搜索 / 05_生成树与关键边 · 全局 #1712
# https://leetcode.cn/problems/connecting-cities-with-minimum-cost/
# Kruskal 算法
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1135.Connecting%20Cities%20With%20Minimum%20Cost/README.md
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

# 解法 1 · Kruskal 算法
# 要以最小总造价连通 $n$ 座城，即求最小生成树。边按造价排序后，用并查集只合并尚不连通的端点并累加费用；连通块减至 $1$ 时已是一棵树。若边用尽仍多于一块，图不连通，返回 $-1$。
# 时间复杂度 O(m log m)，空间复杂度 O(n)。其中 m 和 n 分别为边数和顶点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1135.Connecting%20Cities%20With%20Minimum%20Cost/README.md
class SolutionV1:
    def minimumCost(self, n: int, connections: list[list[int]]) -> int:
        def find(x):
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        connections.sort(key=lambda x: x[2])
        p = list(range(n))
        ans = 0
        for x, y, cost in connections:
            x, y = x - 1, y - 1
            if find(x) == find(y):
                continue
            p[find(x)] = find(y)
            # 2. 本轮对 ans 的贡献是 cost。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cost
            n -= 1
            if n == 1:
                return ans
        return -1

Solution = SolutionV1



# 解法 2 · 并查集、排序
# 时间 O(nlog^* n)，空间 (n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1135.%20Connecting%20Cities%20With%20Minimum%20Cost
class UnionFindV2:
  def __init__(self, n: int):
    self.id = list(range(n))
    self.rank = [0] * n

  def unionByRank(self, u: int, v: int) -> None:
    i = self.find(u)
    j = self.find(v)
    if i == j:
      return
    if self.rank[i] < self.rank[j]:
      self.id[i] = j
    elif self.rank[i] > self.rank[j]:
      self.id[j] = i
    else:
      self.id[i] = j
      self.rank[j] += 1

  def find(self, u: int) -> int:
    if self.id[u] != u:
      self.id[u] = self.find(self.id[u])
    return self.id[u]


class SolutionV2:
  def minimumCost(self, n: int, connections: list[list[int]]) -> int:
    ans = 0
    uf = UnionFindV2(n + 1)

    # Sort by cost.
    connections.sort(key=lambda x: x[2])

    for u, v, cost in connections:
      if uf.find(u) == uf.find(v):
        continue
      uf.unionByRank(u, v)
      # 本轮对 ans 的贡献是 cost。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += cost

    root = uf.find(1)
    if any(uf.find(i) != root for i in range(1, n + 1)):
      return -1

    return ans
