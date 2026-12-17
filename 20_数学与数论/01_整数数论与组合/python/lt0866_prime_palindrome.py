# LeetCode 866 · 回文质数 / Prime Palindrome · Medium
# 配套笔记  ../LT_0866_数学与数论_回文质数.md
# 手算样例 1（参数列表 → 参考结果）  [6] → 7
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1257
# https://leetcode.cn/problems/prime-palindrome/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0866.Prime%20Palindrome/README.md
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

# 解法 1 · 构造回文候选并判素数
# 求不小于 $n$ 的最小回文素数。 $n$ 达 $10^8$，从 $n$ 起逐个判断素数在最坏情况下偏慢，但偶数位数回文必被 $11$ 整除。 因此在 $(10^7,10^8)$ 直接跳到 $10^8$。其余情况递增并同时检测回文与素性，保证找到的第一个即答案。
# 设总共尝试了 P 个候选、最大候选 M。逐候选试除最多 O(P√M) 时间，构造和核对回文数至多 O(log M) 空间。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0866.Prime%20Palindrome/README.md
class SolutionV1:
    def primePalindrome(self, n: int) -> int:
        def is_prime(x):
            if x < 2:
                return False
            v = 2
            while v * v <= x:
                if x % v == 0:
                    return False
                v += 1
            return True

        def reverse(x):
            res = 0
            while x:
                # 1. res 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                res = res * 10 + x % 10
                x //= 10
            return res

        while 1:
            if reverse(n) == n and is_prime(n):
                return n
            if 10**7 < n < 10**8:
                n = 10**8
            # 2. 样例 1 中的一步  n=6 → n=7。
            n += 1

Solution = SolutionV1
