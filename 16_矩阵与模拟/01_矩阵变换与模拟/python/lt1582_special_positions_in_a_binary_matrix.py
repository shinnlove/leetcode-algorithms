# LeetCode 1582 · 二进制矩阵中的特殊位置 / Special Positions in a Binary Matrix · Easy
# 配套笔记  ../LT_1582_矩阵与模拟_二进制矩阵中的特殊位置.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,0,0],[0,0,1],[1,0,0]]] → 1
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1299
# https://leetcode.cn/problems/special-positions-in-a-binary-matrix/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1582.Special%20Positions%20in%20a%20Binary%20Matrix/README.md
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

# 解法 1 · 计数
# 统计值为 $1$ 且其所在行、列再无其它 $1$ 的位置。对每个 $1$ 再扫整行整列会达到 $O(mn(m+n))$，矩阵较大时偏慢。 先用两个数组记下每行、每列的 $1$ 的个数，再扫一遍：格子为 $1$ 且对应行列计数都为 $1$ 时计入答案。
# 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别是矩阵 mat 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1582.Special%20Positions%20in%20a%20Binary%20Matrix/README.md
class SolutionV1:
    def numSpecial(self, mat: list[list[int]]) -> int:
        # 样例 1 中的一步  mat=[[1,0,0],[0,0,1],[1,0,0]] → rows=[0,0,0]。
        rows = [0] * len(mat)
        cols = [0] * len(mat[0])
        for i, row in enumerate(mat):
            for j, x in enumerate(row):
                rows[i] += x
                cols[j] += x
        ans = 0
        for i, row in enumerate(mat):
            for j, x in enumerate(row):
                ans += x == 1 and rows[i] == 1 and cols[j] == 1
        return ans

Solution = SolutionV1
