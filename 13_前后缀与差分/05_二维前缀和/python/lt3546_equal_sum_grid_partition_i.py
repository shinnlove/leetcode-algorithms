# LeetCode 3546 · 等和矩阵分割 I / Equal Sum Grid Partition I · Medium
# 配套笔记  ../LT_3546_前后缀与差分_等和矩阵分割_I.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,4],[2,3]]] → true
# 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
# 13_前后缀与差分 / 05_二维前缀和 · 全局 #1761
# https://leetcode.cn/problems/equal-sum-grid-partition-i/
# 枚举 + 前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3546.Equal%20Sum%20Grid%20Partition%20I/README.md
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

# 解法 1 · 枚举 + 前缀和
# 只能沿一条水平或垂直分割线把矩阵分成两块，且两块元素和相等。总和为奇数则不可能。 扫行前缀和，若某行之后恰好为总和一半且不是最后一行，则可横切；对列做同样检查。一遍累加即可，不必存完整前缀矩阵。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3546.Equal%20Sum%20Grid%20Partition%20I/README.md
class SolutionV1:
    def canPartitionGrid(self, grid: list[list[int]]) -> bool:
        s = sum(sum(row) for row in grid)
        if s % 2:
            return False
        pre = 0
        for i, row in enumerate(grid):
            # 样例 1 中的一步  pre=0, row=[1,4] → pre=5。
            pre += sum(row)
            if pre * 2 == s and i != len(grid) - 1:
                return True
        pre = 0
        for j, col in enumerate(zip(*grid)):
            pre += sum(col)
            if pre * 2 == s and j != len(grid[0]) - 1:
                return True
        return False

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3546.%20Equal%20Sum%20Grid%20Partition%20I
class SolutionV2:
  def canPartitionGrid(self, grid: list[list[int]]) -> bool:
    totalSum = sum(map(sum, grid))

    def canPartition(grid: list[list[int]]) -> bool:
      runningSum = 0
      for row in grid:
        runningSum += sum(row)
        if runningSum * 2 == totalSum:
          return True
      return False

    return canPartition(grid) or canPartition(zip(*grid))
