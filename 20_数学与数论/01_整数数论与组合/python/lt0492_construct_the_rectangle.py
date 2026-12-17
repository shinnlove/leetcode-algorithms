# LeetCode 492 · 构造矩形 / Construct the Rectangle · Easy
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1520
# https://leetcode.cn/problems/construct-the-rectangle/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0492.Construct%20the%20Rectangle/README.md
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

# 解法 1 · 逐项维护状态
# 面积固定，要求 $L≥ W$ 且 $L-W$ 最小，即尽量接近正方形。从 $1$ 扫到 $area$ 找因子偏慢。 从 $W=⌊\sqrt{area}⌋$ 向下找能整除的 $W$，则 $L=area/W$ 自动不小于 $W$，差值最小。 从平方根向下保证第一组因子就是最接近的一对。
# 从整数平方根向下找因数，最坏 O(√n)，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0492.Construct%20the%20Rectangle/README.md
class SolutionV1:
    def constructRectangle(self, area: int) -> list[int]:
        w = int(sqrt(area))
        while area % w != 0:
            w -= 1
        return [area // w, w]

Solution = SolutionV1
