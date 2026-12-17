# LeetCode 3310 · 移除可疑的方法 / Remove Methods From Project · Medium
# 配套笔记  ../LT_3310_图与网格搜索_移除可疑的方法.md
# 手算样例 1（参数列表 → 参考结果）  [4,1,[[1,2],[0,1],[3,2]]] → [0,1,2,3]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1344
# https://leetcode.cn/problems/remove-methods-from-project/
# 两次 DFS、两次显式栈、BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3310.Remove%20Methods%20From%20Project/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3310.%20Remove%20Methods%20From%20Project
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
# 从 $k$ 沿调用边可达的方法是可疑的，但不能删除仍被干净方法调用的节点，否则会误伤整块可达代码。图规模允许线性遍历。 第一次沿有向边从 $k$ 标记可疑闭包。第二次从所有尚未标记的点出发，沿无向边把被干净方法触及的节点撤销标记。 两次遍历后仍保持可疑的方法才真正删除，其余下标即为答案。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别表示方法数量和调用关系数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3310.Remove%20Methods%20From%20Project/README.md
class SolutionV1:
    def remainingMethods(
        self, n: int, k: int, invocations: list[list[int]]
    ) -> list[int]:
        def dfs(i: int):
            suspicious[i] = True
            for j in g[i]:
                if not suspicious[j]:
                    dfs(j)

        def dfs2(i: int):
            # 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = True
            for j in f[i]:
                if not vis[j]:
                    suspicious[j] = False
                    dfs2(j)

        f = [[] for _ in range(n)]
        g = [[] for _ in range(n)]
        for a, b in invocations:
            # 2. 样例 1 中的一步  b=2, f[1]=[], a=1 → f[1]=[2]。
            f[a].append(b)
            f[b].append(a)
            g[a].append(b)
        suspicious = [False] * n
        dfs(k)

        vis = [False] * n
        ans = []
        for i in range(n):
            if not suspicious[i] and not vis[i]:
                dfs2(i)
        return [i for i in range(n) if not suspicious[i]]

# 解法 2 · 两次显式栈
# 从 $k$ 沿调用边可达的方法是可疑的，但不能删除仍被干净方法调用的节点。 $n ≤ 10^5$，图上线性遍历即可。 从 $k$ 递归走进被调方法，链上的调用深度就是 $n$，会超出递归栈。可疑集合和后来被撤销的集合都只取决于可达性，与邻居顺序无关。 因此两次都改用显式栈。第一次沿有向边从 $k$ 标记可疑闭包，入栈时打标记。第二次从所有尚未标记的点出发，沿无向边把被干净方法触及的节点撤销标记。两次之后仍可疑的方法删除，其余下标即为答案。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别表示方法数量和调用关系数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3310.Remove%20Methods%20From%20Project/README.md
class SolutionV2:
    def remainingMethods(
        self, n: int, k: int, invocations: list[list[int]]
    ) -> list[int]:
        f = [[] for _ in range(n)]
        g = [[] for _ in range(n)]
        for a, b in invocations:
            f[a].append(b)
            f[b].append(a)
            g[a].append(b)
        suspicious = [False] * n
        suspicious[k] = True
        stk = [k]
        while stk:
            i = stk.pop()
            for j in g[i]:
                if not suspicious[j]:
                    suspicious[j] = True
                    stk.append(j)
        vis = [False] * n
        for i in range(n):
            if suspicious[i] or vis[i]:
                continue
            # 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = True
            stk = [i]
            while stk:
                u = stk.pop()
                for j in f[u]:
                    if not vis[j]:
                        suspicious[j] = False
                        # 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j] = True
                        stk.append(j)
        return [i for i in range(n) if not suspicious[i]]

# 解法 3 · BFS
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3310.%20Remove%20Methods%20From%20Project
class SolutionV3:
  def remainingMethods(
      self,
      n: int,
      k: int,
      invocations: list[list[int]]
  ) -> list[int]:
    ans = []
    graph = [[] for _ in range(n)]

    for u, v in invocations:
      graph[u].append(v)

    q = collections.deque([k])
    seen = {k}

    while q:
      # 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
      for _ in range(len(q)):
        for v in graph[q.popleft()]:
          if v not in seen:
            q.append(v)
            seen.add(v)

    for u in range(n):
      if u in seen:
        continue
      for v in graph[u]:
        if v in seen:
          return list(range(n))
      ans.append(u)

    return ans

Solution = SolutionV1
