# LeetCode 302 · 包含全部黑色像素的最小矩形 / Smallest Rectangle Enclosing Black Pixels · Hard
# 配套笔记  ../LT_0302_二分查找_包含全部黑色像素的最小矩形.md
# 手算样例 1（参数列表 → 参考结果）  [[["0","0","1","0"],["0","1","1","0"],["0","1","0","0"]],0,2] → 6
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1882
# https://leetcode.cn/problems/smallest-rectangle-enclosing-black-pixels/
# 题解实现、广度优先搜索、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0302.Smallest%20Rectangle%20Enclosing%20Black%20Pixels/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/302.%20Smallest%20Rectangle%20Enclosing%20Black%20Pixels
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

# 解法 1 · 二分查找与位运算
# 黑色像素构成一个轴对齐矩形，求包围它的最小面积。从给定黑点出发四向搜索或整图扫描均可，但 $m,n$ 较大时线性扫遍所有格子偏慢。 注意到，某一行（列）是否含黑像素关于行号（列号）呈「先无后有」或「先有后无」的单调性，且已知一点 $(x,y)$ 必在矩形内。为此对上、下、左、右四条边界分别二分：判断中位行/列是否出现 `'1'`，即可把边界收到 $O((m+n) log(mn))$ 量级，面积为高乘宽。
# 行列各做二分，每次扫描正交方向。时间 O(m log(n+1)+n log(m+1))，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0302.Smallest%20Rectangle%20Enclosing%20Black%20Pixels/README.md
class SolutionV1:
    def minArea(self, image: list[list[str]], x: int, y: int) -> int:
        m, n = len(image), len(image[0])
        left, right = 0, x
        while left < right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right) >> 1
            c = 0
            while c < n and image[mid][c] == '0':
                c += 1
            if c < n:
                # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid
            else:
                # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1
        u = left
        left, right = x, m - 1
        while left < right:
            mid = (left + right + 1) >> 1
            c = 0
            while c < n and image[mid][c] == '0':
                c += 1
            if c < n:
                left = mid
            else:
                right = mid - 1
        # 4. 样例 1 中的一步  left=2 → d=2。
        d = left
        left, right = 0, y
        while left < right:
            mid = (left + right) >> 1
            r = 0
            while r < m and image[r][mid] == '0':
                r += 1
            if r < m:
                right = mid
            else:
                left = mid + 1
        l = left
        left, right = y, n - 1
        while left < right:
            mid = (left + right + 1) >> 1
            r = 0
            while r < m and image[r][mid] == '0':
                r += 1
            if r < m:
                left = mid
            else:
                right = mid - 1
        r = left
        return (d - u + 1) * (r - l + 1)

# 解法 2 · 广度优先搜索
# 时间 O(mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/302.%20Smallest%20Rectangle%20Enclosing%20Black%20Pixels
class SolutionV2:
  def minArea(self, image: list[list[str]], x: int, y: int) -> int:
    def firstAnyOne(l: int, r: int, allZeros: Callable[[int], bool]) -> int:
      while l < r:
        m = (l + r) // 2
        if allZeros(m):
          # 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
          l = m + 1
        else:
          r = m
      return l

    def firstAllZeros(l: int, r: int, allZeros: Callable[[int], bool]) -> int:
      while l < r:
        m = (l + r) // 2
        if allZeros(m):
          r = m
        else:
          l = m + 1
      return l

    def colAllZeros(colIndex: int) -> bool:
      return all(pixel == '0' for pixel in list(zip(*image))[colIndex])

    def rowAllZeros(rowIndex: int) -> bool:
      return all(pixel == '0' for pixel in image[rowIndex])

    x1 = firstAnyOne(0, x, rowAllZeros)
    x2 = firstAllZeros(x + 1, len(image), rowAllZeros)
    y1 = firstAnyOne(0, y, colAllZeros)
    y2 = firstAllZeros(y + 1, len(image[0]), colAllZeros)
    return (x2 - x1) * (y2 - y1)

# 解法 3 · 二分查找
# 时间 O(mlog n + nlog m)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/302.%20Smallest%20Rectangle%20Enclosing%20Black%20Pixels
class SolutionV3:
  def minArea(self, image: list[list[str]], x: int, y: int) -> int:
    DIRS = ((0, 1), (1, 0), (0, -1), (-1, 0))
    m = len(image)
    n = len(image[0])
    topLeft = [x, y]
    bottomRight = [x, y]
    q = collections.deque([(x, y)])
    image[x][y] = '2'  # Mark as visited.

    while q:
      i, j = q.popleft()
      for dx, dy in DIRS:
        r = i + dx
        c = j + dy
        if r < 0 or r == m or c < 0 or c == n:
          continue
        if image[r][c] != '1':
          continue
        topLeft[0] = min(topLeft[0], r)
        topLeft[1] = min(topLeft[1], c)
        bottomRight[0] = max(bottomRight[0], r)
        bottomRight[1] = max(bottomRight[1], c)
        q.append((r, c))
        image[r][c] = '2'

    width = bottomRight[1] - topLeft[1] + 1
    height = bottomRight[0] - topLeft[0] + 1
    return width * height

Solution = SolutionV1
