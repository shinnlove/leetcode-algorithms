# LeetCode 2022 · 将一维数组转变成二维数组 / Convert 1D Array Into 2D Array · Easy
# 配套笔记  ../LT_2022_矩阵与模拟_将一维数组转变成二维数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],2,2] → [[1,2],[3,4]]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1762
# https://leetcode.cn/problems/convert-1d-array-into-2d-array/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2022.Convert%201D%20Array%20Into%202D%20Array/README.md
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
# 能否整形仅取决于 $m n$ 是否等于原长度。长度至多 $5 × 10^4$，按行切分即可。 不满足则返回空数组；否则步长 $n$ 切片得到各行。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为二维数组的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2022.Convert%201D%20Array%20Into%202D%20Array/README.md
class SolutionV1:
    def construct2DArray(self, original: list[int], m: int, n: int) -> list[list[int]]:
        if m * n != len(original):
            return []
        return [original[i : i + n] for i in range(0, m * n, n)]

Solution = SolutionV1
