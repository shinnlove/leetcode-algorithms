# LeetCode 2536 · 子矩阵元素加 1 / Increment Submatrices by One · Medium
# 配套笔记  ../LT_2536_前后缀与差分_子矩阵元素加_1.md
# 手算样例 1（参数列表 → 参考结果）  [3,[[1,1,2,2],[0,0,1,1]]] → [[1,1,0],[1,2,1],[0,1,1]]
# 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
# 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1471
# https://leetcode.cn/problems/increment-submatrices-by-one/
# 二维差分
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2536.Increment%20Submatrices%20by%20One/README.md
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

# 解法 1 · 二维差分
# 要对若干子矩阵统一加一。若对每个查询遍历矩形内部， $q$ 与 $n$ 达 $500$ 时偏慢。 二维差分把一次矩形加一变成四个角上的 $O(1)$ 修改：左上 $+1$，右下外侧对角 $+1$，另外两角 $-1$。全部查询处理完后再做二维前缀和还原矩阵。
# 时间复杂度 O(m + n^2)，空间复杂度 O(1)。其中 m 和 n 分别是 queries 的长度和给定的 n。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2536.Increment%20Submatrices%20by%20One/README.md
class SolutionV1:
    def rangeAddQueries(self, n: int, queries: list[list[int]]) -> list[list[int]]:
        # 1. 样例 1 中的一步  n=3 → mat=[[0,0,0],[0,0,0],[0,0,0]]。
        mat = [[0] * n for _ in range(n)]
        for x1, y1, x2, y2 in queries:
            # 2. mat 以 x1][y1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            mat[x1][y1] += 1
            if x2 + 1 < n:
                # 3. mat 以 x2 + 1][y1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                mat[x2 + 1][y1] -= 1
            if y2 + 1 < n:
                # 4. mat 以 x1][y2 + 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                mat[x1][y2 + 1] -= 1
            if x2 + 1 < n and y2 + 1 < n:
                mat[x2 + 1][y2 + 1] += 1

        for i in range(n):
            for j in range(n):
                if i:
                    mat[i][j] += mat[i - 1][j]
                if j:
                    mat[i][j] += mat[i][j - 1]
                if i and j:
                    mat[i][j] -= mat[i - 1][j - 1]
        return mat

Solution = SolutionV1
