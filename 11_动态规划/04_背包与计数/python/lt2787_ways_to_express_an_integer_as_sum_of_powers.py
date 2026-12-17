# LeetCode 2787 · 将一个数字表示成幂的和的方案数 / Ways to Express an Integer as Sum of Powers · Medium
# 配套笔记  ../LT_2787_动态规划_将一个数字表示成幂的和的方案数.md
# 手算样例 1（参数列表 → 参考结果）  [10,2] → 1
# 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
# 11_动态规划 / 04_背包与计数 · 全局 #955
# https://leetcode.cn/problems/ways-to-express-an-integer-as-sum-of-powers/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2787.Ways%20to%20Express%20an%20Integer%20as%20Sum%20of%20Powers/README.md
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
# 把 $n$ 写成若干互不相同正整数的 $x$ 次幂之和，求方案数。幂次增长很快，可用的底数不超过 $n$，但选或不选仍是子集问题。 这是以 $i^x$ 为物品、容量为 $n$ 的 $0$-$1$ 背包。 $f[i][j]$ 表示考虑前 $i$ 个底数、和为 $j$ 的方案，转移为不选或选 $i^x$。答案为 $f[n][n]$，对 $10^9+7$ 取模。 我们定义 $f[i][j]$ 表示在前 $i$ 个正整数中选取一些数的 $x$ 次幂之和等于 $j$ 的方案数，初始时 $f[0][0] = 1$，其余均为 $0$。答案为 $f[n][n]$。 对于每个正整数 $i$，我们可以选择不选它或者选它： - 不选它：此时方案数为 $f[i-1][j]$； - 选它：此时方案数为 $f[i-1][j-i^x]$（前提是 $j ≥ i^x$）。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是题目中给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2787.Ways%20to%20Express%20an%20Integer%20as%20Sum%20of%20Powers/README.md
class SolutionV1:
    def numberOfWays(self, n: int, x: int) -> int:
        mod = 10**9 + 7
        f = [[0] * (n + 1) for _ in range(n + 1)]
        f[0][0] = 1
        for i in range(1, n + 1):
            k = pow(i, x)
            for j in range(n + 1):
                # 1. 样例 1 中的一步  j=0, f[0][0]=1, i=1 → f[1][0]=1。
                f[i][j] = f[i - 1][j]
                if k <= j:
                    f[i][j] = (f[i][j] + f[i - 1][j - k]) % mod
        # 2. 需要交出的状态是 f[n][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n][n]

Solution = SolutionV1



# 解法 2 · knapsack 动态规划
# 推演 dp[j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/ways-to-express-an-integer-as-sum-of-powers.cpp
# Time:  O(nlogn)
# Space: O(n)

# knapsack dp
class SolutionV2(object):
    def numberOfWays(self, n, x):
        """
        :type n: int
        :type x: int
        :rtype: int
        """
        MOD = 10**9+7

        dp = [0]*(n+1)
        dp[0] = 1
        for i in range(1, n+1):
            i_pow_x = i**x
            if i_pow_x > n:
                break
            for j in reversed(range(i_pow_x, n+1)):
                dp[j] = (dp[j]+dp[j-i_pow_x])%MOD
        # 需要交出的状态是 dp[-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[-1]
