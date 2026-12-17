# LeetCode 797 · 所有可能的路径 / All Paths From Source to Target · Medium
# 配套笔记  ../LT_0797_图与网格搜索_所有可能的路径.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3],[3],[]]] → [[0,1,3],[0,2,3]]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #635
# https://leetcode.cn/problems/all-paths-from-source-to-target/
# BFS、DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0797.All%20Paths%20From%20Source%20to%20Target/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/797.%20All%20Paths%20From%20Source%20to%20Target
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

# 解法 1 · BFS
# 有向无环图上枚举 $0$ 到 $n-1$ 的全部路径。 $n≤ 15$，路径数可到指数级，但必须全部输出，广搜或深搜都可以。 队列保存整条路径，弹出后若终点则收入答案，否则把每个后继接在后面再入队。
# DAG 中 P 条路径、路径最长 n。显式复制路径的时间及含结果的空间可用 O(n²·2ⁿ) 作保守上界；输出本身占所有返回路径的总长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0797.All%20Paths%20From%20Source%20to%20Target/README.md
class SolutionV1:
    def allPathsSourceTarget(self, graph: list[list[int]]) -> list[list[int]]:
        n = len(graph)
        q = deque([[0]])
        ans = []
        while q:
            path = q.popleft()
            u = path[-1]
            if u == n - 1:
                ans.append(path)
                continue
            for v in graph[u]:
                # 样例 1 中的一步  path=[0], v=1, q=[] → q=[[0,1]]。
                q.append(path + [v])
        return ans

# 解法 2 · DFS
# 以 dfs(v, path + [v]) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(n · 2^n)，空间 O(n · 2^n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/797.%20All%20Paths%20From%20Source%20to%20Target
class SolutionV2:
  def allPathsSourceTarget(self, graph: list[list[int]]) -> list[list[int]]:
    ans = []

    def dfs(u: int, path: list[int]) -> None:
      if u == len(graph) - 1:
        ans.append(path)
        return

      for v in graph[u]:
        dfs(v, path + [v])

    dfs(0, [0])
    return ans

Solution = SolutionV1
