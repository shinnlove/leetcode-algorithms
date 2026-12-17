# LeetCode 1175 · 质数排列 / Prime Arrangements · Easy
# 配套笔记  ../LT_1175_数学与数论_质数排列.md
# 手算样例 1（参数列表 → 参考结果）  [5] → 12
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1955
# https://leetcode.cn/problems/prime-arrangements/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1175.Prime%20Arrangements/README.md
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
# 质数只能放在质数下标，合数只能放在合数下标，方案数为 $cnt!×(n-cnt)!$。 $n≤ 100$，用埃氏筛一次得到 $[1,n]$ 内质数个数，再算两个阶乘并取模。
# 时间复杂度 O(n log log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1175.Prime%20Arrangements/README.md
class SolutionV1:
    def numPrimeArrangements(self, n: int) -> int:
        def count(n):
            cnt = 0
            # 1. 样例 1 中的一步  n=5 → primes=[True,True,True,True,True,True]。
            primes = [True] * (n + 1)
            for i in range(2, n + 1):
                if primes[i]:
                    # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
                    for j in range(i + i, n + 1, i):
                        primes[j] = False
            return cnt

        cnt = count(n)
        ans = factorial(cnt) * factorial(n - cnt)
        return ans % (10**9 + 7)

Solution = SolutionV1
