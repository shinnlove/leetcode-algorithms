# LeetCode 2544 · 交替数字和 / Alternating Digit Sum · Easy
# 配套笔记  ../LT_2544_数学与数论_交替数字和.md
# 手算样例 1（参数列表 → 参考结果）  [521] → 4
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1531
# https://leetcode.cn/problems/alternating-digit-sum/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2544.Alternating%20Digit%20Sum/README.md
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
# 从最高位起正负交替求和。位数很少，转成十进制字符串后按下标奇偶加权即可。
# 时间复杂度 O(log n)，空间复杂度 O(log n)。其中 n 为给定数字。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2544.Alternating%20Digit%20Sum/README.md
class SolutionV1:
    def alternateDigitSum(self, n: int) -> int:
        return sum((-1) ** i * int(x) for i, x in enumerate(str(n)))

Solution = SolutionV1
