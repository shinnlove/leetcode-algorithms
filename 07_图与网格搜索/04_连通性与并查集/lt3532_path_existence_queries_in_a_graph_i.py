# LeetCode 3532 · 针对图的路径存在性查询 I / Path Existence Queries in a Graph I · Medium
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #632
# https://leetcode.cn/problems/path-existence-queries-in-a-graph-i/
# 分组、并查集
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3532.Path%20Existence%20Queries%20in%20a%20Graph%20I/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3532.%20Path%20Existence%20Queries%20in%20a%20Graph%20I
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

# 解法 1 · 分组
# $nums$ 已非降，边只连接差值不超过 $maxDiff$ 的点，故连通块是下标连续的若干段。 从左扫描，相邻差超过阈值则新开一组编号。查询 $(u,v)$ 只需比较两组号是否相同。 根据题目描述，同一个连通分量的节点编号，一定是连续的。因此，我们可以用一个数组 $g$ 来记录每个节点所在的连通分量编号，用一个变量 $cnt$ 来记录当前连通分量的编号。遍历 $nums$ 数组，如果当前节点和前一个节点的差值大于 $maxDiff$，则说明当前节点和前一个节点不在同一个连通分量中，我们就将 $cnt$ 加 1。然后，我们将当前节点的连通分量编号赋值为 $cnt$。 最后，对于每个查询 $(u, v)$，我们只需要判断 $g[u]$ 和 $g[v]$ 是否相等即可，如果相等，则说明 $u$ 和 $v$ 在同一个连通分量中，那么第 $i$ 个查询的答案就是 $true$，否则就是 $false$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是 nums 数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3532.Path%20Existence%20Queries%20in%20a%20Graph%20I/README.md
class SolutionV1:
    def pathExistenceQueries(
        self, n: int, nums: list[int], maxDiff: int, queries: list[list[int]]
    ) -> list[bool]:
        g = [0] * n
        cnt = 0
        for i in range(1, n):
            if nums[i] - nums[i - 1] > maxDiff:
                cnt += 1
            g[i] = cnt
        return [g[u] == g[v] for u, v in queries]

# 解法 2 · 并查集
# 先把关系映射到代表元，再对代表元做合并或比较。
# 时间 O(nlog^* n + q)，空间 O(n + q)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3532.%20Path%20Existence%20Queries%20in%20a%20Graph%20I
class UnionFindV2:
  def __init__(self, n: int):
    self.id = list(range(n))
    self.rank = [0] * n

  def unionByRank(self, u: int, v: int) -> None:
    i = self.find(u)
    j = self.find(v)
    if i == j:
      return
    if self.rank[i] < self.rank[j]:
      self.id[i] = j
    elif self.rank[i] > self.rank[j]:
      self.id[j] = i
    else:
      self.id[i] = j
      self.rank[j] += 1

  def find(self, u: int) -> int:
    if self.id[u] != u:
      self.id[u] = self.find(self.id[u])
    return self.id[u]


class SolutionV2:
  def pathExistenceQueries(
      self,
      n: int,
      nums: list[int],
      maxDiff: int,
      queries: list[list[int]]
  ) -> list[bool]:
    uf = UnionFindV2(n)

    for i in range(1, n):
      if abs(nums[i] - nums[i - 1]) <= maxDiff:
        uf.unionByRank(i, i - 1)

    return [uf.find(u) == uf.find(v)
            for u, v in queries]

Solution = SolutionV1



# 解法 3 · 前缀和
# 完整实现位于本题的 Python 文件。返回处 `return [prefix[i] == prefix[j] for i, j in queries]` 给出了这一版最终取值的位置。
# 时间 O(n + q)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/path-existence-queries-in-a-graph-i.cpp
# Time:  O(n + q)
# Space: O(n)

# prefix sum
class SolutionV3(object):
    def pathExistenceQueries(self, n, nums, maxDiff, queries):
        """
        :type n: int
        :type nums: List[int]
        :type maxDiff: int
        :type queries: List[List[int]]
        :rtype: List[bool]
        """
        prefix = [0]*n
        for i in range(n-1):
            prefix[i+1] = prefix[i]+int(nums[i+1]-nums[i] > maxDiff)
        return [prefix[i] == prefix[j] for i, j in queries]
