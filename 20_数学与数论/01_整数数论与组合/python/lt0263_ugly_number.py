# LeetCode 263 · 丑数 / Ugly Number · Easy
# 配套笔记  ../LT_0263_数学与数论_丑数.md
# 只消除因子二三五，最后应为一。
# 手算样例 1（参数列表 → 参考结果）  [6] → true
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #439
# https://leetcode.cn/problems/ugly-number/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0263.Ugly%20Number/README.md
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

# 解法 1 · 逐次除去因子 2、3、5
# 丑数的质因子只能是 $2,3,5$。非正数直接否决；否则不断除掉这三个因子，最后剩 $1$ 则为丑数。
# 每几步至少消去一位二进制位，时间 O(log(n+1))，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0263.Ugly%20Number/README.md
class SolutionV1:
    def isUgly(self, n: int) -> bool:
        # 1. 边界自测  令 n 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
        if n < 1:
            return False
        for x in [2, 3, 5]:
            while n % x == 0:
                # 2. 样例 1 中的一步  n=6, x=2 → n=3。
                n //= x
        return n == 1

Solution = SolutionV1
