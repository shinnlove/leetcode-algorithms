# LeetCode 1621 · 大小为 K 的不重叠线段的数目 / Number of Sets of K Non-Overlapping Line Segments · Medium
# 配套笔记  ../LT_1621_动态规划_大小为_K_的不重叠线段的数目.md
# 手算样例 1（参数列表 → 参考结果）  [4,2] → 5
# 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
# 11_动态规划 / 06_多维状态与计数 · 全局 #928
# https://leetcode.cn/problems/number-of-sets-of-k-non-overlapping-line-segments/
# 动态规划、记忆化、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1621.Number%20of%20Sets%20of%20K%20Non-Overlapping%20Line%20Segments/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1621.%20Number%20of%20Sets%20of%20K%20Non-Overlapping%20Line%20Segments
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

# 解法 1 · 动态规划
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 题目要求在 $n$ 个点上画出恰好 $k$ 条互不重叠（端点可以重合）的线段。若直接枚举每条线段的两个端点，即使 $n,k≤ 1000$，组合量也会迅速膨胀，还要额外保证线段从左到右有序且不相交。 线段只能沿数轴依次排列，因此可以按点从左到右决策，并把状态按「当前点是不是某条线段的右端点」拆开。记 $f[i][j]$ 为前 $i$ 个点已画 $j$ 条且不以 $i$ 为右端， $g[i][j]$ 为以 $i$ 为右端。 这样转移到 $i$ 只依赖 $i-1$ 的两类状态：不以 $i$ 结束时，直接继承前 $i-1$ 个点上的 $j$ 条方案；以 $i$ 结束时，既可以把停在 $i-1$ 的那条线段再延长一格，也可以在 $i-1$ 与 $i$ 之间新开一条长度为 $1$ 的线段。
# 时间复杂度 O(nk)，空间复杂度 O(nk)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1621.Number%20of%20Sets%20of%20K%20Non-Overlapping%20Line%20Segments/README.md
class SolutionV1:
    def numberOfSets(self, n: int, k: int) -> int:
        mod = 10**9 + 7
        # 样例 1 中的一步  k=2, n=4 → f=[[0,0,0],[0,0,0],[0,0,0],[0,0,0],[0,0,0]]。
        f = [[0] * (k + 1) for _ in range(n + 1)]
        g = [[0] * (k + 1) for _ in range(n + 1)]
        f[1][0] = 1
        for i in range(2, n + 1):
            for j in range(k + 1):
                f[i][j] = (f[i - 1][j] + g[i - 1][j]) % mod
                g[i][j] = g[i - 1][j]
                if j:
                    g[i][j] += f[i - 1][j - 1] + g[i - 1][j - 1]
                    g[i][j] %= mod
        return (f[n][k] + g[n][k]) % mod

# 解法 2 · 记忆化、动态规划
# 时间 O(nk)，空间 O(nk)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1621.%20Number%20of%20Sets%20of%20K%20Non-Overlapping%20Line%20Segments
class SolutionV2:
  def numberOfSets(self, n: int, k: int) -> int:
    MOD = 1_000_000_007

    @functools.lru_cache(None)
    def dp(i: int, k: int, drawing: bool) -> int:
      if k == 0:  # Find a way to draw k segments.
        return 1
      if i == n:  # Reach the end.
        return 0
      if drawing:
        # 1. Keep drawing at i and move to i + 1.
        # 2. Stop at i so decrease k. We can start from i for the next segment.
        return (dp(i + 1, k, True) + dp(i, k - 1, False)) % MOD
      # 1. Skip i and move to i + 1.
      # 2. Start at i and move to i + 1.
      return (dp(i + 1, k, False) + dp(i + 1, k, True)) % MOD

    return dp(0, k, False)

Solution = SolutionV1



# 解法 3 · 递归调用实现
# 时间 O(1), excluding precomputation time，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-sets-of-k-non-overlapping-line-segments.cpp
# Time:  O(1), excluding precomputation time
# Space: O(n)

# precompute
MODV3 = 10**9+7
MAX_NV3 = 1000
factV3 = [0]*(2*MAX_NV3-1+1)
invV3 = [0]*(2*MAX_NV3-1+1)
inv_factV3 = [0]*(2*MAX_NV3-1+1)
factV3[0] = inv_factV3[0] = factV3[1] = inv_factV3[1] = invV3[1] = 1
for i in range(2, len(factV3)):
    factV3[i] = factV3[i-1]*i % MODV3
    invV3[i] = invV3[MODV3%i]*(MODV3-MODV3//i) % MODV3  # https://cp-algorithms.com/algebra/module-inverse.html
    inv_factV3[i] = inv_factV3[i-1]*invV3[i] % MODV3

class SolutionV3(object):
    def numberOfSets(self, n, k):
        """
        :type n: int
        :type k: int
        :rtype: int
        """
        def nCr(n, k, mod):
            return (factV3[n]*inv_factV3[n-k] % mod) * inv_factV3[k] % mod
    
        # find k segments with 1+ length and (k+1) spaces with 0+ length s.t. total length is n-1
        # => find k segments with 0+ length and (k+1) spaces with 0+ length s.t. total length is n-k-1
        # => find the number of combinations of 2k+1 variables with total sum n-k-1
        # => H(2k+1, n-k-1)
        # => C((2k+1) + (n-k-1) - 1, n-k-1)
        # => C(n+k-1, n-k-1) = C(n+k-1, 2k)
        return nCr(n+k-1, 2*k, MODV3)


