# LeetCode 2523 · 范围内最接近的两个质数 / Closest Prime Numbers in Range · Medium
# 配套笔记  ../LT_2523_数学与数论_范围内最接近的两个质数.md
# 手算样例 1（参数列表 → 参考结果）  [10,19] → [11,13]
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1083
# https://leetcode.cn/problems/closest-prime-numbers-in-range/
# 线性筛、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2523.Closest%20Prime%20Numbers%20in%20Range/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/326/d/README.md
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

# 解法 1 · 线性筛
# 在 $[left,right]$ 中找差最小的相邻质数对。 $right≤ 10^6$，对区间内每个数单独判素会重复做试除。 线性筛一次求出 $[2,right]$ 的全部质数，再过滤落在区间内的部分，扫描相邻差并记录最小者。区间内质数不足两个则返回 $[-1,-1]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n = right。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2523.Closest%20Prime%20Numbers%20in%20Range/README.md
class SolutionV1:
    def closestPrimes(self, left: int, right: int) -> list[int]:
        cnt = 0
        st = [False] * (right + 1)
        prime = [0] * (right + 1)
        for i in range(2, right + 1):
            if not st[i]:
                prime[cnt] = i
                # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
            j = 0
            while prime[j] <= right // i:
                st[prime[j] * i] = 1
                if i % prime[j] == 0:
                    break
                # 2. 样例 1 中的一步  j=0 → j=1。
                j += 1
        p = [v for v in prime[:cnt] if left <= v <= right]
        mi = inf
        ans = [-1, -1]
        for a, b in pairwise(p):
            if (d := b - a) < mi:
                mi = d
                ans = [a, b]
        return ans

# 解法 2 · 二分查找
# 分两步： 1. 筛质数，做法见 204. 计数质数。 2. 找 $[left,right]$ 范围内的最小质数间隙（prime gap），暴力枚举范围内的所有相邻质数即可。 1. 找范围内的第一个质数可以用二分查找。 2. 可以往质数表末尾额外插入 $2$ 个 $10^6+1$，这样无需判断下标是否越界。
# 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/326/d/README.md
MXV2 = 10 ** 6 + 1
primesV2 = []
is_primeV2 = [True] * MXV2
for i in range(2, MXV2):
    if is_primeV2[i]:
        primesV2.append(i)
        for j in range(i * i, MXV2, i):
            is_primeV2[j] = False
primesV2.extend((MXV2, MXV2))  # 保证下面下标不会越界

class SolutionV2:
    def closestPrimes(self, left: int, right: int) -> List[int]:
        p = q = -1
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        i = bisect_left(primesV2, left)
        while primesV2[i + 1] <= right:
            if p < 0 or primesV2[i + 1] - primesV2[i] < q - p:
                p, q = primesV2[i], primesV2[i + 1]
            i += 1
        return [p, q]

Solution = SolutionV1



# 解法 3 · 递归调用实现
# 时间 O(nlog(log n))，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2523.%20Closest%20Prime%20Numbers%20in%20Range
class SolutionV3:
  def closestPrimes(self, left: int, right: int) -> list[int]:
    isPrime = self._sieveEratosthenes(right + 1)
    primes = [i for i in range(left, right + 1) if isPrime[i]]

    if len(primes) < 2:
      return [-1, -1]

    minDiff = math.inf
    num1 = -1
    num2 = -1

    for a, b in zip(primes, primes[1:]):
      diff = b - a
      # 边界自测  令 diff 恰好等于 minDiff，不会进入这一分支。若改变比较符号，最小反例是什么？
      if diff < minDiff:
        minDiff = diff
        num1 = a
        num2 = b

    return [num1, num2]

  def _sieveEratosthenes(self, n: int) -> list[bool]:
    isPrime = [True] * n
    isPrime[0] = False
    isPrime[1] = False
    for i in range(2, int(n**0.5) + 1):
      if isPrime[i]:
        for j in range(i * i, n, i):
          isPrime[j] = False
    return isPrime
