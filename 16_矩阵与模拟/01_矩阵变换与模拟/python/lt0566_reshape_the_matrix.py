# LeetCode 566 · 重塑矩阵 / Reshape the Matrix · Easy
# 配套笔记  ../LT_0566_矩阵与模拟_重塑矩阵.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]],1,4] → [[1,2,3,4]]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #596
# https://leetcode.cn/problems/reshape-the-matrix/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0566.Reshape%20the%20Matrix/README.md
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
# 重塑只是按行优先把元素重新切成 $r × c$。元素总数对不上则无法重塑，返回原矩阵。 二维下标与一维序号一一对应：新位置 $i$ 来自原矩阵的 $i//n,\ i\% n$，写入 $i//c,\ i\% c$。一次线性搬运即可。 我们先获取原矩阵的行数和列数，分别记为 $m$ 和 $n$。如果 $m × n \neq r × c$，则无法重塑矩阵，直接返回原矩阵。 否则，我们创建一个新矩阵，新矩阵的行数为 $r$，列数为 $c$。我们从原矩阵的第一个元素开始，按照行优先的顺序遍历原矩阵的所有元素，将遍历到的元素按顺序放入新矩阵中。 遍历完原矩阵的所有元素后，我们即可得到答案。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是原矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0566.Reshape%20the%20Matrix/README.md
class SolutionV1:
    def matrixReshape(self, mat: list[list[int]], r: int, c: int) -> list[list[int]]:
        m, n = len(mat), len(mat[0])
        if m * n != r * c:
            return mat
        # 样例 1 中的一步  c=4, r=1 → ans=[[0,0,0,0]]。
        ans = [[0] * c for _ in range(r)]
        for i in range(m * n):
            ans[i // c][i % c] = mat[i // n][i % n]
        return ans

Solution = SolutionV1
