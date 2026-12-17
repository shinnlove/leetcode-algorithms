# LeetCode 296 · 最佳的碰头地点 / Best Meeting Point · Hard
# 配套笔记  ../LT_0296_排序与分治_最佳的碰头地点.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,0,0,0,1],[0,0,0,0,0],[0,0,1,0,0]]] → 6
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1051
# https://leetcode.cn/problems/best-meeting-point/
# 排序 + 中位数、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0296.Best%20Meeting%20Point/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/296.%20Best%20Meeting%20Point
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

# 解法 1 · 排序 + 中位数
# 曼哈顿距离可拆成横坐标差之和与纵坐标差之和。一维上到各点距离之和在中位数处最小。 收集所有 $1$ 的行号（已有序）与列号（再排序），取中位数为碰头点，再累加绝对差。 对于每一行，我们可以将所有的 $1$ 的下标排序，然后取中位数 $i$ 作为碰头地点的横坐标。 对于每一列，我们可以将所有的 $1$ 的下标排序，然后取中位数 $i$ 作为碰头地点的纵坐标。 最后，我们计算所有 $1$ 到碰头地点 $(i, j)$ 的曼哈顿距离之和即可。 相似题目： - 462. 最少移动次数使数组元素相等 II - 2448. 使数组相等的最小开销
# 时间复杂度 O(mn log(mn))。最多有 m× n 个 1，排序的时间复杂度为 log(m× n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0296.Best%20Meeting%20Point/README.md
class SolutionV1:
    def minTotalDistance(self, grid: list[list[int]]) -> int:
        def f(arr, x):
            return sum(abs(v - x) for v in arr)

        rows, cols = [], []
        for i, row in enumerate(grid):
            for j, v in enumerate(row):
                if v:
                    # 1. 样例 1 中的一步  i=0, rows=[] → rows=[0]。
                    rows.append(i)
                    cols.append(j)
        # 2. 直接重排 cols 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        cols.sort()
        i = rows[len(rows) >> 1]
        j = cols[len(cols) >> 1]
        return f(rows, i) + f(cols, j)

# 解法 2 · 逐项维护状态
# 时间 O(mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/296.%20Best%20Meeting%20Point
class SolutionV2:
  def minTotalDistance(self, grid: list[list[int]]) -> int:
    m = len(grid)
    n = len(grid[0])
    # i indices s.t. grid[i][j] == 1
    I = [i for i in range(m) for j in range(n) if grid[i][j]]
    # j indices s.t. grid[i][j] == 1
    J = [j for j in range(n) for i in range(m) if grid[i][j]]

    def minTotalDistance(grid: list[int]) -> int:
      summ = 0
      i = 0
      j = len(grid) - 1
      # 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
      while i < j:
        summ += grid[j] - grid[i]
        i += 1
        j -= 1
      return summ

    # sum(i - median(I)) + sum(j - median(J))
    return minTotalDistance(I) + minTotalDistance(J)

Solution = SolutionV1
