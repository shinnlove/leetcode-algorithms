# LeetCode 851 · 喧闹和富有 / Loud and Rich · Medium
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #1163
# https://leetcode.cn/problems/loud-and-rich/
# DFS、DFS、记忆化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0851.Loud%20and%20Rich/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/851.%20Loud%20and%20Rich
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
# 在「更富有」构成的 DAG 上，每人要找自己及所有更富者中最安静的人。 $n≤ 500$，对每个人做一次搜索会重复走同一子图。 建从穷人指向富人的边，记忆化 DFS：答案先取自己，再与所有更富邻居的答案比安静值。每个点只算一次，再按编号输出。
# 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 和 n 分别为 richer 数组和 quiet 数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0851.Loud%20and%20Rich/README.md
class SolutionV1:
    def loudAndRich(self, richer: list[list[int]], quiet: list[int]) -> list[int]:
        def dfs(i: int):
            if ans[i] != -1:
                return
            ans[i] = i
            for j in g[i]:
                dfs(j)
                if quiet[ans[j]] < quiet[ans[i]]:
                    ans[i] = ans[j]

        g = defaultdict(list)
        for a, b in richer:
            g[b].append(a)
        n = len(quiet)
        ans = [-1] * n
        for i in range(n):
            dfs(i)
        return ans

# 解法 2 · DFS、记忆化
# 同一组递归参数只展开一次；返回值保存在缓存中，后续命中时直接复用。递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
# 时间 O(／V／ + ／E／), 其中 ／V／ = ／quiet／ and ／E／ = ／richer／，空间 O(／V／ + ／E／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/851.%20Loud%20and%20Rich
class SolutionV2:
  def loudAndRich(self, richer: list[list[int]], quiet: list[int]) -> list[int]:
    graph = [[] for _ in range(len(quiet))]

    for v, u in richer:
      graph[u].append(v)

    @functools.lru_cache(None)
    def dfs(u: int) -> int:
      ans = u

      for v in graph[u]:
        res = dfs(v)
        if quiet[res] < quiet[ans]:
          ans = res

      return ans

    return map(dfs, range(len(graph)))

Solution = SolutionV1
