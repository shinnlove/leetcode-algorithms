# LeetCode 2097 · 合法重新排列数对 / Valid Arrangement of Pairs · Hard
# 配套笔记  ../LT_2097_图与网格搜索_合法重新排列数对.md
# 手算样例 1（参数列表 → 参考结果）  [[[5,1],[4,5],[11,9],[9,4]]] → [[11,9],[9,4],[4,5],[5,1]]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1830
# https://leetcode.cn/problems/valid-arrangement-of-pairs/
# 欧拉路径、哈希计数、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2097.Valid%20Arrangement%20of%20Pairs/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2097.%20Valid%20Arrangement%20of%20Pairs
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

# 解法 1 · 欧拉路径
# 以 dfs(v) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# $m$ 达到 $10^5$，把数对全排列再检查首尾相接无法通过。 合法排列要求每条有向边恰好用一次，开销在寻找这条顺序。 每个数对 $[u,v]$ 是从 $u$ 到 $v$ 的边，题目保证存在欧拉路径。出度比入度多 $1$ 的点是唯一起点。若所有点出入度相等，从任意有出边的点出发都可以，代码取 $pairs[0][0]$。 因此用邻接表保存尚未使用的出边。Hierholzer 先弹出一条边并递归走完，返回后再把这条边记入答案，最后整体反转。后序记录是因为死胡同必须先写入，回到分叉点再走剩下的边。
# 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 是 pairs 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2097.Valid%20Arrangement%20of%20Pairs/README.md
class SolutionV1:
    def validArrangement(self, pairs: list[list[int]]) -> list[list[int]]:
        g = defaultdict(list)
        indeg = defaultdict(int)
        for u, v in pairs:
            # 样例 1 中的一步  v=1, g={}, u=5 → g[5]=[1]。
            g[u].append(v)
            indeg[v] += 1

        start = pairs[0][0]
        for u, vs in g.items():
            if len(vs) == indeg[u] + 1:
                start = u
                break

        ans = []

        def dfs(u: int):
            while len(g[u]):
                v = g[u].pop()
                dfs(v)
                ans.append((u, v))

        dfs(start)
        ans.reverse()
        return ans

# 解法 2 · 哈希计数、栈
# 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2097.%20Valid%20Arrangement%20of%20Pairs
class SolutionV2:
  def validArrangement(self, pairs: list[list[int]]) -> list[list[int]]:
    ans = []
    graph = collections.defaultdict(list)
    outDegree = collections.Counter()
    inDegrees = collections.Counter()

    for start, end in pairs:
      graph[start].append(end)
      outDegree[start] += 1
      inDegrees[end] += 1

    def getStartNode() -> int:
      for u in graph.keys():
        if outDegree[u] - inDegrees[u] == 1:
          return u
      return pairs[0][0]  # Arbitrarily choose a node.

    def euler(u: int) -> None:
      stack = graph[u]
      while stack:
        v = stack.pop()
        euler(v)
        ans.append([u, v])

    euler(getStartNode())
    return ans[::-1]


Solution = SolutionV1
