# LeetCode 1168 · 水资源分配优化 / Optimize Water Distribution in a Village · Hard
# 配套笔记  ../LT_1168_图与网格搜索_水资源分配优化.md
# 手算样例 1（参数列表 → 参考结果）  [3,[1,2,2],[[1,2,1],[2,3,1]]] → 3
# 自测  有多条等权边时，换用其中另一条边后，先检查是否仍然连通，再比较总权重。
# 07_图与网格搜索 / 05_生成树与关键边 · 全局 #1981
# https://leetcode.cn/problems/optimize-water-distribution-in-a-village/
# Kruskal 算法（最小生成树）、题解实现、堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1168.Optimize%20Water%20Distribution%20in%20a%20Village/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1168.%20Optimize%20Water%20Distribution%20in%20a%20Village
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

# 解法 1 · Kruskal 算法（最小生成树）
# 每座房屋可自建井或经管道连到已有水源。引入虚点 $0$，建井视为 $0$ 到该房屋的边，问题化为 $n+1$ 个点的最小生成树。边按费用排序后用并查集合并，连通块从 $n$ 减到 $0$（虚点与 $n$ 座房屋已全连通）即得最小费用。
# 时间复杂度 O((m + n) log (m + n))，空间复杂度 O(m + n)。其中 m 和 n 分别是 pipes 数组和 wells 数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1168.Optimize%20Water%20Distribution%20in%20a%20Village/README.md
class SolutionV1:
    def minCostToSupplyWater(
        self, n: int, wells: list[int], pipes: list[list[int]]
    ) -> int:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        for i, w in enumerate(wells, 1):
            # 2. 样例 1 中的一步  i=1, w=1, pipes=[[1,2,1],[2,3,1]] → pipes=[[1,2,1],[2,3,1],[0,1,1]]。
            pipes.append([0, i, w])
        pipes.sort(key=lambda x: x[2])
        p = list(range(n + 1))
        ans = 0
        for a, b, c in pipes:
            pa, pb = find(a), find(b)
            if pa != pb:
                p[pa] = pb
                n -= 1
                # 3. 本轮对 ans 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += c
                if n == 0:
                    return ans

# 解法 2 · 并查集与排序
# 方法一将并查集内联。方法二抽出按大小合并的 `UnionFind`，`union` 回报是否真正合并，主循环只累加费用并计数。构图与 Kruskal 顺序不变。
# n 个顶点、m 条边，先排序后并查集合并。O(m log(m+1)+mα(n)) 时间，O(m+n) 辅助上界。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1168.Optimize%20Water%20Distribution%20in%20a%20Village/README.md
class UnionFindV2:
    __slots__ = ("p", "size")

    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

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
    def minCostToSupplyWater(
        self, n: int, wells: list[int], pipes: list[list[int]]
    ) -> int:
        for i, w in enumerate(wells, 1):
            pipes.append([0, i, w])
        pipes.sort(key=lambda x: x[2])
        uf = UnionFindV2(n + 1)
        ans = 0
        for a, b, c in pipes:
            if uf.union(a, b):
                # 本轮对 ans 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += c
                n -= 1
                if n == 0:
                    return ans

# 解法 3 · 堆
# 时间 O((／V／ + ／E／)log (／V／ + ／E／))，空间 O(／V／ + ／E／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1168.%20Optimize%20Water%20Distribution%20in%20a%20Village
class SolutionV3:
  def minCostToSupplyWater(
      self,
      n: int,
      wells: list[int],
      pipes: list[list[int]],
  ) -> int:
    ans = 0
    graph = [[] for _ in range(n + 1)]
    minHeap = []  # (d, u)

    for u, v, w in pipes:
      graph[u].append((v, w))
      graph[v].append((u, w))

    # Connect virtual 0 with nodes 1 to n.
    for i, well in enumerate(wells):
      graph[0].append((i + 1, well))
      heapq.heappush(minHeap, (well, i + 1))

    mst = {0}

    while len(mst) < n + 1:
      d, u = heapq.heappop(minHeap)
      if u in mst:
        continue
      # Add the new vertex.
      mst.add(u)
      # 本轮对 ans 的贡献是 d。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += d
      # Expand if possible.
      for v, w in graph[u]:
        if v not in mst:
          heapq.heappush(minHeap, (w, v))

    return ans

Solution = SolutionV1
