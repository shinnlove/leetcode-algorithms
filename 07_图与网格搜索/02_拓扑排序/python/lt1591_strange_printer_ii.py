# LeetCode 1591 · 奇怪的打印机 II / Strange Printer II · Hard
# 配套笔记  ../LT_1591_图与网格搜索_奇怪的打印机_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1,1,1],[1,2,2,1],[1,2,2,1],[1,1,1,1]]] → true
# 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #1984
# https://leetcode.cn/problems/strange-printer-ii/
# 哈希集合
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1591.%20Strange%20Printer%20II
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

# 解法 1 · 哈希集合
# 时间 O(60 · mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1591.%20Strange%20Printer%20II
from enum import Enum


class StateV1(Enum):
  INIT = 0
  VISITING = 1
  VISITED = 2


class SolutionV1:
  def isPrintable(self, targetGrid: list[list[int]]) -> bool:
    MAX_COLOR = 60
    m = len(targetGrid)
    n = len(targetGrid[0])

    # graph[u] := {v1, v2} means v1 and v2 cover u
    graph = [set() for _ in range(MAX_COLOR + 1)]

    for color in range(1, MAX_COLOR + 1):
      # Get the rectangle of the current color.
      # 1. 样例 1 中的一步  m=4 → minI=4。
      minI = m
      minJ = n
      maxI = -1
      maxJ = -1
      for i in range(m):
        for j in range(n):
          if targetGrid[i][j] == color:
            # 2. minI 是滚动维护的历史最小值。新候选 i 不能改进时保留原值。
            minI = min(minI, i)
            minJ = min(minJ, j)
            # 3. maxI 是滚动维护的历史最大值。新候选 i 不能改进时保留原值。
            maxI = max(maxI, i)
            maxJ = max(maxJ, j)

      # Add any color covering the current as the children.
      for i in range(minI, maxI + 1):
        for j in range(minJ, maxJ + 1):
          if targetGrid[i][j] != color:
            graph[color].add(targetGrid[i][j])

    states = [StateV1.INIT] * (MAX_COLOR + 1)

    def hasCycle(u: int) -> bool:
      if states[u] == StateV1.VISITING:
        return True
      if states[u] == StateV1.VISITED:
        return False
      states[u] = StateV1.VISITING
      if any(hasCycle(v) for v in graph[u]):
        return True
      states[u] = StateV1.VISITED
      return False

    return not (any(hasCycle(i) for i in range(1, MAX_COLOR + 1)))

Solution = SolutionV1



# 解法 2 · 哈希计数、栈
# 时间 O(c * m * n + e), c is the number of colors，空间 O(e)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/strange-printer-ii.cpp
# Time:  O(c * m * n + e), c is the number of colors
#                        , e is the number of edges in adj, at most O(c^2)
# Space: O(e)

import collections


class SolutionV2(object):
    def isPrintable(self, targetGrid):
        """
        :type targetGrid: List[List[int]]
        :rtype: bool
        """
        VISITING, VISITED = range(2)
        def has_cycle(adj, color, lookup):
            stk = [(1, color)]
            while stk:
                step, color = stk.pop()
                if step == 1:
                    lookup[color] = VISITING
                    stk.append((2, color))
                    for new_color in adj[color]:
                        if new_color in lookup:
                            if lookup[new_color] == VISITED:
                                continue
                            return True  # VISITING
                        stk.append((1, new_color))
                elif step == 2:
                    lookup[color] = VISITED
            return False

        boxes = collections.defaultdict(lambda:[len(targetGrid), len(targetGrid[0]), -1, -1])
        for r, row in enumerate(targetGrid):
            for c, color in enumerate(row):
                boxes[color][0] = min(boxes[color][0], r)
                boxes[color][1] = min(boxes[color][1], c)
                boxes[color][2] = max(boxes[color][2], r)
                boxes[color][3] = max(boxes[color][3], c)
        adj = collections.defaultdict(set)
        for color, (min_r, min_c, max_r, max_c) in boxes.items():
            for r in range(min_r, max_r+1):
                for c in range(min_c, max_c+1):
                    if targetGrid[r][c] != color:
                        adj[color].add(targetGrid[r][c])

        lookup = {}
        return all(color in lookup or not has_cycle(adj, color, lookup) for color in boxes.keys())
            




# 解法 3 · 哈希计数
# 时间 O(c * m * n + e), c is the number of colors，空间 O(e)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/strange-printer-ii.cpp
import collections
class SolutionV3(object):
    def isPrintable(self, targetGrid):
        """
        :type targetGrid: List[List[int]]
        :rtype: bool
        """
        VISITING, VISITED = range(2)
        def has_cycle(adj, color, lookup):
            lookup[color] = VISITING
            for new_color in adj[color]:
                if (new_color not in lookup and has_cycle(adj, new_color, lookup)) or \
                   lookup[new_color] == VISITING:
                    return True
            lookup[color] = VISITED
            return False          

        MAX_COLOR = 60
        adj = collections.defaultdict(set)
        for color in range(1, MAX_COLOR+1):
            min_r = len(targetGrid)
            min_c = len(targetGrid[0])
            max_r = -1
            max_c = -1
            for r in range(len(targetGrid)):
                for c in range(len(targetGrid[r])):
                    if targetGrid[r][c] == color:
                        # 1. min_r 是滚动维护的历史最小值。新候选 r 不能改进时保留原值。
                        min_r = min(min_r, r)
                        min_c = min(min_c, c)
                        # 2. max_r 是滚动维护的历史最大值。新候选 r 不能改进时保留原值。
                        max_r = max(max_r, r)
                        max_c = max(max_c, c)
            for r in range(min_r, max_r+1):
                for c in range(min_c, max_c+1):
                    if targetGrid[r][c] != color:
                        adj[color].add(targetGrid[r][c])

        lookup = {}
        return all(color in lookup or not has_cycle(adj, color, lookup) for color in range(1, MAX_COLOR+1))
