# LeetCode 3348 · 最小可整除数位乘积 II / Smallest Divisible Digit Product II · Hard
# 配套笔记  ../LT_3348_回溯_最小可整除数位乘积_II.md
# 手算样例 1（参数列表 → 参考结果）  ["1234",256] → "1488"
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1090
# https://leetcode.cn/problems/smallest-divisible-digit-product-ii/
# 题解实现、哈希计数、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3348.Smallest%20Divisible%20Digit%20Product%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3348.%20Smallest%20Divisible%20Digit%20Product%20II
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

# 解法 1 · 前缀和
# 求不小于 $num$ 的最小无零整数，使其数位积被 $t$ 整除。 $|num| ≤ 2 × 10^5$，不能从 $n$ 起逐个尝试。 $t$ 若含 $2,3,5,7$ 以外的质因子则无解。否则把剩余质因子尽量打成 $8,9,6,4$ 等较大数位，使位数最少。 自右向左尝试把某一位抬高，并用剩余空位填充 $1$ 与必要因子；若长度不够则在更高位补 $1$ 后构造。这样得到字典序最小的合法数。
# n 为原数位数，a 为满足因子需求所需的附加位数。对每个候选字符试常数个质因子，若重复构造后缀，保守 O((n+a)²) 时间，O(n+a) 空间。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3348.Smallest%20Divisible%20Digit%20Product%20II/README.md
class SolutionV1:
    def smallestNumber(self, num: str, t: int) -> str:
        digit_primes = [
            [0, 0, 0, 0],
            [0, 0, 0, 0],
            [1, 0, 0, 0],
            [0, 1, 0, 0],
            [2, 0, 0, 0],
            [0, 0, 1, 0],
            [1, 1, 0, 0],
            [0, 0, 0, 1],
            [3, 0, 0, 0],
            [0, 2, 0, 0],
        ]

        def factorize(target: int):
            counts = [0, 0, 0, 0]
            for i, p in enumerate((2, 3, 5, 7)):
                while target % p == 0:
                    target //= p
                    # 1. 样例 1 中的一步  counts[0]=0, i=0 → counts[0]=1。
                    counts[i] += 1
            return counts, target == 1

        def subtract(a, b):
            return [max(0, x - y) for x, y in zip(a, b)]

        def to_digits(primes):
            count8 = primes[0] // 3
            remaining2 = primes[0] % 3
            count9 = primes[1] // 2
            count3 = primes[1] % 2
            count4 = remaining2 // 2
            count2 = remaining2 % 2
            count6 = 0
            if count2 == 1 and count3 == 1:
                count2 = count3 = 0
                count6 = 1
            if count3 == 1 and count4 == 1:
                count2 = 1
                count6 = 1
                count3 = count4 = 0
            return [
                0,
                0,
                count2,
                count3,
                count4,
                primes[2],
                count6,
                primes[3],
                count8,
                count9,
            ]

        def construct(digits) -> str:
            return "".join(str(d) * digits[d] for d in range(2, 10))

        required, ok = factorize(t)
        if not ok:
            return "-1"
        need = to_digits(required)
        if sum(need) > len(num):
            return construct(need)

        prefix = [0, 0, 0, 0]
        for ch in num:
            d = ord(ch) - 48
            for i in range(4):
                prefix[i] += digit_primes[d][i]
        first_zero = num.find("0")
        if first_zero == -1:
            first_zero = len(num)
            if all(r <= p for r, p in zip(required, prefix)):
                return num

        n = len(num)
        for i in range(n - 1, -1, -1):
            d = ord(num[i]) - 48
            prefix = subtract(prefix, digit_primes[d])
            space = n - 1 - i
            # 2. 边界自测  令 i 恰好等于 first_zero，不会进入这一分支。若改变比较符号，最小反例是什么？
            if i > first_zero:
                continue
            for bigger in range(d + 1, 10):
                suffix = to_digits(
                    subtract(subtract(required, prefix), digit_primes[bigger])
                )
                if sum(suffix) <= space:
                    return (
                        num[:i]
                        + str(bigger)
                        + "1" * (space - sum(suffix))
                        + construct(suffix)
                    )
        ext = to_digits(required)
        return "1" * (n + 1 - sum(ext)) + construct(ext)

# 解法 2 · 哈希计数、前缀和
# 时间 O(num + log t)，空间 O(num)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3348.%20Smallest%20Divisible%20Digit%20Product%20II
FACTOR_COUNTSV2 = {
    0: collections.Counter(),
    1: collections.Counter(),
    2: collections.Counter([2]),
    3: collections.Counter([3]),
    4: collections.Counter([2, 2]),
    5: collections.Counter([5]),
    6: collections.Counter([2, 3]),
    7: collections.Counter([7]),
    8: collections.Counter([2, 2, 2]),
    9: collections.Counter([3, 3]),
}


