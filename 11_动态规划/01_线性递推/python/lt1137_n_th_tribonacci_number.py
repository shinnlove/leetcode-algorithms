# LeetCode 1137 · 第 N 个泰波那契数 / N-th Tribonacci Number · Easy
# 配套笔记  ../LT_1137_动态规划_第_N_个泰波那契数.md
# 状态扩展为前三项。
# 手算样例 1（参数列表 → 参考结果）  [4] → 4
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #239
# https://leetcode.cn/problems/n-th-tribonacci-number/
# 动态规划、矩阵快速幂加速递推、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1137.N-th%20Tribonacci%20Number/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-th-tribonacci-number.md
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
# 泰波那契由三项递推定义， $n≤ 37$ 时线性递推足够。用三个变量滚动保存最近三项，循环 $n$ 次后返回第一项，空间为常数。 根据题目中给出的递推式，我们可以使用动态规划求解。 我们定义三个变量 $a$, $b$, $c$，分别表示 $T_{n-3}$, $T_{n-2}$, $T_{n-1}$，初始值分别为 $0$, $1$, $1$。 然后从 $n$ 减小到 $0$，每次更新 $a$, $b$, $c$ 的值，直到 $n$ 为 $0$ 时，答案即为 $a$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1137.N-th%20Tribonacci%20Number/README.md
class SolutionV1:
    def tribonacci(self, n: int) -> int:
        a, b, c = 0, 1, 1
        for _ in range(n):
            a, b, c = b, c, a + b + c
        return a

# 解法 2 · 矩阵快速幂加速递推
# 方法一为 $O(n)$。将递推写成 $1× 3$ 状态乘 $3× 3$ 转移矩阵后，可用快速幂在 $O(log n)$ 次矩阵乘法得到 $T_n$，适合 $n$ 更大的情形。 我们设 $Tib(n)$ 表示一个 $1 × 3$ 的矩阵 $\begin{bmatrix} T_n & T_{n - 1} & T_{n - 2} \end{bmatrix}$，其中 $T_n$, $T_{n - 1}$ 和 $T_{n - 2}$ 分别表示第 $n$ 个、第 $n - 1$ 个和第 $n - 2$ 个泰波那契数。 我们希望根据 $Tib(n-1) = \begin{bmatrix} T_{n - 1} & T_{n - 2} & T_{n - 3} \end{bmatrix}$ 推出 $Tib(n)$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1137.N-th%20Tribonacci%20Number/README.md
import numpy as np


class SolutionV2:
    def tribonacci(self, n: int) -> int:
        if n == 0:
            return 0
        # 边界自测  令 n 恰好等于 3，不会进入这一分支。若改变比较符号，最小反例是什么？
        if n < 3:
            return 1
        factor = np.asmatrix([(1, 1, 0), (1, 0, 1), (1, 0, 0)], np.dtype("O"))
        res = np.asmatrix([(1, 1, 0)], np.dtype("O"))
        n -= 3
        while n:
            if n & 1:
                res *= factor
            factor *= factor
            n >>= 1
        return res.sum()

# 解法 3 · 动态规划 (自顶向下)
# 推演 dp[n] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# The recursive solution wastes time by recomputing the same values over and over. We can fix this with memoization: store each computed result in a cache. Before computing T(n), check if it already exists in the cache. If so, return the cached value immediately. This transforms our exponential algorithm into a linear one, since each unique subproblem is solved only once.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-th-tribonacci-number.md
class SolutionV3:
    def __init__(self):
        self.dp = {}

    def tribonacci(self, n: int) -> int:
        if n <= 2:
            return 1 if n != 0 else 0
        if n in self.dp:
            return self.dp[n]

        self.dp[n] = self.tribonacci(n - 1) + self.tribonacci(n - 2) + self.tribonacci(n - 3)
        return self.dp[n]

Solution = SolutionV1
