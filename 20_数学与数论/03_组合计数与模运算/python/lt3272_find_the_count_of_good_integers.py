# LeetCode 3272 · 统计好整数的数目 / Find the Count of Good Integers · Hard
# 20_数学与数论 / 03_组合计数与模运算 · 全局 #1854
# https://leetcode.cn/problems/find-the-count-of-good-integers/
# 枚举 + 组合数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3272.Find%20the%20Count%20of%20Good%20Integers/README.md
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

# 解法 1 · 枚举 + 组合数学
# 好整数是「存在某个 $k$ 回文数与它数字相同」的 $n$ 位数。 $n≤ 10$，枚举全部 $n$ 位数不可行，但回文由前半唯一决定，前半约 $10^{⌈ n/2⌉}$ 个。 枚举前半拼出回文，能被 $k$ 整除则按其数位多重集合计一次排列（最高位非零），用排序串去重以免同一多重集合重复加。阶乘表计算 $\frac{(n-x_0)(n-1)!}{\prod x_i!}$。
# 时间复杂度 O({10}^m n log n)，空间复杂度 O({10}^m n)。其中 m = ⌊ \frac{n - 1}{2} ⌋。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3272.Find%20the%20Count%20of%20Good%20Integers/README.md
class SolutionV1:
    def countGoodIntegers(self, n: int, k: int) -> int:
        fac = [factorial(i) for i in range(n + 1)]
        ans = 0
        vis = set()
        base = 10 ** ((n - 1) // 2)
        for i in range(base, base * 10):
            s = str(i)
            s += s[::-1][n % 2 :]
            if int(s) % k:
                continue
            # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            t = "".join(sorted(s))
            if t in vis:
                continue
            vis.add(t)
            cnt = Counter(t)
            res = (n - cnt["0"]) * fac[n - 1]
            for x in cnt.values():
                res //= fac[x]
            ans += res
        return ans

Solution = SolutionV1



# 解法 2 · 组合计数, 频数表
# 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n + 10 * 10^((n + 1)/2))，空间 O(n + 10 * (10 * nHr(10, n/2)))
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-count-of-good-integers.cpp
# Time:  O(n + 10 * 10^((n + 1)/2))
# Space: O(n + 10 * (10 * nHr(10, n/2)))

# combinatorics, freq table
class SolutionV2(object):
    def countGoodIntegers(self, n, k):
        """
        :type n: int
        :type k: int
        :rtype: int
        """
        def reverse(x, n):
            if n%2:
                x //= 10
            result = 0
            while x:
                result = result*10+x%10
                x //= 10
            return result

        def palindrome(x, n):
            return x*(10**(n//2))+reverse(x, n)

        def count(x):
            cnt = [0]*10
            while x:
                cnt[x%10] += 1
                x //= 10
            return tuple(cnt)

        fact = [1]*(n+1)
        for i in range(len(fact)-1):
            fact[i+1] = fact[i]*(i+1)
        l = (n+1)//2
        result = 0
        lookup = set()
        for d in range(10**(l-1), 10**l):
            x = palindrome(d, n)
            if x%k:
                continue
            cnt = count(x)
            if cnt in lookup:
                continue
            lookup.add(cnt)
            total = (n-cnt[0])*fact[n-1]
            for c in cnt:
                total //= fact[c]
            result += total
        return result



# 解法 3 · 排序、哈希计数、哈希集合
# 代码使用有穷排列枚举。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n · 10^{n / 2})，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3272.%20Find%20the%20Count%20of%20Good%20Integers
class SolutionV3:
  def countGoodIntegers(self, n: int, k: int) -> int:
    halfLength = (n + 1) // 2
    minHalf = 10**(halfLength - 1)
    maxHalf = 10**halfLength
    ans = 0
    seen = set()

    for num in range(minHalf, maxHalf):
      palindrome = str(num) + str(num)[::-1][n % 2:]
      # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
      sortedDigits = ''.join(sorted(palindrome))
      if int(palindrome) % k != 0 or sortedDigits in seen:
        continue
      seen.add(sortedDigits)
      digitCount = collections.Counter(palindrome)
      # Leading zeros are not allowed, so the first digit is special.
      firstDigitChoices = n - digitCount['0']
      permutations = firstDigitChoices * math.factorial(n - 1)
      # For each repeated digit, divide by the factorial of the frequency since
      # permutations that swap identical digits don't create a new number.
      for freq in digitCount.values():
        permutations //= math.factorial(freq)
      ans += permutations

    return ans
