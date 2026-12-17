# LeetCode 935 · 骑士拨号器 / Knight Dialer · Medium
# 配套笔记  ../LT_0935_动态规划_骑士拨号器.md
# 手算样例 1（参数列表 → 参考结果）  [1] → 10
# 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
# 11_动态规划 / 06_多维状态与计数 · 全局 #850
# https://leetcode.cn/problems/knight-dialer/
# 递推、矩阵快速幂加速递推
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0935.Knight%20Dialer/README.md
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from random import choice, randint, randrange, shuffle, sample, uniform, getrandbits
from typing import *
sys.setrecursionlimit(max(sys.getrecursionlimit(), 30000))
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 递推
# 骑士在电话键盘上跳 $n-1$ 步， $n≤ 5000$。每格的前驱固定，长度为 $i$ 且落在数字 $d$ 的方案只依赖上一跳的前驱。用长度为 $10$ 的数组递推 $n-1$ 轮，最后求和取模。 根据题目描述，我们需要计算出长度为 $n$ 的不同电话号码的数量。其中，每个数字的上一个数字只有固定的几个，我们可以列出每个数字的上一个数字： | 当前数字 | 上一个数字 | | -------- | ---------- | | 0 | 4, 6 | | 1 | 6, 8 | | 2 | 7, 9 | | 3 | 4, 8 | | 4 | 0, 3, 9 | | 5 | | | 6 | 0, 1, 7 | | 7 | 2, 6 | | 8 | 1, 3 | | 9 | 2, 4 | 我们可以通过递推的方式，计算出长度为 $n$ 的不同电话号码的数量。设 $f[i]$ 表示长度为 $i$ 的不同电话号码的数量，初始时 $f[1] = 1$。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为电话号码的长度，而 \Sigma 为数字集合，本题中 ／\Sigma／ = 10。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0935.Knight%20Dialer/README.md
class SolutionV1:
    def knightDialer(self, n: int) -> int:
        f = [1] * 10
        for _ in range(n - 1):
            g = [0] * 10
            # 样例 2 中的一步  f[4]=1, f[6]=1 → g[0]=2。
            g[0] = f[4] + f[6]
            g[1] = f[6] + f[8]
            g[2] = f[7] + f[9]
            g[3] = f[4] + f[8]
            g[4] = f[0] + f[3] + f[9]
            g[6] = f[0] + f[1] + f[7]
            g[7] = f[2] + f[6]
            g[8] = f[1] + f[3]
            g[9] = f[2] + f[4]
            f = g
        return sum(f) % (10**9 + 7)

# 解法 2 · 矩阵快速幂加速递推
# 方法一为线性于 $n$ 的递推。该转移是常系数线性，可写成 $10× 10$ 矩阵，用快速幂在 $O(log n)$ 次矩阵乘内得到 $T(n)$。 我们假设 $T(n)$ 表示一个 $1 × 10$ 的矩阵 $\begin{bmatrix} F_0 & F_1 & F_2 … F_9 \end{bmatrix}$，其中 $F_i$ 表示第 $i$ 个电话号码的数量。我们希望根据 $T(n - 1)$ 推出 $T(n)$。
# 我们定义初始矩阵 res = \begin{bmatrix} 1 & 1 & 1 … 1 \end{bmatrix}，与 n - 1 个 base 矩阵相乘，即可得到 T(n)。最后，我们将 T(n) 中所有元素相加，取模 10^9 + 7，即为答案。求 base^{n - 1}，可以通过矩阵快速幂的方式，时间复杂度为 O(log n)。 时间复杂度 O(log n)，空间复杂度 O(／\Sigma／^2)。其中 \Sigma 为数字集合，本题中 ／\Sigma／ = 10。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0935.Knight%20Dialer/README.md
import numpy as np

baseV2 = [
    (0, 0, 0, 0, 1, 0, 1, 0, 0, 0),
    (0, 0, 0, 0, 0, 0, 1, 0, 1, 0),
    (0, 0, 0, 0, 0, 0, 0, 1, 0, 1),
    (0, 0, 0, 0, 1, 0, 0, 0, 1, 0),
    (1, 0, 0, 1, 0, 0, 0, 0, 0, 1),
    (0, 0, 0, 0, 0, 0, 0, 0, 0, 0),
    (1, 1, 0, 0, 0, 0, 0, 1, 0, 0),
    (0, 0, 1, 0, 0, 0, 1, 0, 0, 0),
    (0, 1, 0, 1, 0, 0, 0, 0, 0, 0),
    (0, 0, 1, 0, 1, 0, 0, 0, 0, 0),
]


class SolutionV2:
    def knightDialer(self, n: int) -> int:
        factor = np.asmatrix(baseV2, np.dtype("O"))
        res = np.asmatrix([[1] * 10], np.dtype("O"))
        n -= 1
        mod = 10**9 + 7
        while n:
            if n & 1:
                res = res * factor % mod
            factor = factor * factor % mod
            n >>= 1
        return res.sum() % mod


Solution = SolutionV1
