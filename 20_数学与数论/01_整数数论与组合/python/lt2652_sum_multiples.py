# LeetCode 2652 · 倍数求和 / Sum Multiples · Easy
# 配套笔记  ../LT_2652_数学与数论_倍数求和.md
# 手算样例 1（参数列表 → 参考结果）  [7] → 21
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1250
# https://leetcode.cn/problems/sum-multiples/
# 枚举、数学（容斥原理）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2652.Sum%20Multiples/README.md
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

# 解法 1 · 枚举
# 求和 $[1,n]$ 中能被 $3$、 $5$ 或 $7$ 整除的数。 $n ≤ 1000$，枚举每个 $x$ 判断整除即可，实现最直接。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为题目给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2652.Sum%20Multiples/README.md
class SolutionV1:
    def sumOfMultiples(self, n: int) -> int:
        return sum(x for x in range(1, n + 1) if x % 3 == 0 or x % 5 == 0 or x % 7 == 0)

# 解法 2 · 数学（容斥原理）
# 方法一线性扫过 $n$。能被 $x$ 整除的数构成等差数列，其和有闭式；容斥去掉重复倍数后可 $O(1)$ 求值。 即 $f(3)+f(5)+f(7)-f(15)-f(21)-f(35)+f(105)$。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2652.Sum%20Multiples/README.md
class SolutionV2:
    def sumOfMultiples(self, n: int) -> int:
        def f(x: int) -> int:
            m = n // x
            return (x + m * x) * m // 2

        return f(3) + f(5) + f(7) - f(3 * 5) - f(3 * 7) - f(5 * 7) + f(3 * 5 * 7)

Solution = SolutionV1
