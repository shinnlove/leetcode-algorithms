# LeetCode 3770 · 可表示为连续质数和的最大质数 / Largest Prime from Consecutive Prime Sum · Medium
# 配套笔记  ../LT_3770_二分查找_可表示为连续质数和的最大质数.md
# 手算样例 1（参数列表 → 参考结果）  [20] → 17
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1519
# https://leetcode.cn/problems/largest-prime-from-consecutive-prime-sum/
# 预处理 + 二分查找、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3770.Largest%20Prime%20from%20Consecutive%20Prime%20Sum/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/479/b/README.md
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

# 解法 1 · 预处理 + 二分查找
# $n≤ 5× 10^5$，且必须从 $2$ 开始的连续质数之和。筛出上限内全部质数后，累加前缀和并保留其中仍为质数的值；询问时在该递增序列上二分不超过 $n$ 的最大值。
# 时间复杂度方面，预处理质数的时间复杂度为 O(M log log M)，每次查询的时间复杂度为 O(log k)，其中 M 是预处理的上限，而 k 是数组 s 的长度，本题中 k ≤ 40。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3770.Largest%20Prime%20from%20Consecutive%20Prime%20Sum/README.md
mxV1 = 500000
is_primeV1 = [True] * (mxV1 + 1)
is_primeV1[0] = is_primeV1[1] = False
primesV1 = []
for i in range(2, mxV1 + 1):
    if is_primeV1[i]:
        primesV1.append(i)
        for j in range(i * i, mxV1 + 1, i):
            is_primeV1[j] = False
sV1 = [0]
tV1 = 0
for x in primesV1:
    tV1 += x
    # 1. 边界自测  令 tV1 恰好等于 mxV1，不会进入这一分支。若改变比较符号，最小反例是什么？
    if tV1 > mxV1:
        break
    if is_primeV1[tV1]:
        sV1.append(tV1)


class SolutionV1:
    def largestPrime(self, n: int) -> int:
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        # 2. 样例 1 中的一步  n=20 → i=3。
        i = bisect_right(sV1, n) - 1
        return sV1[i]

# 解法 2 · 逐项维护状态
# - 时间复杂度：$O(log K)$，其中 $K=40$。在本题数据范围下，有 $40$ 个特殊质数。 - 空间复杂度：$O(1)$。 也可以用双指针直接预处理所有答案。
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/479/b/README.md
MXV2 = 500_000

is_primeV2 = [False] * 2 + [True] * (MXV2 - 2)  # 0 和 1 不是质数
primesV2 = []
for i in range(2, MXV2):
    if is_primeV2[i]:
        primesV2.append(i)
        for jV2 in range(i * i, MXV2, i):
            is_primeV2[jV2] = False  # jV2 是质数 i 的倍数

ansV2 = [0] * (MXV2 + 1)
sum_pV2 = lastV2 = jV2 = 0
for i in range(2, MXV2 + 1):
    if sum_pV2 + primesV2[jV2] <= i:
        sum_pV2 += primesV2[jV2]
        jV2 += 1
        if is_primeV2[sum_pV2]:
            lastV2 = sum_pV2
    ansV2[i] = lastV2


class SolutionV2:
    def largestPrime(self, n: int) -> int:
        return ansV2[n]

Solution = SolutionV1



# 解法 3 · 二分查找
# 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/largest-prime-from-consecutive-prime-sum.cpp
# Time:  precomputeV3: O(sqrt(r) * sqrt(r)) = O(r)
#        runtime:    O(logp), p = len(PRIMESV3)
# Space: O(sqrt(r))

import bisect


# precomputeV3, number theory, binary search
def is_primeV3(n):
    if (n <= 1) or (n != 2 and n%2 == 0):
        return False
    for i in range(3, n+1, 2):
        if i*i > n:
            break
        if n%i == 0:
            return False
    return True


def linear_sieve_of_eratosthenesV3(n):  # Time: O(n), Space: O(n)
    primes = []
    spf = [-1]*(n+1)  # the smallest prime factor
    for i in range(2, n+1):
        if spf[i] == -1:
            spf[i] = i
            primes.append(i)
        for p in primes:
            if i*p > n or p > spf[i]:
                break
            spf[i*p] = p
    return primes, spf


def precomputeV3(n, sqrt_n):
    result = [0]
    primes, spf = linear_sieve_of_eratosthenesV3(sqrt_n)
    total = 0
    for p in primes:
        # 本轮对 total 的贡献是 p。手推时保留累加前后的两个值，检查是否多算了一次。
        total += p
        if total > n:
            break
        if (total < len(spf) and spf[total] == total) or is_primeV3(total):
            result.append(total)
    return result


MAX_NUMV3 = 5*10**5
SQRT_MAX_NUMV3 = 2729  # by precomputation
PRIMESV3 = precomputeV3(MAX_NUMV3, SQRT_MAX_NUMV3)
class SolutionV3(object):
    def largestPrime(self, n):
        """
        :type n: int
        :rtype: int
        """
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        return PRIMESV3[bisect.bisect_right(PRIMESV3, n)-1]
