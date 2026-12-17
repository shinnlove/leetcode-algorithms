# LeetCode 3335 · 字符串转换后的长度 I / Total Characters in String After Transformations I · Medium
# 配套笔记  ../LT_3335_动态规划_字符串转换后的长度_I.md
# 手算样例 1（参数列表 → 参考结果）  ["abcyy",2] → 7
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1064
# https://leetcode.cn/problems/total-characters-in-string-after-transformations-i/
# 递推
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3335.Total%20Characters%20in%20String%20After%20Transformations%20I/README.md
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

# 解法 1 · 递推
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 每次把字母后移一位， $z$ 变成 $ab$。 $t ≤ 10^5$，不能对字符串本身模拟。 长度只依赖 $26$ 个字母的计数。令 $f[i][j]$ 为 $i$ 次变换后字母 $j$ 的个数： $z$ 贡献给 $a$ 与 $b$，其余由前一字母移来。 答案为 $f[t]$ 各维之和，并对 $10^9+7$ 取模。 我们定义 $f[i][j]$ 表示经过 $i$ 次转换后，字母表中第 $j$ 个字母的个数。初始时 $f[0][j]$ 为字符串 $s$ 中字母表中第 $j$ 个字母的个数。
# 时间复杂度 O(t／\Sigma／)，空间复杂度 O(t／\Sigma／)。其中 ／\Sigma／ 为字母表的大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3335.Total%20Characters%20in%20String%20After%20Transformations%20I/README.md
class SolutionV1:
    def lengthAfterTransformations(self, s: str, t: int) -> int:
        f = [[0] * 26 for _ in range(t + 1)]
        for c in s:
            f[0][ord(c) - ord("a")] += 1
        for i in range(1, t + 1):
            f[i][0] = f[i - 1][25]
            # 样例 1 中的一步  f[0][0]=1, i=1, f[0][25]=0 → f[1][1]=1。
            f[i][1] = f[i - 1][0] + f[i - 1][25]
            for j in range(2, 26):
                f[i][j] = f[i - 1][j - 1]
        mod = 10**9 + 7
        return sum(f[t]) % mod

Solution = SolutionV1



# 解法 2 · 预计算, 动态规划
# 时间 precompute: O(t + 26)，空间 O(t + 26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/total-characters-in-string-after-transformations-i.cpp
# Time:  precompute: O(t + 26)
#        runtime:    O(n)
# Space: O(t + 26)

# precompute, dp
MODV2 = 10**9+7
MAX_TV2 = 10**5
DPV2 = [0]*(MAX_TV2+26)
for i in range(26):
    DPV2[i] = 1
for i in range(26, len(DPV2)):
    DPV2[i] = (DPV2[i-26]+DPV2[(i-26)+1])%MODV2
class SolutionV2(object):
    def lengthAfterTransformations(self, s, t):
        """
        :type s: str
        :type t: int
        :rtype: int
        """
        return functools.reduce(lambda accu, x: (accu+x)%MODV2, (DPV2[((ord(x)-ord('a'))+t)] for x in s), 0)





# 解法 3 · 动态规划
# 时间 O(／s／ + log t)，空间 O(26^2 + 26) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3335.%20Total%20Characters%20in%20String%20After%20Transformations%20I
class SolutionV3:
  def lengthAfterTransformations(self, s: str, t: int) -> int:
    MOD = 1_000_000_007

    def matrixMult(A: list[list[int]], B: list[list[int]]) -> list[list[int]]:
      """Returns A * B."""
      sz = len(A)
      C = [[0] * sz for _ in range(sz)]
      for i in range(sz):
        for j in range(sz):
          for k in range(sz):
            C[i][j] += A[i][k] * B[k][j]
            C[i][j] %= MOD
      return C

    def matrixPow(M: list[list[int]], n: int) -> list[list[int]]:
      """Returns M^n."""
      if n == 0:
        return [[1 if i == j else 0  # identity matrix
                for j in range(len(M))]
                for i in range(len(M))]
      if n % 2 == 1:
        return matrixMult(M, matrixPow(M, n - 1))
      return matrixPow(matrixMult(M, M), n // 2)

    # T[i][j] := the number of ways to transform ('a' + i) to ('a' + j)
    T = self._getTransformationMatrix()
    poweredT = matrixPow(T, t)
    count = [0] * 26
    lengths = [0] * 26

    for c in s:
      count[ord(c) - ord('a')] += 1

    for i in range(26):
      for j in range(26):
        lengths[j] += count[i] * poweredT[i][j]
        lengths[j] %= MOD

    return sum(lengths) % MOD

  def _getTransformationMatrix(self) -> list[list[int]]:
    T = [[0] * 26 for _ in range(26)]
    # 'z' -> 'ab'
    T[25][0] = 1
    T[25][1] = 1
    # 'a' -> 'b', 'b' -> 'c', ..., 'y' -> 'z'
    for i in range(25):
      T[i][i + 1] = 1
    return T
