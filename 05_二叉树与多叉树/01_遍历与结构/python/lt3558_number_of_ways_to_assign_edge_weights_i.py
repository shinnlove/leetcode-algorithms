# LeetCode 3558 · 给边赋权值的方案数 I / Number of Ways to Assign Edge Weights I · Medium
# 配套笔记  ../LT_3558_二叉树与多叉树_给边赋权值的方案数_I.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2]]] → 1
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1482
# https://leetcode.cn/problems/number-of-ways-to-assign-edge-weights-i/
# DFS + 数学、显式栈 + 数学、BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3558.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3558.%20Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I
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

# 解法 1 · DFS + 数学
# 从 $1$ 到最深叶子的路径有 $d$ 条边，每条赋 $1$ 或 $2$，代价为奇数当且仅当有奇数条 $1$。其余边任意。 从 $d$ 条中选奇数条的方案数为 $2^{d-1}$（ $d=0$ 时为 $0$）。DFS 求深度后快速幂即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3558.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I/README.md
class SolutionV1:
    def assignEdgeWeights(self, edges: list[list[int]]) -> int:
        def dfs(i: int, fa: int = 0) -> int:
            res = 0
            for j in g[i]:
                if j != fa:
                    # 1. res 是滚动维护的历史最大值。新候选 dfs(j, i) + 1 不能改进时保留原值。
                    res = max(res, dfs(j, i) + 1)
            return res

        n = len(edges) + 1
        # 2. 样例 1 中的一步  n=2 → g=[[],[],[]]。
        g = [[] for _ in range(n + 1)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        d = dfs(1)
        return pow(2, d - 1, 10**9 + 7)

# 解法 2 · 显式栈 + 数学
# 从 $1$ 到最深叶子的路径有 $d$ 条边，每条赋 $1$ 或 $2$，代价为奇数当且仅当有奇数条 $1$。其余边任意。从 $d$ 条中选奇数条的方案数为 $2^{d-1}$（ $d = 0$ 时为 $0$）。 $n ≤ 10^5$。从根递归进入孩子，链上的调用深度就是 $n$，会超出递归栈。这条深度只是根到某点的边数，兄弟的访问顺序不影响最大值。 因此用显式栈保存 $(\text{节点}, \text{父节点}, \text{深度})$。弹出时更新最大深度，并把父节点以外的邻居以深度加一压入。得到 $d$ 后再对 $2^{d-1}$ 做快速幂。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3558.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I/README.md
class SolutionV2:
    def assignEdgeWeights(self, edges: list[list[int]]) -> int:
        n = len(edges) + 1
        g = [[] for _ in range(n + 1)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        stk = [(1, 0, 0)]
        d = 0
        while stk:
            i, fa, dep = stk.pop()
            # d 是滚动维护的历史最大值。新候选 dep 不能改进时保留原值。
            d = max(d, dep)
            for j in g[i]:
                if j != fa:
                    stk.append((j, i, dep + 1))
        return pow(2, d - 1, 10**9 + 7)

# 解法 3 · BFS
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3558.%20Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I
class SolutionV3:
  def assignEdgeWeights(self, edges: list[list[int]]) -> int:
    MOD = 1_000_000_007
    n = len(edges) + 1
    graph = [[] for _ in range(n + 1)]

    for u, v in edges:
      graph[u].append(v)
      graph[v].append(u)

    q = collections.deque([1])
    seen = {1}

    step = 0
    while q:
      # 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
      for _ in range(len(q)):
        u = q.popleft()
        for v in graph[u]:
          if v not in seen:
            q.append(v)
            seen.add(v)
      step += 1

    return pow(2, step - 2, MOD) if step > 0 else 0

Solution = SolutionV1
