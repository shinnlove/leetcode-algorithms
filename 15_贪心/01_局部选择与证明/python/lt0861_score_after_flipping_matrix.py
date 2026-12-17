# LeetCode 861 · 翻转矩阵后的得分 / Score After Flipping Matrix · Medium
# 配套笔记  ../LT_0861_贪心_翻转矩阵后的得分.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,0,1,1],[1,0,1,0],[1,1,0,0]]] → 39
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1620
# https://leetcode.cn/problems/score-after-flipping-matrix/
# 贪心、Heuristic
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0861.Score%20After%20Flipping%20Matrix/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/861.%20Score%20After%20Flipping%20Matrix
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

# 解法 1 · 贪心
# 行列翻转任意次，最大化按二进制解读的矩阵得分。 $m,n≤ 20$，穷举行翻转可行但无必要：最高位必须尽量为 $1$，否则该行贡献减半。 先翻转使每行首列为 $1$。此后每列只比较 $1$ 的个数与 $0$ 的个数，取较多的一侧乘上该列权值。列翻转互不影响。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m, n 分别为矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0861.Score%20After%20Flipping%20Matrix/README.md
class SolutionV1:
    def matrixScore(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        for i in range(m):
            if grid[i][0] == 0:
                for j in range(n):
                    # 样例 1 中的一步  grid[0][0]=0, j=0 → grid[0][0]=1。
                    grid[i][j] ^= 1
        ans = 0
        for j in range(n):
            cnt = sum(grid[i][j] for i in range(m))
            ans += max(cnt, m - cnt) * (1 << (n - j - 1))
        return ans

# 解法 2 · Heuristic
# 时间 O(mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/861.%20Score%20After%20Flipping%20Matrix
class SolutionV2:
  def matrixScore(self, grid: list[list[int]]) -> int:
    # Flip the rows with a leading 0.
    for row in grid:
      if row[0] == 0:
        self._flip(row)

    # Flip the columns with 1s < 0s.
    for j, col in enumerate(list(zip(*grid))):
      if sum(col) * 2 < len(grid):
        self._flipCol(grid, j)

    # Add a binary number for each row.
    return sum(self._binary(row) for row in grid)

  def _flip(self, row: list[int]) -> None:
    for i in range(len(row)):
      row[i] ^= 1

  def _flipCol(self, grid: list[list[int]], j: int) -> None:
    for i in range(len(grid)):
      grid[i][j] ^= 1

  def _binary(self, row: list[int]) -> int:
    res = row[0]
    for j in range(1, len(row)):
      res = res * 2 + row[j]
    return res

Solution = SolutionV1



# 解法 3 · 省去位集合的实现
# 与首解相比，省去位集合。 完整实现位于本题的 Python 文件。返回处 `return result` 给出了这一版最终取值的位置。
# 时间 O(r * c)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/score-after-flipping-matrix.cpp
# Time:  O(r * c)
# Space: O(1)


class SolutionV3(object):
    def matrixScore(self, A):
        """
        :type A: List[List[int]]
        :rtype: int
        """
        R, C = len(A), len(A[0])
        result = 0
        for c in range(C):
            col = 0
            for r in range(R):
                col += A[r][c] ^ A[r][0]
            result += max(col, R-col) * 2**(C-1-c)
        return result

