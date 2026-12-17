# LeetCode 3370 · 仅含置位位的最小整数 / Smallest Number With All Set Bits · Easy
# 配套笔记  ../LT_3370_位运算_仅含置位位的最小整数.md
# 手算样例 1（参数列表 → 参考结果）  [5] → 7
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1463
# https://leetcode.cn/problems/smallest-number-with-all-set-bits/
# 位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3370.Smallest%20Number%20With%20All%20Set%20Bits/README.md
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

# 解法 1 · 位运算
# 求不小于 $n$ 的最小「全 $1$」二进制数，即形如 $2^p-1$。 $n ≤ 1000$，左移找最小的 $2^p>n$ 即可。 从 $x=1$ 不断左移，直到 $x-1 ≥ n$，此时 $x-1$ 的每一位都是 $1$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3370.Smallest%20Number%20With%20All%20Set%20Bits/README.md
class SolutionV1:
    def smallestNumber(self, n: int) -> int:
        x = 1
        while x - 1 < n:
            # 样例 1 中的一步  x=1 → x=2。
            x <<= 1
        return x - 1

Solution = SolutionV1
