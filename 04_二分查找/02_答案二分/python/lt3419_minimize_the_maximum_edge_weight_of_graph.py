# LeetCode 3419 · 图的最大边权的最小值 / Minimize the Maximum Edge Weight of Graph · Medium
# 配套笔记  ../LT_3419_二分查找_图的最大边权的最小值.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[1,0,1],[2,0,2],[3,0,1],[4,3,1],[2,1,1]],2] → 1
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1873
# https://leetcode.cn/problems/minimize-the-maximum-edge-weight-of-graph/
# 二分查找、哈希集合、双指针、二分答案 + DFS、Dijkstra
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3419.%20Minimize%20the%20Maximum%20Edge%20Weight%20of%20Graph
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/c/README.md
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

# 解法 1 · 二分查找、哈希集合、双指针
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3419.%20Minimize%20the%20Maximum%20Edge%20Weight%20of%20Graph
class SolutionV1:
  def minMaxWeight(self, n: int, edges: list[list[int]], threshold: int) -> int:
    MAX = 1000000
    reversedGraph = [[] for _ in range(n)]

    for u, v, w in edges:
      # 1. 样例 1 中的一步  u=1, w=1, reversedGraph[0]=[] → reversedGraph[0]=[(1,1)]。
      reversedGraph[v].append((u, w))

    l = 1
    r = MAX + 1

    while l < r:
      m = (l + r) // 2
      if self._dfs(reversedGraph, 0, m, set()) == n:
        r = m
      else:
        # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1

    return -1 if l == MAX + 1 else l

  def _dfs(
      self,
      reversedGraph: list[list[tuple]],
      u: int,
      maxWeight: int,
      seen: set[int]
  ) -> int:
    """Returns the number of nodes reachable from u with weight <= maxWeight."""
    res = 1
    seen.add(u)
    for v, w in reversedGraph[u]:
      if w > maxWeight or v in seen:
        continue
      res += self._dfs(reversedGraph, v, maxWeight, seen)
    return res

# 解法 2 · 二分答案 + DFS
# 以 dfs(y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 把图中的每条边反向，那么原问题等价于删边之后： - 从 $0$ 出发，必须能访问到所有点。 - 每个点的入度至多为 $threshold$。 在这种情况下，由于从 $0$ 出发，在不访问重复节点的情况下，DFS 过程是一棵树（叫做 DFS 树），每个节点都只有一个父节点（除了根节点 $0$ 没有父节点）。所以一定存在一种删边方案，使得每个点的入度恰好为 $1$（除了根节点 $0$ 没有入度），因此我们一定能满足 $threshold$ 的要求。 所以 $threshold$ 是多余的。 设最大边权为 $upper$。 由于 $upper$ 越大，越能够从 $0$ 出发，访问到所有点。据此，可以二分猜答案。 于是问题变成： - 从 $0$ 出发，只经过边权 $≤ upper$ 的边，能否访问到所有点。 DFS 即可，过程中统计访问到的节点个数（或者剩余未访问的节点个数）。 关于二分算法的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。
# 时间复杂度：O(mlog U)，其中 m 是 edges 的长度，U 是所有边权的最大值。 空间复杂度：O(m)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/c/README.md
class SolutionV2:
    def minMaxWeight(self, n: int, edges: List[List[int]], _: int) -> int:
        if len(edges) < n - 1:
            return -1

        g = [[] for _ in range(n)]
        for x, y, w in edges:
            g[y].append((x, w))

        vis = [0] * n
        def check(upper: int) -> bool:
            def dfs(x: int) -> int:
                vis[x] = upper  # 避免每次二分重新创建 vis 数组
                cnt = 1
                for y, w in g[x]:
                    if w <= upper and vis[y] != upper:
                        # 本轮对 cnt 的贡献是 dfs(y)。手推时保留累加前后的两个值，检查是否多算了一次。
                        cnt += dfs(y)
                return cnt
            return dfs(0) == n

        max_w = max(e[2] for e in edges)
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        ans = bisect_left(range(max_w + 1), True, 1, key=check)
        return -1 if ans > max_w else ans

# 解法 3 · Dijkstra
# - 时间复杂度：$O(mlog U)$，其中 $m$ 是 $edges$ 的长度，$U$ 是所有边权的最大值。 - 空间复杂度：$O(m)$。 前置知识：Dijkstra 算法介绍。 也可以从 $0$ 出发，每次走当前能访问到的边中，边权最小的边，这类似 Dijkstra 求最短路。 本题是计算路径边权最大值，把 Dijkstra 算法中的 $+$ 改成 $max$ 即可。 最终答案为 $max(dis)$。 问：能否只用 DFS 做？每次优先访问边权小的边。
# 时间复杂度：O(mlog m)，其中 m 是 edges 的长度。 空间复杂度：O(m)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/432/c/README.md
class SolutionV3:
    def minMaxWeight(self, n: int, edges: List[List[int]], _: int) -> int:
        if len(edges) < n - 1:
            return -1

        g = [[] for _ in range(n)]
        for x, y, w in edges:
            g[y].append((x, w))

        dis = [inf] * n
        dis[0] = 0
        h = [(0, 0)]  # (路径最大边权, 节点编号)
        while h:
            d, x = heappop(h)
            # 边界自测  令 d 恰好等于 dis[x]，不会进入这一分支。若改变比较符号，最小反例是什么？
            if d > dis[x]:
                continue
            for y, w in g[x]:
                new_d = max(d, w)
                if new_d < dis[y]:
                    dis[y] = new_d
                    heappush(h, (new_d, y))

        ans = max(dis)
        return -1 if ans == inf else ans

Solution = SolutionV1
