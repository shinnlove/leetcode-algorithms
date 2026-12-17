# LeetCode 3754 · 连接非零数字并乘以其数字和 I / Concatenate Non-Zero Digits and Multiply by Sum I · Easy
# 配套笔记  ../LT_3754_数学与数论_连接非零数字并乘以其数字和_I.md
# 手算样例 1（参数列表 → 参考结果）  [10203004] → 12340
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #976
# https://leetcode.cn/problems/concatenate-non-zero-digits-and-multiply-by-sum-i/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3754.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20I/README.md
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
# $n$ 的位数很少，按定义去掉零再求和即可。从低位取数字，非零位同时累加到 $x$ 与数位和 $s$，最后返回 $x· s$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3754.Concatenate%20Non-Zero%20Digits%20and%20Multiply%20by%20Sum%20I/README.md
class SolutionV1:
    def sumAndMultiply(self, n: int) -> int:
        p = 1
        x = s = 0
        while n:
            n, v = divmod(n, 10)
            if v:
                # 1. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                s += v
                x += p * v
                # 2. 样例 1 中的一步  p=1 → p=10。
                p *= 10
        return x * s

Solution = SolutionV1



# 解法 2 · 数学
# 时间 O(logn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/concatenate-non-zero-digits-and-multiply-by-sum-i.cpp
# Time:  O(logn)
# Space: O(1)

# math
class SolutionV2(object):
    def sumAndMultiply(self, n):
        """
        :type n: int
        :rtype: int
        """
        def reverse(n):
            result = 0
            while n:
                n, r = divmod(n, 10)
                # 1. result 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                result = result*10+r
            return result

        total = x = 0
        while n:
            n, r = divmod(n, 10)
            # 2. 本轮对 total 的贡献是 r。手推时保留累加前后的两个值，检查是否多算了一次。
            total += r
            if r:
                # 3. x 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                x = x*10+r
        return reverse(x)*total
