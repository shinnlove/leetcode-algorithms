# LeetCode 1037 · 有效的回旋镖 / Valid Boomerang · Easy
# 20_数学与数论 / 02_几何 · 全局 #1914
# https://leetcode.cn/problems/valid-boomerang/
# 斜率比较
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1037.Valid%20Boomerang/README.md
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

# 解法 1 · 斜率比较
# 三点构成回旋镖当且仅当互不重合且不共线。斜率相减会遇到竖直边与浮点误差。 两段斜率不等写成叉积 $(y_2-y_1)(x_3-x_2)\neq(y_3-y_2)(x_2-x_1)$，竖直边与重合点都包含在该式中。 对三个坐标做一次乘法比较即可。
# 时间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1037.Valid%20Boomerang/README.md
class SolutionV1:
    def isBoomerang(self, points: list[list[int]]) -> bool:
        (x1, y1), (x2, y2), (x3, y3) = points
        return (y2 - y1) * (x3 - x2) != (y3 - y2) * (x2 - x1)

Solution = SolutionV1
