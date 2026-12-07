# LeetCode 3945 · 计算数字频率得分 / Digit Frequency Score · Easy
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1597
# https://leetcode.cn/problems/digit-frequency-score/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3945.Digit%20Frequency%20Score/README.md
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
# 题面将得分定义为各位数字之和。不断对 $10$ 取模并整除，累加余数即可，直至 $n$ 变为 $0$。 位数为 $O(log n)$，无需转字符串。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 log n 是数字 n 的位数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3945.Digit%20Frequency%20Score/README.md
class SolutionV1:
    def digitFrequencyScore(self, n: int) -> int:
        ans = 0
        while n:
            n, x = divmod(n, 10)
            ans += x
        return ans

Solution = SolutionV1
