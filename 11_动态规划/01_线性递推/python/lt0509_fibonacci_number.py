# LeetCode 509 · 斐波那契数 / Fibonacci Number · Easy
# 配套笔记  ../LT_0509_动态规划_斐波那契数.md
# 相同递推但初值定义不同。
# 手算样例 1（参数列表 → 参考结果）  [2] → 1
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #307
# https://leetcode.cn/problems/fibonacci-number/
# 递推、矩阵快速幂加速递推、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0509.Fibonacci%20Number/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/509.%20Fibonacci%20Number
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
# 斐波那契满足 $F_n = F_{n-1} + F_{n-2}$。直接递归会重复计算同一子问题； $n ≤ 30$ 虽小，仍宜改成递推。 用两个变量滚动保存相邻两项，迭代 $n$ 次即可得到 $F_n$，时间和空间均为线性与常数。 我们定义两个变量 $a$ 和 $b$，初始时 $a = 0$, $b = 1$。 接下来，我们进行 $n$ 次循环，每次循环中，我们将 $a$ 和 $b$ 的值分别更新为 $b$ 和 $a + b$。 最后，返回 $a$ 即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为题目给定的整数 n。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0509.Fibonacci%20Number/README.md
class SolutionV1:
    def fib(self, n: int) -> int:
        a, b = 0, 1
        for _ in range(n):
            a, b = b, a + b
        return a

# 解法 2 · 矩阵快速幂加速递推
# 方法一已是 $O(n)$，对本题足够，但同一线性递推在 $n$ 更大时仍想压到对数级。 $F_n$ 可由固定的 $2 × 2$ 转移矩阵连乘得到。矩阵快速幂把 $n$ 次转移降为 $O(log n)$ 次乘法，常数略大，适合需要加速同一递推的场景。 我们设 $Fib(n)$ 表示一个 $1 × 2$ 的矩阵 $\begin{bmatrix} F_n & F_{n - 1} \end{bmatrix}$，其中 $F_n$ 和 $F_{n - 1}$ 分别是第 $n$ 个和第 $n - 1$ 个斐波那契数。 我们希望根据 $Fib(n - 1) = \begin{bmatrix} F_{n - 1} & F_{n - 2} \end{bmatrix}$ 推出 $Fib(n)$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0509.Fibonacci%20Number/README.md
import numpy as np


class SolutionV2:
    def fib(self, n: int) -> int:
        factor = np.asmatrix([(1, 1), (1, 0)], np.dtype("O"))
        res = np.asmatrix([(1, 0)], np.dtype("O"))
        while n:
            if n & 1:
                res = res * factor
            factor = factor * factor
            n >>= 1
        # 需要交出的状态是 res[0, 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return res[0, 1]

# 解法 3 · 动态规划
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/509.%20Fibonacci%20Number
class SolutionV3:
  def fib(self, n: int) -> int:
    if n < 2:
      return n

    dp = [0, 0, 1]

    for i in range(2, n + 1):
      dp[0] = dp[1]
      dp[1] = dp[2]
      dp[2] = dp[0] + dp[1]

    # 需要交出的状态是 dp[2]。从这一格反推，检查最小输入时是否已经填入了正确初值。
    return dp[2]

Solution = SolutionV1
