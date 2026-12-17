# LeetCode 3405 · 统计恰好有 K 个相等相邻元素的数组数目 / Count the Number of Arrays with K Matching Adjacent Elements · Hard
# 配套笔记  ../LT_3405_数学与数论_统计恰好有_K_个相等相邻元素的数组数目.md
# 手算样例 1（参数列表 → 参考结果）  [3,2,1] → 4
# 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
# 20_数学与数论 / 03_组合计数与模运算 · 全局 #1554
# https://leetcode.cn/problems/count-the-number-of-arrays-with-k-matching-adjacent-elements/
# 组合数学 + 快速幂
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3405.Count%20the%20Number%20of%20Arrays%20with%20K%20Matching%20Adjacent%20Elements/README.md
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

# 解法 1 · 组合数学 + 快速幂
# $n,m≤ 10^5$，无法枚举数组。长度为 $n$ 的数组有 $n-1$ 个相邻位置，其中恰好 $k$ 处相等，其余必须相异。 相等位置把数组分成 $n-k$ 段常值块。块的划分相当于从 $n-1$ 个缝中选 $k$ 个「不切开」的位置，方案数为 $C_{n-1}^{k}$。 第一段有 $m$ 种取值，其后每段只需与前一段不同，各有 $m-1$ 种。答案因此为 $C_{n-1}^{k}· m·(m-1)^{n-k-1}$。阶乘与逆元预处理后，组合数与快速幂即可在对数时间内求出。
# 忽略预处理的时间和空间，时间复杂度 O(log (n - k))，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3405.Count%20the%20Number%20of%20Arrays%20with%20K%20Matching%20Adjacent%20Elements/README.md
mxV1 = 10**5 + 10
modV1 = 10**9 + 7
fV1 = [1] + [0] * mxV1
gV1 = [1] + [0] * mxV1

for i in range(1, mxV1):
    fV1[i] = fV1[i - 1] * i % modV1
    gV1[i] = pow(fV1[i], modV1 - 2, modV1)


def combV1(m: int, n: int) -> int:
    return fV1[m] * gV1[n] * gV1[m - n] % modV1


class SolutionV1:
    def countGoodArrays(self, n: int, m: int, k: int) -> int:
        return combV1(n - 1, k) * m * pow(m - 1, n - k - 1, modV1) % modV1

Solution = SolutionV1
