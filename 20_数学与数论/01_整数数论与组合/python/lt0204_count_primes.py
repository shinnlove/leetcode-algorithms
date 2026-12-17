# LeetCode 204 · 计数质数 / Count Primes · Medium
# 配套笔记  ../LT_0204_数学与数论_计数质数.md
# 埃氏筛从 p*p 开始标记。
# 手算样例 1（参数列表 → 参考结果）  [10] → 4
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #297
# https://leetcode.cn/problems/count-primes/
# 埃氏筛、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0204.Count%20Primes/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-primes.md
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

# 解法 1 · 埃氏筛
# 对每个 $x$ 试除到 $\sqrt{x}$ 可统计素数，但 $n$ 可达 $5× 10^6$，重复试除偏慢。若 $x$ 为素数，则 $2x,3x,\ldots$ 必为合数。 为此用埃氏筛：从小到大扫描，遇到素数便将其倍数标记为合数，最后统计仍为素数的个数。每个合数只被其因子划去，时间约为 $O(n log log n)$。 如果 $x$ 是质数，那么大于 $x$ 的 $x$ 的倍数 $2x$,$3x$,… 一定不是质数，因此我们可以从这里入手。 设 $primes[i]$ 表示数 $i$ 是不是质数，如果是质数则为 $true$，否则为 $false$。 我们在 $[2,n]$ 范围内顺序遍历每个数 $i$，如果这个数为质数（ $primes[i] = true$），质数个数增 1，然后将其所有的倍数 $j$ 都标记为合数（除了该质数本身），即 $primes[j]=false$，这样在运行结束的时候我们即能知道质数的个数。
# 时间复杂度 O(n log log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0204.Count%20Primes/README.md
class SolutionV1:
    def countPrimes(self, n: int) -> int:
        primes = [True] * n
        ans = 0
        for i in range(2, n):
            if primes[i]:
                # 1. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
                for j in range(i + i, n, i):
                    # 2. 样例 1 中的一步  j=8 → primes[8]=False。
                    primes[j] = False
        return ans

# 解法 2 · 枚举所有候选
# The most straightforward way to count primes is to check each number individually. A number is prime if it has no divisors other than 1 and itself. We can optimize the divisibility check by only testing divisors up to the square root of the number, since if a number has a factor larger than its square root, it must also have a corresponding factor smaller than its square root.
# 时间: O(n √ {n}) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-primes.md
class SolutionV2:
    def countPrimes(self, n: int) -> int:
        res = 0
        for num in range(2, n):
            isPrime = True
            for i in range(2, int(num ** 0.5) + 1):
                if num % i == 0:
                    isPrime = False
                    break
            if isPrime:
                # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                res += 1
        return res

Solution = SolutionV1



# 解法 3 · 递归调用实现
# 时间 O(nlog(log n))，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/204.%20Count%20Primes
class SolutionV3:
  def countPrimes(self, n: int) -> int:
    # 边界自测  令 n 恰好等于 2，仍会进入这一分支。若改变比较符号，最小反例是什么？
    if n <= 2:
      return 0
    return sum(self._sieveEratosthenes(n))

  def _sieveEratosthenes(self, n: int) -> list[bool]:
    isPrime = [True] * n
    isPrime[0] = False
    isPrime[1] = False
    for i in range(2, int(n**0.5) + 1):
      if isPrime[i]:
        for j in range(i * i, n, i):
          isPrime[j] = False
    return isPrime
