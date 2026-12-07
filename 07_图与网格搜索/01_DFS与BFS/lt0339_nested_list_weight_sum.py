# LeetCode 339 · 嵌套列表加权和 / Nested List Weight Sum · Medium
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #519
# https://leetcode.cn/problems/nested-list-weight-sum/
# 广度优先搜索
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/339.%20Nested%20List%20Weight%20Sum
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

# 解法 1 · 广度优先搜索
# 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/339.%20Nested%20List%20Weight%20Sum
class SolutionV1:
  def depthSum(self, nestedList: list[NestedInteger]) -> int:
    ans = 0

    def dfs(nestedList: list[NestedInteger], depth: int) -> None:
      nonlocal ans
      for ni in nestedList:
        if ni.isInteger():
          ans += ni.getInteger() * depth
        else:
          dfs(ni.getList(), depth + 1)

    dfs(nestedList, 1)
    return ans

Solution = SolutionV1



# 解法 2 · 深度优先搜索
# 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
# 时间 O(n)，空间 O(h)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/339.%20Nested%20List%20Weight%20Sum
class SolutionV2:
  def depthSum(self, nestedList: list[NestedInteger]) -> int:
    ans = 0
    depth = 0
    q = collections.deque()

    def addIntegers(nestedList: list[NestedInteger]) -> None:
      for ni in nestedList:
        q.append(ni)

    addIntegers(nestedList)

    while q:
      depth += 1
      for _ in range(len(q)):
        # 从队首取出待扩展状态；新发现的状态从队尾加入。
        ni = q.popleft()
        if ni.isInteger():
          ans += ni.getInteger() * depth
        else:
          addIntegers(ni.getList())

    return ans

# 解法 3 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return depthSumHelper(nestedList, 1)` 给出了这一版最终取值的位置。
# 时间 O(n)，辅助 O(h)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/nested-list-weight-sum.cpp
# Time:  O(n)
# Space: O(h)

class SolutionV3(object):
    def depthSum(self, nestedList):
        """
        :type nestedList: List[NestedInteger]
        :rtype: int
        """
        def depthSumHelper(nestedList, depth):
            res = 0
            for l in nestedList:
                if l.isInteger():
                    res += l.getInteger() * depth
                else:
                    res += depthSumHelper(l.getList(), depth + 1)
            return res
        return depthSumHelper(nestedList, 1)

