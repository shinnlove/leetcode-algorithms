# LeetCode 2316 · 统计无向图中无法互相到达点对数 / Count Unreachable Pairs of Nodes in an Undirected Graph · Medium
# 配套笔记  ../LT_2316_图与网格搜索_统计无向图中无法互相到达点对数.md
# 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[0,2],[1,2]]] → 0
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1188
# https://leetcode.cn/problems/count-unreachable-pairs-of-nodes-in-an-undirected-graph/
# DFS、显式栈、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2316.Count%20Unreachable%20Pairs%20of%20Nodes%20in%20an%20Undirected%20Graph/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2316.%20Count%20Unreachable%20Pairs%20of%20Nodes%20in%20an%20Undirected%20Graph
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

# 解法 1 · DFS
# 不可达点对来自不同连通块。 $n ≤ 10^5$，不宜枚举点对。块与块之间的对数等于块大小的两两乘积。 DFS 求出每个连通块大小 $t$，与此前所有块大小之和 $s$ 相乘累加，再把 $t$ 并入 $s$。每个点边只访问一次。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2316.Count%20Unreachable%20Pairs%20of%20Nodes%20in%20an%20Undirected%20Graph/README.md
class SolutionV1:
    def countPairs(self, n: int, edges: list[list[int]]) -> int:
        def dfs(i: int) -> int:
            if vis[i]:
                return 0
            # 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = True
            return 1 + sum(dfs(j) for j in g[i])

        g = [[] for _ in range(n)]
        for a, b in edges:
            # 2. 样例 1 中的一步  b=1, g[0]=[], a=0 → g[0]=[1]。
            g[a].append(b)
            g[b].append(a)
        vis = [False] * n
        ans = s = 0
        for i in range(n):
            t = dfs(i)
            ans += s * t
            # 3. 本轮对 s 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
            s += t
        return ans

# 解法 2 · 显式栈
# 不可达点对来自不同连通块。 $n ≤ 10^5$，不宜枚举点对。块与块之间的对数等于块大小的两两乘积。 从块内一点递归走进邻居，链上的调用深度就是块的大小；Python 里 `sum` 的生成器还会再占一层，几百个点就会超出递归栈。块的大小与访问顺序无关。 因此每个连通块改用显式栈：入栈时标记，弹出时计数，只把未标记的邻居压入。块大小 $t$ 与此前各块大小之和 $s$ 相乘累加，再把 $t$ 并入 $s$。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2316.Count%20Unreachable%20Pairs%20of%20Nodes%20in%20an%20Undirected%20Graph/README.md
class SolutionV2:
    def countPairs(self, n: int, edges: list[list[int]]) -> int:
        def dfs(i: int) -> int:
            if vis[i]:
                return 0
            # 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = True
            stk = [i]
            cnt = 0
            while stk:
                u = stk.pop()
                # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
                for j in g[u]:
                    if not vis[j]:
                        # 3. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j] = True
                        stk.append(j)
            return cnt

        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        vis = [False] * n
        ans = s = 0
        for i in range(n):
            t = dfs(i)
            ans += s * t
            s += t
        return ans

# 解法 3 · 逐项维护状态
# 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2316.%20Count%20Unreachable%20Pairs%20of%20Nodes%20in%20an%20Undirected%20Graph
class SolutionV3:
  def countPairs(self, n: int, edges: list[list[int]]) -> int:
    ans = 0
    graph = [[] for _ in range(n)]
    seen = [0] * n
    unreached = n

    for u, v in edges:
      graph[u].append(v)
      graph[v].append(u)

    for i in range(n):
      reached = self._dfs(graph, i, seen)
      unreached -= reached
      ans += unreached * reached

    return ans

  def _dfs(self, graph: list[list[int]], u: int, seen: list[bool]) -> int:
    if seen[u]:
      return 0
    # 记录已访问的位置 u。若其他路径也能到达这里，需要判断标记的有效期。
    seen[u] = True
    return functools.reduce(lambda subtotal, v:
                            subtotal + self._dfs(graph, v, seen), graph[u], 1)

Solution = SolutionV1
