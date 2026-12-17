# LeetCode 2413 · 最小偶倍数 / Smallest Even Multiple · Easy
# 配套笔记  ../LT_2413_数学与数论_最小偶倍数.md
# 手算样例 1（参数列表 → 参考结果）  [5] → 10
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #959
# https://leetcode.cn/problems/smallest-even-multiple/
# 数学、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2413.Smallest%20Even%20Multiple/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/311/a/README.md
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

# 解法 1 · 数学
# $n ≤ 150$，求 $2$ 与 $n$ 的最小公倍数。若 $n$ 为偶数，则自身已是 $2$ 的倍数；否则乘 $2$。常数时间即可。
# 时间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2413.Smallest%20Even%20Multiple/README.md
class SolutionV1:
    def smallestEvenMultiple(self, n: int) -> int:
        return n if n % 2 == 0 else n * 2

# 解法 2 · 位运算
# 也可以看成是 $n$ 为奇数时，$n$ 左移一位，否则不变。因此可以用位运算解决。
# 题面固定字长模型下时间 O(1)，辅助 O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/311/a/README.md
class SolutionV2:
    def smallestEvenMultiple(self, n: int) -> int:
        return n << (n & 1)

Solution = SolutionV1