class SolutionV2:
  def smallestNumber(self, num: str, t: int) -> str:
    primeCount, isDivisible = self._getPrimeCount(t)
    if not isDivisible:
      return '-1'

    factorCount = self._getFactorCount(primeCount)
    if sum(factorCount.values()) > len(num):
      return ''.join(factor * freq for factor, freq in factorCount.items())

    primeCountPrefix = sum((FACTOR_COUNTSV2[int(c)]
                            for c in num), start=collections.Counter())
    firstZeroIndex = next((i for i, d in enumerate(num) if d == '0'), len(num))
    if firstZeroIndex == len(num) and primeCount <= primeCountPrefix:
      return num

    for i, c in reversed(list(enumerate(num))):
      d = int(c)
      # Remove the current digit's factors from primeCountPrefix.
      primeCountPrefix -= FACTOR_COUNTSV2[d]
      spaceAfterThisDigit = len(num) - 1 - i
      # 边界自测  令 i 恰好等于 firstZeroIndex，仍会进入这一分支。若改变比较符号，最小反例是什么？
      if i <= firstZeroIndex:
        for biggerDigit in range(d + 1, 10):
          # Compute the required factors after replacing with a larger digit.
          factorsAfterReplacement = self._getFactorCount(
              primeCount - primeCountPrefix - FACTOR_COUNTSV2[biggerDigit]
          )
          # Check if the replacement is possible within the available space.
          if sum(factorsAfterReplacement.values()) <= spaceAfterThisDigit:
            # Fill extra space with '1', if any, and construct the result.
            fillOnes = spaceAfterThisDigit - sum(
                factorsAfterReplacement.values())
            return (
                num[:i]  # Keep the prefix unchanged.
                + str(biggerDigit)  # Replace the current digit.
                + '1' * fillOnes  # Fill remaining space with '1'.
                + ''.join(factor * freq for factor,
                          freq in factorsAfterReplacement.items())
            )

    # No solution of the same length exists, so we need to extend the number
    # by prepending '1's and adding the required factors.
    factorCount = self._getFactorCount(primeCount)
    return (
        '1' * (len(num) + 1 - sum(factorCount.values()))
        + ''.join(factor * freq for factor, freq in factorCount.items())
    )

  def _getPrimeCount(self, t: int) -> tuple[dict[int, int], bool]:
    """
    Returns the count of prime factors of t and if t is divisible by 2, 3, 5, 7.
    """
    count = collections.Counter()
    for prime in [2, 3, 5, 7]:
      while t % prime == 0:
        t //= prime
        count[prime] += 1
    return count, t == 1

  def _getFactorCount(self, count: dict[int, int]) -> dict[str, int]:
    """Returns the required factors to form the smallest number."""
    count8, remaining2 = divmod(count[2], 3)  # 2^3 = 8
    count9, count3 = divmod(count[3], 2)  # 3^2 = 9
    count4, count2 = divmod(remaining2, 2)  # 2^2 = 4
    # Combine 2 and 3 to 6 if both are present.
    count2, count3, count6 = ((0, 0, 1) if count2 == 1 and count3 == 1
                              else (count2, count3, 0))
    # Combine 3 and 4 to 2 and 6 if both are present.
    count2, count6, count3, count4 = ((1, 1, 0, 0)
                                      if count3 == 1 and count4 == 1
                                      else (count2, count6, count3, count4))
    return {'2': count2, '3': count3, '4': count4, '5': count[5],
            '6': count6, '7': count[7], '8': count8, '9': count9}

Solution = SolutionV1



# 解法 3 · 频数表, 贪心, 前缀和, 数论
# 时间 O(n + logt)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/smallest-divisible-digit-product-ii.cpp
# Time:  O(n + logt)
# Space: O(1)

# freq table, greedy, prefix sum, number theory
class SolutionV3(object):
    def smallestNumber(self, num, t):
        """
        :type num: str
        :type t: int
        :rtype: str
        """
        LOOKUP = [[(0, 0, 0, 0), (0, 1, 0, 0)],
                  [(1, 0, 0, 0), (0, 0, 0, 1)],
                  [(0, 0, 1, 0), (1, 0, 0, 1)]]
        def count(x):
            cnt = [0]*10
            for i in range(2, 9+1):
                while x%i == 0:
                    x //= i
                    cnt[i] += 1
                if x == 1:
                    return cnt
            return []
    
        def update(total, cnt, d):
            for i, x in enumerate(cnt):
                total[i] += d*x

        def diff(expect, total):
            return [max(expect[i]-total[i], 0) for i in range(len(expect))]

        def min_factors(cnt):
            cnt8, r2 = divmod(cnt[2], 3)
            cnt9, r3 = divmod(cnt[3], 2)
            cnt2, cnt3, cnt4, cnt6 = LOOKUP[r2][r3]
            return (cnt2, cnt3, cnt4, cnt[5], cnt6, cnt[7], cnt8, cnt9)
    
        def format(cnt, l):
            return '1'*(l-sum(cnt))+"".join(str(x)*cnt[x-2] for x in range(2, 9+1))
    
        expect = count(t)
        if not expect:
            return "-1"
        nums = list(map(int, num))
        i = next((i for i in range(len(nums)) if not nums[i]), len(nums))
        for j in range(i, len(nums)):
            nums[j] = 1
        total = [0]*10
        for x in nums:
            update(total, count(x), +1)
        if all(d == 0 for d in diff(expect, total)):
            return "".join(map(str, nums))
        for i in reversed(range(len(nums))):
            update(total, count(nums[i]), -1)
            for x in range(nums[i]+1, 9+1):
                update(total, count(x), +1)
                tmp = min_factors(diff(expect, total))
                update(total, count(x), -1)
                if sum(tmp) > len(nums)-1-i:
                    continue
                return "".join(map(str, nums[:i]))+str(x)+format(tmp, len(nums)-1-i)
        return format(min_factors(diff(expect, total)), len(nums)+1)


