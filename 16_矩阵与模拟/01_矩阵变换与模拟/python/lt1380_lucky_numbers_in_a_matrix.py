# LeetCode 1380 · 矩阵中的幸运数 / Lucky Numbers in a Matrix · Easy
# 配套笔记  ../LT_1380_矩阵与模拟_矩阵中的幸运数.md
# 手算样例 1（参数列表 → 参考结果）  [[[3,7,8],[9,11,13],[15,16,17]]] → [15]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1648
# https://leetcode.cn/problems/lucky-numbers-in-a-matrix/
# 维护行最小值和列最大值
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1380.Lucky%20Numbers%20in%20a%20Matrix/README.md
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

# 解法 1 · 维护行最小值和列最大值
# 幸运数是所在行之最小、所在列之最大。元素互异，故行最小集合与列最大集合的交集即为全部幸运数。先求出每行最小值、每列最大值，再取交。
# 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1380.Lucky%20Numbers%20in%20a%20Matrix/README.md
class SolutionV1:
    def luckyNumbers(self, matrix: list[list[int]]) -> list[int]:
        rows = {min(row) for row in matrix}
        cols = {max(col) for col in zip(*matrix)}
        return list(rows & cols)

Solution = SolutionV1



# 解法 2 · 哈希集合
# 时间 O(m * n)，空间 O(m + n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lucky-numbers-in-a-matrix.cpp
import itertools
class SolutionV2(object):
    def luckyNumbers (self, matrix):
        """
        :type matrix: List[List[int]]
        :rtype: List[int]
        """
        return list(set(map(min, matrix)) &
                    set(map(max, zip(*matrix))))
 
