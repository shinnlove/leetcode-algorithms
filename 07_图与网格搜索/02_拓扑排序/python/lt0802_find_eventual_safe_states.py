# LeetCode 802 · 找到最终的安全状态 / Find Eventual Safe States · Medium
# 配套笔记  ../LT_0802_图与网格搜索_找到最终的安全状态.md
# 从终止节点反向删边，识别不会走入环的安全点。
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[5],[0],[5],[],[]]] → [2,4,5,6]
# 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #434
# https://leetcode.cn/problems/find-eventual-safe-states/
# 拓扑排序、DFS + 三色标记法、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0802.Find%20Eventual%20Safe%20States/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/802.%20Find%20Eventual%20Safe%20States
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

# 解法 1 · 拓扑排序
# 最终安全点是出发后必然进入出度为 $0$ 的结点、且途中不进入环的点。对每个点沿出边搜索是否能走到环，会在同一条链上重复遍历。 将边反向后，原图出度变为入度。从入度为 $0$ 的点做拓扑删除，能被删掉的点恰好是无法走到环的点，亦即安全点。 $n≤ 10^4$ 时一次线性遍历即可。 出度为零的点是安全的，如果一个点只能到达安全的点，那么它同样是安全的，所以问题转换成了拓扑排序。 我们可以将图中所有边反向，得到一个反图，然后在反图上运行拓扑排序。
# 时间复杂度 O(n+m)。其中 n 表示图中的点数， m 表示图中的边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0802.Find%20Eventual%20Safe%20States/README.md
class SolutionV1:
    def eventualSafeNodes(self, graph: list[list[int]]) -> list[int]:
        rg = defaultdict(list)
        # 1. 样例 1 中的一步  graph=[[1,2],[2,3],[5],[0],[5],[],[]] → indeg=[0,0,0,0,0,0,0]。
        indeg = [0] * len(graph)
        for i, vs in enumerate(graph):
            for j in vs:
                rg[j].append(i)
            indeg[i] = len(vs)
        q = deque([i for i, v in enumerate(indeg) if v == 0])
        while q:
            i = q.popleft()
            for j in rg[i]:
                # 2. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                indeg[j] -= 1
                if indeg[j] == 0:
                    q.append(j)
        return [i for i, v in enumerate(indeg) if v == 0]

# 解法 2 · DFS + 三色标记法
# 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 拓扑排序需要建反图并维护入度。若希望沿原图直接判定，可用三色标记做一次 DFS：访问中的灰色表示当前路径成环，递归结束后标为黑色表示从该点出发皆安全。 空间上不再需要反图，答案由「该点 DFS 返回真」筛出，复杂度同为线性。 若起始节点位于一个环内，或者能到达一个环，则该节点不是安全的。否则，该节点是安全的。 - 白色（用 0 表示）：该节点尚未被访问； - 灰色（用 1 表示）：该节点位于递归栈中，或者在某个环上； - 黑色（用 2 表示）：该节点搜索完毕，是一个安全节点。
# 时间复杂度 O(n+m)。其中 n 表示图中的点数， m 表示图中的边数。 辅助空间 O(n+m)，含图结构、状态和队列/递归栈。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0802.Find%20Eventual%20Safe%20States/README.md
class SolutionV2:
    def eventualSafeNodes(self, graph: list[list[int]]) -> list[int]:
        def dfs(i):
            if color[i]:
                return color[i] == 2
            color[i] = 1
            for j in graph[i]:
                if not dfs(j):
                    return False
            color[i] = 2
            return True

        n = len(graph)
        color = [0] * n
        return [i for i in range(n) if dfs(i)]

# 解法 3 · 逐项维护状态
# 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/802.%20Find%20Eventual%20Safe%20States
from enum import Enum


class StateV3(Enum):
  INIT = 0
  VISITING = 1
  VISITED = 2


class SolutionV3:
  def eventualSafeNodes(self, graph: list[list[int]]) -> list[int]:
    states = [StateV3.INIT] * len(graph)

    def hasCycle(u: int) -> bool:
      if states[u] == StateV3.VISITING:
        return True
      if states[u] == StateV3.VISITED:
        return False
      states[u] = StateV3.VISITING
      if any(hasCycle(v) for v in graph[u]):
        return True
      states[u] = StateV3.VISITED
      return False

    return [i for i in range(len(graph)) if not hasCycle(i)]

Solution = SolutionV1
