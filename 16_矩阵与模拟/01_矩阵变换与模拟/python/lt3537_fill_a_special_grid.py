# LeetCode 3537 · 填充特殊网格 / Fill a Special Grid · Medium
# 配套笔记  ../LT_3537_矩阵与模拟_填充特殊网格.md
# 手算样例 1（参数列表 → 参考结果）  [0] → [[0]]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1940
# https://leetcode.cn/problems/fill-a-special-grid/
# 递归分治、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3537.Fill%20a%20Special%20Grid/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3537.%20Fill%20a%20Special%20Grid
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

# 解法 1 · 递归分治
# 以 dfs(x, y, k // 2) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 特殊网格要求四个象限的取值范围满足右上 $<$ 右下 $<$ 左下 $<$ 左上，且每个象限自身也是特殊网格。直接按行填写难以同时满足局部与全局次序。 对边长为 $k$ 的子网格，按「右上 → 右下 → 左下 → 左上」递归填入连续整数；当 $k=1$ 时写入当前值。从右上角 $(0, 2^n-1)$ 启动即可。
# 时间复杂度 O(4^n)，空间复杂度 O(4^n)。其中 n 是输入参数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3537.Fill%20a%20Special%20Grid/README.md
class SolutionV1:
    def specialGrid(self, n: int) -> list[list[int]]:
        def dfs(x: int, y: int, k: int):
            if k == 1:
                nonlocal val
                ans[x][y] = val
                val += 1
                return

            dfs(x, y, k // 2)
            dfs(x + k // 2, y, k // 2)
            dfs(x + k // 2, y - k // 2, k // 2)
            dfs(x, y - k // 2, k // 2)

        # 样例 1 中的一步  n=0 → m=1。
        m = 1 << n
        ans = [[0] * m for _ in range(m)]
        val = 0
        dfs(0, m - 1, m)
        return ans

# 解法 2 · 位运算
# 时间 O(2^n · 2^n)，空间 O(2^n · 2^n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3537.%20Fill%20a%20Special%20Grid
class SolutionV2:
  def specialGrid(self, n: int) -> list[list[int]]:
    sz = 1 << n
    grid = [[0] * sz for _ in range(sz)]
    count = 0

    def fill(x1: int, x2: int, y1: int, y2: int) -> None:
      nonlocal count
      if x2 - x1 == 1:
        grid[x1][y1] = count
        # 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
        count += 1
        return
      midRow = (x1 + x2) // 2
      midCol = (y1 + y2) // 2
      fill(x1, midRow, midCol, y2)
      fill(midRow, x2, midCol, y2)
      fill(midRow, x2, y1, midCol)
      fill(x1, midRow, y1, midCol)

    fill(0, sz, 0, sz)
    return grid

Solution = SolutionV1
