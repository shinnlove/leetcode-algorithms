# LeetCode 1281 · 整数的各位积和之差 / Subtract the Product and Sum of Digits of an Integer · Easy
# 配套笔记  ../LT_1281_数学与数论_整数的各位积和之差.md
# 手算样例 1（参数列表 → 参考结果）  [234] → 15
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #969
# https://leetcode.cn/problems/subtract-the-product-and-sum-of-digits-of-an-integer/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1281.Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer/README.md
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
# $n ≤ 10^5$，逐位取模即可同时累乘与累加，最后相减。不必转成字符串。循环次数为位数。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是题目给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1281.Subtract%20the%20Product%20and%20Sum%20of%20Digits%20of%20an%20Integer/README.md
class SolutionV1:
    def subtractProductAndSum(self, n: int) -> int:
        x, y = 1, 0
        while n:
            # 样例 1 中的一步  n=234 → n=23, v=4。
            n, v = divmod(n, 10)
            x *= v
            y += v
        return x - y

Solution = SolutionV1
