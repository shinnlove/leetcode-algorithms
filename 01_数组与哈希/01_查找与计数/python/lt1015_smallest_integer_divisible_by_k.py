# LeetCode 1015 · 可被 K 整除的最小整数 / Smallest Integer Divisible by K · Medium
# 配套笔记  ../LT_1015_数组与哈希_可被_K_整除的最小整数.md
# 手算样例 1（参数列表 → 参考结果）  [1] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #769
# https://leetcode.cn/problems/smallest-integer-divisible-by-k/
# 数学、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1015.Smallest%20Integer%20Divisible%20by%20K/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1015.%20Smallest%20Integer%20Divisible%20by%20K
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
# 构造 $1,11,111,\ldots$ 直到整除 $k$，数值本身会超出整型范围，且 $k≤ 10^5$ 时不能无界地加位数。可整除性只依赖对 $k$ 的余数。 $(10n+1)\bmod k$ 由 $n\bmod k$ 决定。余数只有 $k$ 种，若连续 $k$ 次都未出现 $0$，则以后只会在已见余数中循环，不存在这样的数。 从 $1\bmod k$ 出发迭代至多 $k$ 步，第一次余数为 $0$ 时的步数即位数；否则返回 $-1$。 我们注意到，正整数 $n$ 初始值为 $1$，每次乘以 $10$ 后再加 $1$，即 $n = n × 10 + 1$，而 $(n × 10 + 1) \bmod k = ((n \bmod k) × 10 + 1) \bmod k$，因此我们可以通过计算 $n \bmod k$ 来判断 $n$ 是否能被 $k$ 整除。
# 时间复杂度 O(k)，空间复杂度 O(1)。其中 k 为给定的正整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1015.Smallest%20Integer%20Divisible%20by%20K/README.md
class SolutionV1:
    def smallestRepunitDivByK(self, k: int) -> int:
        # 样例 1 中的一步  k=1 → n=0。
        n = 1 % k
        for i in range(1, k + 1):
            if n == 0:
                return i
            n = (n * 10 + 1) % k
        return -1

# 解法 2 · 哈希集合
# 时间 O(k)，空间 O(k)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1015.%20Smallest%20Integer%20Divisible%20by%20K
class SolutionV2:
  def smallestRepunitDivByK(self, k: int) -> int:
    if k % 10 not in {1, 3, 7, 9}:
      return -1

    seen = set()
    n = 0

    for length in range(1, k + 1):
      n = (n * 10 + 1) % k
      if n == 0:
        return length
      if n in seen:
        return -1
      seen.add(n)

    return -1

Solution = SolutionV1
