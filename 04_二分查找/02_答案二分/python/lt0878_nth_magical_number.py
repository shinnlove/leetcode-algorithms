# LeetCode 878 · 第 N 个神奇数字 / Nth Magical Number · Hard
# 配套笔记  ../LT_0878_二分查找_第_N_个神奇数字.md
# 手算样例 1（参数列表 → 参考结果）  [1,2,3] → 2
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #915
# https://leetcode.cn/problems/nth-magical-number/
# 数学 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0878.Nth%20Magical%20Number/README.md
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

# 解法 1 · 数学 + 二分查找
# 第 $n$ 个能被 $a$ 或 $b$ 整除的正整数， $n$ 达 $10^9$。直接按倍数枚举过慢。不超过 $x$ 的神奇数个数为 $x/a+x/b-x/lcm(a,b)$，该函数对 $x$ 单调。 在足够大的上界上二分最小的 $x$ 使计数达到 $n$，再取模。上界取 $(a+b)· n$ 已覆盖。 根据题目描述，神奇数字是能被 $a$ 或 $b$ 整除的正整数。 而我们知道，对于任意正整数 $x$，在 $[1,..x]$ 范围内，能被 $a$ 整除的数有 $⌊ \frac{x}{a} ⌋$ 个，能被 $b$ 整除的数有 $⌊ \frac{x}{b} ⌋$ 个，能被 $a$ 和 $b$ 同时整除的数有 $⌊ \frac{x}{c} ⌋$ 个，其中 $c$ 是 $a$ 和 $b$ 的最小公倍数。最小公倍数的计算公式为 $c = lcm(a, b) = \frac{a × b}{\gcd(a, b)}$。
# 时间复杂度 O(log M)，空间复杂度 O(1)。其中 M 是二分查找的上界，本题可以取 M=(a+b) × n。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0878.Nth%20Magical%20Number/README.md
class SolutionV1:
    def nthMagicalNumber(self, n: int, a: int, b: int) -> int:
        mod = 10**9 + 7
        # 样例 1 中的一步  a=2, b=3 → c=6。
        c = lcm(a, b)
        r = (a + b) * n
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(r), x=n, key=lambda x: x // a + x // b - x // c) % mod

Solution = SolutionV1



# 解法 2 · 二分查找
# 时间 O(logn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/nth-magical-number.cpp
# Time:  O(logn)
# Space: O(1)

class SolutionV2(object):
    def nthMagicalNumber(self, N, A, B):
        """
        :type N: int
        :type A: int
        :type B: int
        :rtype: int
        """
        def gcd(a, b):
            while b:
                a, b = b, a % b
            return a

        def check(A, B, N, lcm, target):
            return target//A + target//B - target//lcm >= N

        lcm = A*B // gcd(A, B)
        left, right = min(A, B), max(A, B)*N
        while left <= right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = left + (right-left)//2
            if check(A, B, N, lcm, mid):
                right = mid-1
            else:
                # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid+1
        return left % (10**9 + 7)

