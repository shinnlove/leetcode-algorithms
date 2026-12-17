# LeetCode 1329 · 将矩阵按对角线排序 / Sort the Matrix Diagonally · Medium
# 配套笔记  ../LT_1329_矩阵与模拟_将矩阵按对角线排序.md
# 手算样例 1（参数列表 → 参考结果）  [[[3,3,1,1],[2,2,1,2],[1,1,1,2]]] → [[1,1,1,1],[1,2,2,2],[1,2,3,3]]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1931
# https://leetcode.cn/problems/sort-the-matrix-diagonally/
# 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1329.Sort%20the%20Matrix%20Diagonally/README.md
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

# 解法 1 · 排序
# 同一对角线上 $j-i$ 为常量。分别抽出每条对角线排序再写回即可。用 $m-i+j$ 把对角线映到非负下标，收集元素后逆序排序，再按原位置弹出，保证从左上到右下递增。
# 时间复杂度 O(mn log min(m, n))，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1329.Sort%20the%20Matrix%20Diagonally/README.md
class SolutionV1:
    def diagonalSort(self, mat: list[list[int]]) -> list[list[int]]:
        m, n = len(mat), len(mat[0])
        # 样例 1 中的一步  m=3, n=4 → g=[[],[],[],[],[],[],[]]。
        g = [[] for _ in range(m + n)]
        for i, row in enumerate(mat):
            for j, x in enumerate(row):
                g[m - i + j].append(x)
        for e in g:
            e.sort(reverse=True)
        for i in range(m):
            for j in range(n):
                mat[i][j] = g[m - i + j].pop()
        return mat

Solution = SolutionV1



# 解法 2 · 排序、哈希计数
# 时间 O(m * n * log(min(m, n))，空间 O(m * n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-the-matrix-diagonally.cpp
# Time:  O(m * n * log(min(m, n))
# Space: O(m * n)

import collections


class SolutionV2(object):
    def diagonalSort(self, mat):
        """
        :type mat: List[List[int]]
        :rtype: List[List[int]]
        """
        lookup = collections.defaultdict(list)
        for i in range(len(mat)):
            for j in range(len(mat[0])):
                lookup[i-j].append(mat[i][j])
        for v in lookup.values():
            # 直接重排 v 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            v.sort()
        for i in reversed(range(len(mat))):
            for j in reversed(range(len(mat[0]))):
                mat[i][j] = lookup[i-j].pop()
        return mat
