# LeetCode 1922 · 统计好数字的数目 / Count Good Numbers · Medium
# 配套笔记  ../LT_1922_数学与数论_统计好数字的数目.md
# 奇偶位置独立选择后做模快速幂。
# 手算样例 1（参数列表 → 参考结果）  [1] → 5
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #490
# https://leetcode.cn/problems/count-good-numbers/
# 快速幂、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1922.Count%20Good%20Numbers/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1922.%20Count%20Good%20Numbers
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

# 解法 1 · 快速幂
# 偶下标 $5$ 种选择、奇下标 $4$ 种选择，各位独立相乘。 $n≤ 10^{15}$，不能按位循环累乘。 好数字个数为 $5^{⌈ n/2⌉}· 4^{⌊ n/2⌋}$。快速幂在模 $10^9+7$ 下于对数时间内求出。 长度为 $n$ 的好数字，偶数下标一共有 $⌈ \frac{n}{2} ⌉ = ⌊ \frac{n + 1}{2} ⌋$ 位，偶数下标可以填入 $5$ 种数字（ $0, 2, 4, 6, 8$）；奇数下标一共有 $⌊ \frac{n}{2} ⌋$ 位，奇数下标可以填入 $4$ 种数字（ $2, 3, 5, 7$）。因此长度为 $n$ 的好数字的个数为： $$ ans = 5^{⌈ \frac{n}{2} ⌉} × 4^{⌊ \frac{n}{2} ⌋} $$
# 我们可以使用快速幂来计算 5^{⌈ \frac{n}{2} ⌉} 和 4^{⌊ \frac{n}{2} ⌋}，时间复杂度为 O(log n)，空间复杂度为 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1922.Count%20Good%20Numbers/README.md
class SolutionV1:
    def countGoodNumbers(self, n: int) -> int:
        mod = 10**9 + 7
        return pow(5, (n + 1) >> 1, mod) * pow(4, n >> 1, mod) % mod

# 解法 2 · 逐项维护状态
# 时间 O(log n)，空间 O(log n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1922.%20Count%20Good%20Numbers
class SolutionV2:
  def countGoodNumbers(self, n: int) -> int:
    MOD = 1_000_000_007

    def modPow(x: int, n: int) -> int:
      if n == 0:
        return 1
      if n % 2 == 1:
        return x * modPow(x, n - 1) % MOD
      return modPow(x * x % MOD, n // 2)

    return modPow(4 * 5, n // 2) * (1 if n % 2 == 0 else 5) % MOD

Solution = SolutionV1
