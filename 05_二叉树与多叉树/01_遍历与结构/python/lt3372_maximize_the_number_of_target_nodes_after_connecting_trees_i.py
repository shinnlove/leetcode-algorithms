# LeetCode 3372 · 连接两棵树后最大目标节点数目 I / Maximize the Number of Target Nodes After Connecting Trees I · Medium
# 配套笔记  ../LT_3372_二叉树与多叉树_连接两棵树后最大目标节点数目_I.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2],[2,3],[2,4]],[[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]],2] → [9,7,9,8,8]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1930
# https://leetcode.cn/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/
# 枚举 + DFS、枚举 + 显式栈、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3372.Maximize%20the%20Number%20of%20Target%20Nodes%20After%20Connecting%20Trees%20I/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3372.%20Maximize%20the%20Number%20of%20Target%20Nodes%20After%20Connecting%20Trees%20I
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

# 解法 1 · 枚举 + DFS
# 以 dfs(g, b, a, d - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 把第一棵树的 $i$ 连到第二棵的某个 $j$，目标节点是距离不超过 $k$ 的点。 $n,m ≤ 1000$，可对每个起点 DFS。 连边后， $i$ 侧贡献为深度 $≤ k$ 的点数； $j$ 侧深度预算变成 $k-1$。第二棵树上这个量与 $i$ 无关，取全局最大即可。 因此先算第二棵每个点深度 $≤ k-1$ 的点数的最大值 $t$，再对第一棵每个 $i$ 加上深度 $≤ k$ 的点数。
# 时间复杂度 O(n^2 + m^2)，空间复杂度 O(n + m)。其中 n 和 m 分别为两棵树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3372.Maximize%20the%20Number%20of%20Target%20Nodes%20After%20Connecting%20Trees%20I/README.md
class SolutionV1:
    def maxTargetNodes(
        self, edges1: list[list[int]], edges2: list[list[int]], k: int
    ) -> list[int]:
        def build(edges: list[list[int]]) -> list[list[int]]:
            n = len(edges) + 1
            g = [[] for _ in range(n)]
            for a, b in edges:
                # 样例 1 中的一步  b=1, g[0]=[], a=0 → g[0]=[1]。
                g[a].append(b)
                g[b].append(a)
            return g

        def dfs(g: list[list[int]], a: int, fa: int, d: int) -> int:
            if d < 0:
                return 0
            cnt = 1
            for b in g[a]:
                if b != fa:
                    cnt += dfs(g, b, a, d - 1)
            return cnt

        g2 = build(edges2)
        m = len(edges2) + 1
        t = max(dfs(g2, i, -1, k - 1) for i in range(m))
        g1 = build(edges1)
        n = len(edges1) + 1
        return [dfs(g1, i, -1, k) + t for i in range(n)]

# 解法 2 · 枚举 + 显式栈
# 以 dfs(g2, i, -1, k - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 把第一棵树的节点 $i$ 连到第二棵树的某个节点 $j$，目标节点是距离不超过 $k$ 的点。 $n, m, k ≤ 1000$，对每个起点各走一遍是 $O(n^2 + m^2)$，约束内可行。 从起点递归进入孩子、剩余深度每次减一，链上 $k$ 接近 $n$ 时调用深度就是 $n$，会超出递归栈。点数只与“是否落在预算内”有关，与兄弟的访问顺序无关。 因此每个起点改用显式栈，栈帧是 $(\text{节点}, \text{父节点}, \text{剩余深度})$。弹出时计入该点；剩余深度为 $0$ 就不再扩展，否则把另一侧邻居以剩余深度减一压入。第二棵树的预算是 $k - 1$，与 $i$ 无关，取最大值后再加到第一棵每个起点上。
# 时间复杂度 O(n^2 + m^2)，空间复杂度 O(n + m)。其中 n 和 m 分别为两棵树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3372.Maximize%20the%20Number%20of%20Target%20Nodes%20After%20Connecting%20Trees%20I/README.md
class SolutionV2:
    def maxTargetNodes(
        self, edges1: list[list[int]], edges2: list[list[int]], k: int
    ) -> list[int]:
        def build(edges: list[list[int]]) -> list[list[int]]:
            n = len(edges) + 1
            g = [[] for _ in range(n)]
            for a, b in edges:
                g[a].append(b)
                g[b].append(a)
            return g

        def dfs(g: list[list[int]], a: int, fa: int, d: int) -> int:
            if d < 0:
                return 0
            stk = [(a, fa, d)]
            cnt = 0
            while stk:
                u, p, rem = stk.pop()
                # 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
                if rem == 0:
                    continue
                for b in g[u]:
                    if b != p:
                        stk.append((b, u, rem - 1))
            return cnt

        g2 = build(edges2)
        m = len(edges2) + 1
        t = max(dfs(g2, i, -1, k - 1) for i in range(m))
        g1 = build(edges1)
        n = len(edges1) + 1
        return [dfs(g1, i, -1, k) + t for i in range(n)]

# 解法 3 · 逐项维护状态
# 时间 O(k(n + m))，空间 O(n + m)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3372.%20Maximize%20the%20Number%20of%20Target%20Nodes%20After%20Connecting%20Trees%20I
class SolutionV3:
  def maxTargetNodes(
      self,
      edges1: list[list[int]],
      edges2: list[list[int]],
      k: int
  ) -> list[int]:
    graph1 = self._buildGraph(edges1)
    graph2 = self._buildGraph(edges2)
    maxReachableInGraph2 = 0

    # 边界自测  令 k 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
    if k > 0:
      for i in range(len(edges2) + 1):
        maxReachableInGraph2 = max(maxReachableInGraph2,
                                   self._dfs(graph2, i, -1, k - 1))

    return [maxReachableInGraph2 + self._dfs(graph1, i, -1, k)
            for i in range(len(edges1) + 1)]

  def _dfs(self, graph: list[list[int]], u: int, prev: int, k: int) -> int:
    """Returns the number of nodes that can be reached from u with k steps."""
    if k == 0:
      return 1
    res = 0
    for v in graph[u]:
      if v != prev:
        res += self._dfs(graph, v, u, k - 1)
    return 1 + res

  def _buildGraph(self, edges: list[list[int]]) -> list[list[int]]:
    graph = [[] for _ in range(len(edges) + 1)]
    for u, v in edges:
      graph[u].append(v)
      graph[v].append(u)
    return graph

Solution = SolutionV1
