# LeetCode 2946 · 循环移位后的矩阵相似检查 / Matrix Similarity After Cyclic Shifts · Easy
# 配套笔记  ../LT_2946_矩阵与模拟_循环移位后的矩阵相似检查.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]],4] → false
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1306
# https://leetcode.cn/problems/matrix-similarity-after-cyclic-shifts/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2946.Matrix%20Similarity%20After%20Cyclic%20Shifts/README.md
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

# 解法 1 · 模拟
# 奇数行右移 $k$、偶数行左移 $k$ 后须与原矩阵相同。 $k$ 可先对列数取模，但直接比较「移位后应对齐的格子」不必真的旋转。 对每个 $(i,j)$，奇数行看 $mat[i][(j+k)\bmod n]$，偶数行看 $mat[i][(j-k+n)\bmod n]$，有一处不等即否。矩阵不超过 $25 × 25$。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2946.Matrix%20Similarity%20After%20Cyclic%20Shifts/README.md
class SolutionV1:
    def areSimilar(self, mat: list[list[int]], k: int) -> bool:
        # 样例 1 中的一步  mat[0]=[1,2,3] → n=3。
        n = len(mat[0])
        for i, row in enumerate(mat):
            for j, x in enumerate(row):
                if i % 2 == 1 and x != mat[i][(j + k) % n]:
                    return False
                if i % 2 == 0 and x != mat[i][(j - k + n) % n]:
                    return False
        return True

Solution = SolutionV1
