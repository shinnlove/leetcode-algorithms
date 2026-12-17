# LeetCode 48 · 旋转图像 / Rotate Image · Medium
# 配套笔记  ../LT_0048_矩阵与模拟_旋转图像.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → [[7,4,1],[8,5,2],[9,6,3]]
# 自测  旧坐标 (i,j) 应去往 (j,n−1−i)。先追踪四个角，可排除把顺时针写成逆时针的错误。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #30
# https://leetcode.cn/problems/rotate-image/
# 原地翻转、同心层内四点轮换、复制快照后按坐标旋转回写
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0048.Rotate%20Image/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/48.%20Rotate%20Image
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 原地翻转
# 顺时针旋转 $90^\circ$ 的映射是 $matrix[i][j] \to matrix[j][n-1-i]$。若新开矩阵按此赋值，时间和空间都是 $O(n^2)$。 $n ≤ 20$ 时额外空间足够，但题目要求原地修改。 该映射可拆成两个可原地完成的操作：先上下翻转，再沿主对角线翻转（转置）。 $(i, j)$ 先到 $(n-1-i, j)$，再转到 $(j, n-1-i)$，恰好是目标位置。两次交换即可，额外空间 $O(1)$。 根据题目要求，我们实际上需要将 $matrix[i][j]$ 旋转至 $matrix[j][n - i - 1]$。 我们可以先对矩阵进行上下翻转，即 $matrix[i][j]$ 和 $matrix[n - i - 1][j]$ 进行交换，然后再对矩阵进行主对角线翻转，即 $matrix[i][j]$ 和 $matrix[j][i]$ 进行交换。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩阵的边长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0048.Rotate%20Image/README.md
class SolutionV1:
    def rotate(self, matrix: list[list[int]]) -> None:
        n = len(matrix)
        for i in range(n >> 1):
            for j in range(n):
                matrix[i][j], matrix[n - i - 1][j] = matrix[n - i - 1][j], matrix[i][j]
        for i in range(n):
            for j in range(i):
                matrix[i][j], matrix[j][i] = matrix[j][i], matrix[i][j]

# 解法 2 · 同心层内四点轮换
# 一层一层缩小正方形，对该层每个偏移同时考虑上、左、下、右四个位置。先暂存顶边元素，再依次补位，最后写到右边。
# 时间 O(n^2)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/48.%20Rotate%20Image
class SolutionV2:
  def rotate(self, matrix: list[list[int]]) -> None:
    for mn in range(len(matrix) // 2):
      mx = len(matrix) - mn - 1
      for i in range(mn, mx):
        offset = i - mn
        top = matrix[mn][i]
        matrix[mn][i] = matrix[mx - offset][mn]
        matrix[mx - offset][mn] = matrix[mx][mx - offset]
        matrix[mx][mx - offset] = matrix[i][mx]
        matrix[i][mx] = top

# 解法 3 · 复制快照后按坐标旋转回写
# 原坐标 (r,c) 顺时针旋转后位于 (c,n−1−r)。读取旧矩阵，写入原对象；额外空间避免覆盖仍需读取的位置。
# 时间 O(n²)，辅助 O(n²)。
# 本版依据题面独立实现
class SolutionV3:
    def rotate(self, matrix):
        old = [row[:] for row in matrix]
        n = len(old)
        for r in range(n):
            for c in range(n):
                matrix[c][n - 1 - r] = old[r][c]

Solution = SolutionV1
