# LeetCode 3622 · 判断整除性 / Check Divisibility by Digit Sum and Product · Easy
# 配套笔记  ../LT_3622_数学与数论_判断整除性.md
# 手算样例 1（参数列表 → 参考结果）  [99] → true
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1116
# https://leetcode.cn/problems/check-divisibility-by-digit-sum-and-product/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3622.Check%20Divisibility%20by%20Digit%20Sum%20and%20Product/README.md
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
# $n≤ 10^6$，取出各位数字后求和与求积即可。用 $divmod$ 从低位剥离，避免转成字符串。 积的初值须为 $1$ 而非 $0$。判断 $n$ 是否整除 $s+p$。位数为 $O(log n)$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为整数 n 的值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3622.Check%20Divisibility%20by%20Digit%20Sum%20and%20Product/README.md
class SolutionV1:
    def checkDivisibility(self, n: int) -> bool:
        s, p = 0, 1
        # 1. 样例 1 中的一步  n=99 → x=99。
        x = n
        while x:
            x, v = divmod(x, 10)
            # 2. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v
            p *= v
        return n % (s + p) == 0

Solution = SolutionV1
