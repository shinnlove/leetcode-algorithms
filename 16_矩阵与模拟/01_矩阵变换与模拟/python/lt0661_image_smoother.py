# LeetCode 661 · 图片平滑器 / Image Smoother · Easy
# 配套笔记  ../LT_0661_矩阵与模拟_图片平滑器.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1,1],[1,0,1],[1,1,1]]] → [[0,0,0],[0,0,0],[0,0,0]]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #897
# https://leetcode.cn/problems/image-smoother/
# 直接遍历、Bit Mask
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0661.Image%20Smoother/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/image-smoother.md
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

# 解法 1 · 直接遍历
# 每个格子变成自身与周围至多 $8$ 邻的平均值（向下取整）。图像最大 $200× 200$，直接按格计算即可。 对 $(i,j)$ 枚举 $[i-1,i+1]×[j-1,j+1]$ 中越界的跳过，累加和与个数后整除写入新图，避免原地覆盖影响邻居。 我们创建一个大小为 $m × n$ 的二维数组 $ans$，其中 $ans[i][j]$ 表示图像中第 $i$ 行第 $j$ 列的单元格的平滑值。 对于 $ans[i][j]$，我们遍历 $img$ 中第 $i$ 行第 $j$ 列的单元格及其周围的 $8$ 个单元格，计算它们的和 $s$ 以及个数 $cnt$，然后计算平均值 $s / cnt$ 并将其存入 $ans[i][j]$ 中。 遍历结束后，我们返回 $ans$ 即可。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是 img 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0661.Image%20Smoother/README.md
class SolutionV1:
    def imageSmoother(self, img: list[list[int]]) -> list[list[int]]:
        m, n = len(img), len(img[0])
        # 1. 样例 1 中的一步  n=3, m=3 → ans=[[0,0,0],[0,0,0],[0,0,0]]。
        ans = [[0] * n for _ in range(m)]
        for i in range(m):
            for j in range(n):
                s = cnt = 0
                for x in range(i - 1, i + 2):
                    for y in range(j - 1, j + 2):
                        if 0 <= x < m and 0 <= y < n:
                            # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                            cnt += 1
                            s += img[x][y]
                ans[i][j] = s // cnt
        return ans

# 解法 2 · Bit Mask
# This approach is similar to the previous one but uses bit manipulation instead of multiplication and division. We use XOR and bit shifting to store the new average in the upper 8 bits. The original value occupies the lower 8 bits (since values are 0 to 255). This is slightly more efficient as bit operations are faster than arithmetic operations.
# 时间: O(n * m) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/image-smoother.md
class SolutionV2:
    def imageSmoother(self, img: List[List[int]]) -> List[List[int]]:
        ROWS, COLS = len(img), len(img[0])

        for r in range(ROWS):
            for c in range(COLS):
                total, cnt = 0, 0
                for i in range(r - 1, r + 2):
                    for j in range(c - 1, c + 2):
                        if i < 0 or i == ROWS or j < 0 or j == COLS:
                            continue
                        total += img[i][j] % 256
                        # 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        cnt += 1
                img[r][c] ^= ((total // cnt) << 8)

        for r in range(ROWS):
            for c in range(COLS):
                img[r][c] >>= 8
        return img

Solution = SolutionV1



# 解法 3 · 递归调用实现
# 时间 O(m * n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/image-smoother.cpp
# Time:  O(m * n)
# Space: O(1)

class SolutionV3(object):
    def imageSmoother(self, M):
        """
        :type M: List[List[int]]
        :rtype: List[List[int]]
        """
        def getGray(M, i, j):
            total, count = 0, 0.0
            for r in range(-1, 2):
                for c in range(-1, 2):
                    ii, jj = i + r, j + c
                    if 0 <= ii < len(M) and 0 <= jj < len(M[0]):
                        # 本轮对 total 的贡献是 M[ii][jj]。手推时保留累加前后的两个值，检查是否多算了一次。
                        total += M[ii][jj]
                        count += 1.0
            return int(total / count)

        result = [[0 for _ in range(len(M[0]))] for _ in range(len(M))]
        for i in range(len(M)):
            for j in range(len(M[0])):
                result[i][j] = getGray(M, i, j)
        return result

