# LeetCode 1411 · 给 N x 3 网格图涂色的方案数 / Number of Ways to Paint N × 3 Grid · Hard
# 配套笔记  ../LT_1411_动态规划_给_N_x_3_网格图涂色的方案数.md
# 手算样例 1（参数列表 → 参考结果）  [1] → 12
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1270
# https://leetcode.cn/problems/number-of-ways-to-paint-n-3-grid/
# 递推、状态压缩 + 动态规划、记忆化搜索（轮廓线 DP）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1411.Number%20of%20Ways%20to%20Paint%20N%20%C3%97%203%20Grid/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/184/d/1411.md
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from random import choice, randint, randrange, shuffle, sample, uniform, getrandbits
from typing import *
sys.setrecursionlimit(max(sys.getrecursionlimit(), 95000))
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 递推
# 每格 $3$ 色且相邻不同色， $n≤ 5000$，直接给整张网格染色是 $3^{3n}$ 量级。一行仅三格，合法染色可按对称性分成两类： $010$ 型（两色）与 $012$ 型（三色）。 统计两类各自能转移到下一行的方案数，得到 $g_0=3f_0+2f_1$、 $g_1=2f_0+2f_1$。第一行两类各 $6$ 种，递推 $n-1$ 步后求和即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是网格的行数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1411.Number%20of%20Ways%20to%20Paint%20N%20%C3%97%203%20Grid/README.md
class SolutionV1:
    def numOfWays(self, n: int) -> int:
        mod = 10**9 + 7
        f0 = f1 = 6
        for _ in range(n - 1):
            # 样例 3 中的一步  f0=6, f1=6, mod=1000000007 → g0=30。
            g0 = (3 * f0 + 2 * f1) % mod
            g1 = (2 * f0 + 2 * f1) % mod
            f0, f1 = g0, g1
        return (f0 + f1) % mod

# 解法 2 · 状态压缩 + 动态规划
# 方法一依赖人工分类转移系数。列数固定为 $3$，一行至多 $3^3=27$ 种涂色，可把合法行状态显式枚举，再预处理行间是否相邻合法。 $f[i][j]$ 表示第 $i$ 行状态为 $j$ 的方案数，由上一行所有相容状态累加。滚动数组后空间只保留一层，实现不必推导封闭系数。
# 时间复杂度 O((m + n) 3^{2m})，空间复杂度 O(3^m)。其中 n 和 m 分别是网格的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1411.Number%20of%20Ways%20to%20Paint%20N%20%C3%97%203%20Grid/README.md
class SolutionV2:
    def numOfWays(self, n: int) -> int:
        def f1(x: int) -> bool:
            last = -1
            for _ in range(3):
                if x % 3 == last:
                    return False
                last = x % 3
                x //= 3
            return True

        def f2(x: int, y: int) -> bool:
            for _ in range(3):
                if x % 3 == y % 3:
                    return False
                x //= 3
                y //= 3
            return True

        mod = 10**9 + 7
        m = 27
        valid = {i for i in range(m) if f1(i)}
        d = defaultdict(list)
        for i in valid:
            for j in valid:
                if f2(i, j):
                    d[i].append(j)
        f = [int(i in valid) for i in range(m)]
        for _ in range(n - 1):
            g = [0] * m
            for i in valid:
                for j in d[i]:
                    g[j] = (g[j] + f[i]) % mod
            f = g
        return sum(f) % mod


Solution = SolutionV1
