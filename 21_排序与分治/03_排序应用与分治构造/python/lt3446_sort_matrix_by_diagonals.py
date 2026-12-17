# LeetCode 3446 · 按对角线进行矩阵排序 / Sort Matrix by Diagonals · Medium
# 配套笔记  ../LT_3446_排序与分治_按对角线进行矩阵排序.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,7,3],[9,8,2],[4,5,6]]] → [[8,2,3],[9,6,7],[4,5,1]]
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1027
# https://leetcode.cn/problems/sort-matrix-by-diagonals/
# 模拟 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3446.Sort%20Matrix%20by%20Diagonals/README.md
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

# 解法 1 · 模拟 + 排序
# $n≤ 10$，每条对角线独立排序。左下（含主对角）要非增，右上要非减。 把对角元素收集、排序再写回即可，无需更复杂的数据结构。 对左下从主对角以下逐条取出，排序后从大到小写回；右上对称处理。主对角已在第一重循环覆盖。 我们可以按照题目描述的要求，模拟对角线的排序过程。 我们首先对左下角三角形的对角线进行排序，然后对右上角三角形的对角线进行排序。最后返回排序后的矩阵即可。
# 时间复杂度 O(n^2 log n)，空间复杂度 O(n)。其中 n 是矩阵的大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3446.Sort%20Matrix%20by%20Diagonals/README.md
class SolutionV1:
    def sortMatrix(self, grid: list[list[int]]) -> list[list[int]]:
        n = len(grid)
        for k in range(n - 2, -1, -1):
            i, j = k, 0
            t = []
            while i < n and j < n:
                t.append(grid[i][j])
                i += 1
                j += 1
            # 直接重排 t 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            t.sort()
            i, j = k, 0
            while i < n and j < n:
                grid[i][j] = t.pop()
                i += 1
                j += 1
        for k in range(n - 2, 0, -1):
            i, j = k, n - 1
            t = []
            while i >= 0 and j >= 0:
                t.append(grid[i][j])
                i -= 1
                j -= 1
            t.sort()
            i, j = k, n - 1
            while i >= 0 and j >= 0:
                grid[i][j] = t.pop()
                i -= 1
                j -= 1
        return grid

Solution = SolutionV1



# 解法 2 · 排序、哈希计数
# 时间 O(n^2)，空间 O(n^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3446.%20Sort%20Matrix%20by%20Diagonals
class SolutionV2:
  def sortMatrix(self, grid: list[list[int]]) -> list[list[int]]:
    n = len(grid)
    ans = [[0] * n for _ in range(n)]
    diag = collections.defaultdict(list)

    for i, row in enumerate(grid):
      for j, num in enumerate(row):
        diag[i - j].append(num)

    for key in diag:
      diag[key].sort(reverse=key < 0)

    for i in range(n):
      for j in range(n):
        ans[i][j] = diag[i - j].pop()

    return ans
