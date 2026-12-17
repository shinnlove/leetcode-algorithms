# LeetCode 2906 · 构造乘积矩阵 / Construct Product Matrix · Medium
# 配套笔记  ../LT_2906_前后缀与差分_构造乘积矩阵.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]]] → [[24,12],[8,6]]
# 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
# 13_前后缀与差分 / 05_二维前缀和 · 全局 #1695
# https://leetcode.cn/problems/construct-product-matrix/
# 前后缀分解、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2906.Construct%20Product%20Matrix/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2906.%20Construct%20Product%20Matrix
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

# 解法 1 · 前后缀分解
# 每个位置要填「其余元素之积」并对 $12345$ 取模。模数并非质数，不能对 $grid[i][j]$ 求逆；若某格为 $12345$ 的倍数，直接相除也会失效。 $n · m ≤ 10^5$，按行展开后与「除自身以外的乘积」相同。 先自右下向左上累计后缀乘积 $suf$（不含自身）写入 $p$，再自左上向右下用前缀乘积 $pre$ 乘入。两次扫描后 $p[i][j]$ 即为两侧之积，全程在模意义下更新。
# 时间复杂度 O(nm)，空间复杂度 O(1)。其中 n 和 m 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2906.Construct%20Product%20Matrix/README.md
class SolutionV1:
    def constructProductMatrix(self, grid: list[list[int]]) -> list[list[int]]:
        n, m = len(grid), len(grid[0])
        # 样例 1 中的一步  m=2, n=2 → p=[[0,0],[0,0]]。
        p = [[0] * m for _ in range(n)]
        mod = 12345
        suf = 1
        for i in range(n - 1, -1, -1):
            for j in range(m - 1, -1, -1):
                p[i][j] = suf
                suf = suf * grid[i][j] % mod
        pre = 1
        for i in range(n):
            for j in range(m):
                p[i][j] = p[i][j] * pre % mod
                pre = pre * grid[i][j] % mod
        return p

# 解法 2 · 前缀和
# 时间 O(mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2906.%20Construct%20Product%20Matrix
class SolutionV2:
  def constructProductMatrix(self, grid: list[list[int]]) -> list[list[int]]:
    MOD = 12345
    m = len(grid)
    n = len(grid[0])
    ans = [[0] * n for _ in range(m)]
    prefix = [1]
    suffix = 1

    for row in grid:
      for num in row:
        prefix.append(prefix[-1] * num % MOD)

    for i in reversed(range(m)):
      for j in reversed(range(n)):
        ans[i][j] = prefix[i * n + j] * suffix % MOD
        suffix = suffix * grid[i][j] % MOD

    return ans

Solution = SolutionV1
