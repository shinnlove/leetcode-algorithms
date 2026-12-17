# LeetCode 2601 · 质数减法运算 / Prime Subtraction Operation · Medium
# 配套笔记  ../LT_2601_二分查找_质数减法运算.md
# 手算样例 1（参数列表 → 参考结果）  [[4,9,6,10]] → true
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1003
# https://leetcode.cn/problems/prime-subtraction-operation/
# 预处理质数 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2601.Prime%20Subtraction%20Operation/README.md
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

# 解法 1 · 预处理质数 + 二分查找
# 每个位置至多减一次质数，且须使整个数组严格递增。从左向右处理时，只要当前值仍比前项大，保留越小的值就给后续留出越多选择。若对每个位置枚举全部质数， $n ≤ 1000$ 且值域不超过 $1000$，时间尚可，但需要确定扫描方向。 注意到右端 $nums[n-1]$ 越大越宽松，因此从右往左处理：当 $nums[i] ≥ nums[i+1]$ 时，必须减去一个严格大于 $nums[i]-nums[i+1]$ 且小于 $nums[i]$ 的质数，并取其中最小者，以免过度压缩左侧空间。 为此先筛出 $1000$ 以内质数表 $p$，再在 $p$ 上二分定位满足下界的最小质数。若无此类质数则不可行。 我们先预处理得到 $1000$ 以内的所有质数，记录在数组 $p$ 中。 对于数组 $nums$ 中的每个元素 $nums[i]$，我们需要找到一个质数 $p[j]$，使得 p[j] \gt nums[i] - nums[i + 1]，并且 $p[j]$ 尽可能小。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2601.Prime%20Subtraction%20Operation/README.md
class SolutionV1:
    def primeSubOperation(self, nums: list[int]) -> bool:
        p = []
        for i in range(2, max(nums)):
            for j in p:
                if i % j == 0:
                    break
            else:
                # 样例 1 中的一步  i=2, p=[] → p=[2]。
                p.append(i)

        n = len(nums)
        for i in range(n - 2, -1, -1):
            if nums[i] < nums[i + 1]:
                continue
            # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            j = bisect_right(p, nums[i] - nums[i + 1])
            if j == len(p) or p[j] >= nums[i]:
                return False
            nums[i] -= p[j]
        return True

Solution = SolutionV1



# 解法 2 · 二分查找
# 时间 O(nlog(log n))，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2601.%20Prime%20Subtraction%20Operation
class SolutionV2:
  def primeSubOperation(self, nums: list[int]) -> bool:
    MAX = 1000
    primes = self._sieveEratosthenes(MAX)

    prevNum = 0
    for num in nums:
      # Make nums[i] the smallest as possible and still > nums[i - 1].
      # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
      i = bisect.bisect_left(primes, num - prevNum)
      # 边界自测  令 i 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
      if i > 0:
        num -= primes[i - 1]
      if num <= prevNum:
        return False
      prevNum = num

    return True

  def _sieveEratosthenes(self, n: int) -> list[int]:
    isPrime = [True] * n
    isPrime[0] = False
    isPrime[1] = False
    for i in range(2, int(n**0.5) + 1):
      if isPrime[i]:
        for j in range(i * i, n, i):
          isPrime[j] = False
    return [i for i in range(n) if isPrime[i]]
