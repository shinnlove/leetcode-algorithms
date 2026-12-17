# LeetCode 3610 · 目标和所需的最小质数个数 / Minimum Number of Primes to Sum to Target · Medium
# 配套笔记  ../LT_3610_动态规划_目标和所需的最小质数个数.md
# 手算样例 1（参数列表 → 参考结果）  [10,2] → 4
# 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
# 11_动态规划 / 04_背包与计数 · 全局 #1872
# https://leetcode.cn/problems/minimum-number-of-primes-to-sum-to-target/
# 预处理 + 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3610.Minimum%20Number%20of%20Primes%20to%20Sum%20to%20Target/README.md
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

# 解法 1 · 预处理 + 动态规划
# 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 用前 $m$ 个素数（可重复）凑出 $n$，是完全背包。 $n,m≤ 1000$，枚举组合不可行，但 $O(mn)$ 的递推可接受。 先线性筛出前 $1000$ 个素数。令 $f[i]$ 为和为 $i$ 的最少个数，初值 $f[0]=0$，其余为 $\infty$。 对每个素数 $p$ 按 $i$ 从小到大更新 $f[i]=min(f[i],f[i-p]+1)$，允许同一素数使用多次。若 $f[n]$ 仍为 $\infty$ 则返回 $-1$。
# 时间复杂度 O(mn)，空间复杂度 O(n + M)。其中 M 为预处理的素数个数（这里为 1000）。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3610.Minimum%20Number%20of%20Primes%20to%20Sum%20to%20Target/README.md
primesV1 = []
xV1 = 2
MV1 = 1000
while len(primesV1) < MV1:
    is_prime = True
    for p in primesV1:
        if p * p > xV1:
            break
        if xV1 % p == 0:
            is_prime = False
            break
    if is_prime:
        primesV1.append(xV1)
    xV1 += 1


class SolutionV1:
    def minNumberOfPrimes(self, n: int, m: int) -> int:
        min = lambda xV1, y: xV1 if xV1 < y else y
        f = [0] + [inf] * n
        for xV1 in primesV1[:m]:
            for i in range(xV1, n + 1):
                # 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i] = min(f[i], f[i - xV1] + 1)
        return f[n] if f[n] < inf else -1

Solution = SolutionV1



# 解法 2 · 数论, knapsack 动态规划
# 推演 dp[j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 时间 O(min(mlogm, n) + nlog(log(min(mlogm, n))) + m * n) = O(nlog(log(min(m, n))) + m * n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-primes-to-sum-to-target.cpp
# Time:  O(min(mlogm, n) + nlog(log(min(mlogm, n))) + m * n) = O(nlog(log(min(m, n))) + m * n)
# Space: O(n)

# number theory, knapsack dp
class SolutionV2(object):
    def minNumberOfPrimes(self, n, m):
        """
        :type n: int
        :type m: int
        :rtype: int
        """
        is_prime = [True]*(n+1)
        cnt = 0
        dp = [float("inf")]*(n+1)
        dp[0] = 0
        for i in range(2, n+1):
            if not is_prime[i]:
                continue
            for j in range(i+i, n+1, i):
                is_prime[j] = False
            for j in range(i, n+1):
                # 写入 dp[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[j] = min(dp[j], dp[j-i]+1)
            cnt += 1
            if cnt == m:
                break
        return dp[n] if dp[n] != float("inf") else -1
