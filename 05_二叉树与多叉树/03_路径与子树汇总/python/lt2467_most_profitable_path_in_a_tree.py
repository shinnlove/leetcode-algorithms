# LeetCode 2467 · 树上最大得分和路径 / Most Profitable Path in a Tree · Medium
# 配套笔记  ../LT_2467_二叉树与多叉树_树上最大得分和路径.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,2],[1,3],[3,4]],3,[-2,4,2,-4,6]] → 6
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1170
# https://leetcode.cn/problems/most-profitable-path-in-a-tree/
# 两次 DFS、两次显式栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2467.Most%20Profitable%20Path%20in%20a%20Tree/README.md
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

# 解法 1 · 两次 DFS
# Bob 的路线固定为 $bob\to 0$，Alice 从 $0$ 走向某一叶子。 $n ≤ 10^5$，先 DFS 记下 Bob 到达各点的时间 $ts$。 再从 $0$ 出发 DFS：到达时刻等于 $ts[i]$ 则平分收益，更早则独得，更晚则门已空。在叶子更新最大得分。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2467.Most%20Profitable%20Path%20in%20a%20Tree/README.md
class SolutionV1:
    def mostProfitablePath(
        self, edges: list[list[int]], bob: int, amount: list[int]
    ) -> int:
        def dfs1(i, fa, t):
            if i == 0:
                ts[i] = min(ts[i], t)
                return True
            for j in g[i]:
                if j != fa and dfs1(j, i, t + 1):
                    ts[j] = min(ts[j], t + 1)
                    return True
            return False

        def dfs2(i, fa, t, v):
            if t == ts[i]:
                v += amount[i] // 2
            elif t < ts[i]:
                v += amount[i]
            nonlocal ans
            if len(g[i]) == 1 and g[i][0] == fa:
                # 1. ans 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                ans = max(ans, v)
                return
            for j in g[i]:
                if j != fa:
                    dfs2(j, i, t + 1, v)

        n = len(edges) + 1
        g = defaultdict(list)
        # 2. 样例 1 中的一步  n=5 → ts=[5,5,5,5,5]。
        ts = [n] * n
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        dfs1(bob, -1, 0)
        ts[bob] = 0
        ans = -inf
        dfs2(0, -1, 0, 0)
        return ans

# 解法 2 · 两次显式栈
# Bob 的路线是树上从 $bob$ 到根 $0$ 的唯一路径，Alice 从 $0$ 走向某个叶子，答案取她的最大净收入。 $n≤ 10^5$，沿一条链递归时调用深度等于节点数，链长达到 $1000$ 就会超出 Python 的递归上限。路径唯一，不必在搜索中层层返回：先用栈从 $0$ 记下父亲，再顺着父亲把 Bob 的到达时间写入 $ts$，其余节点保持哨兵 $n$。Alice 在节点 $i$ 的得分只取决于她的时刻 $t$ 与 $ts[i]$ 的先后，第二遍用栈做前序。弹出时按同时、更早、更晚累加收益，仅当该点只与父亲相邻时才把它当作叶子并更新答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2467.Most%20Profitable%20Path%20in%20a%20Tree/README.md
class SolutionV2:
    def mostProfitablePath(
        self, edges: list[list[int]], bob: int, amount: list[int]
    ) -> int:
        n = len(edges) + 1
        g = defaultdict(list)
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        parent = [-1] * n
        seen = [False] * n
        # 1. 记录已访问的位置 0。若其他路径也能到达这里，需要判断标记的有效期。
        seen[0] = True
        stk = [0]
        while stk:
            i = stk.pop()
            for j in g[i]:
                if not seen[j]:
                    # 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                    seen[j] = True
                    parent[j] = i
                    stk.append(j)
        ts = [n] * n
        x, t = bob, 0
        while x != -1:
            ts[x] = t
            x = parent[x]
            t += 1
        ans = -inf
        walk = [(0, -1, 0, 0)]
        while walk:
            i, fa, t, v = walk.pop()
            if t == ts[i]:
                v += amount[i] // 2
            elif t < ts[i]:
                v += amount[i]
            if len(g[i]) == 1 and g[i][0] == fa:
                # 3. ans 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                ans = max(ans, v)
                continue
            for j in g[i]:
                if j != fa:
                    walk.append((j, i, t + 1, v))
        return ans

Solution = SolutionV1



# 解法 3 · 深度优先搜索
# 以 dfs(v, u, d + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2467.%20Most%20Profitable%20Path%20in%20a%20Tree
class SolutionV3:
  def mostProfitablePath(
      self,
      edges: list[list[int]],
      bob: int,
      amount: list[int],
  ) -> int:
    n = len(amount)
    tree = [[] for _ in range(n)]
    parent = [0] * n
    aliceDist = [-1] * n

    for u, v in edges:
      tree[u].append(v)
      tree[v].append(u)

    # Fills `parent` and `aliceDist`.
    def dfs(u: int, prev: int, d: int) -> None:
      parent[u] = prev
      aliceDist[u] = d
      for v in tree[u]:
        if aliceDist[v] == -1:
          dfs(v, u, d + 1)

    dfs(0, -1, 0)

    # Modify amount athe path from node bob to node 0.
    # For each node,
    #   1. If Bob reaches earlier than Alice does, change the amount to 0.
    #   2. If Bob and Alice reach simultaneously, devide the amount by 2.
    u = bob
    bobDist = 0
    while u != 0:
      if bobDist < aliceDist[u]:
        amount[u] = 0
      elif bobDist == aliceDist[u]:
        amount[u] //= 2
      u = parent[u]
      bobDist += 1

    return self._getMoney(tree, 0, -1, amount)

  def _getMoney(
      self,
      tree: list[list[int]],
      u: int,
      prev: int,
      amount: list[int],
  ) -> int:
    # a leaf node
    if len(tree[u]) == 1 and tree[u][0] == prev:
      return amount[u]

    maxPath = -math.inf
    for v in tree[u]:
      if v != prev:
        # maxPath 是滚动维护的历史最大值。新候选 self._getMoney(tree, v, u, amount) 不能改进时保留原值。
        maxPath = max(maxPath, self._getMoney(tree, v, u, amount))

    return amount[u] + maxPath
