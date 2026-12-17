# LeetCode 400 · 第 N 位数字 / Nth Digit · Medium
# 配套笔记  ../LT_0400_数学与数论_第_N_位数字.md
# 按位数区间减去整块数字长度。
# 手算样例 1（参数列表 → 参考结果）  [3] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #397
# https://leetcode.cn/problems/nth-digit/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0400.Nth%20Digit/README.md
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

# 解法 1 · 数学
# 若将整数逐个拼接成字符串再取第 $n$ 位， $n$ 可达 $2^{31}-1$，整段序列无法物化。 同一位数的整数所贡献的位数可以闭式求出： $k$ 位数共 $9× 10^{k-1}$ 个，合计 $k× 9× 10^{k-1}$ 位。因此先按 $k$ 从 $1$ 递增，用减法判断 $n$ 落在哪一段，再由剩余偏移算出具体整数及其内部下标。 必须先扣完整段再定位，才能把「全局第 $n$ 位」化成「某个数的第 $idx$ 位」。 位数为 $k$ 的最小整数和最大整数分别为 $10^{k-1}$ 和 $10^k-1$，因此 $k$ 位数的总位数为 $k × 9 × 10^{k-1}$。 我们用 $k$ 表示当前数字的位数，用 $cnt$ 表示当前位数的数字的总数，初始时 $k=1$, $cnt=9$。
# 时间复杂度 O(log_{10} n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0400.Nth%20Digit/README.md
class SolutionV1:
    def findNthDigit(self, n: int) -> int:
        k, cnt = 1, 9
        while k * cnt < n:
            n -= k * cnt
            k += 1
            cnt *= 10
        # 样例 1 中的一步  k=1, n=3 → num=3。
        num = 10 ** (k - 1) + (n - 1) // k
        idx = (n - 1) % k
        return int(str(num)[idx])

Solution = SolutionV1



# 解法 2 · 乘除取位、递归调用实现
# 时间 O(log n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/400.%20Nth%20Digit
class SolutionV2:
  def findNthDigit(self, n: int) -> int:
    def getDigit(num: int, pos: int, digitSize: int):
      if pos == 0:
        return num % 10
      for _ in range(digitSize - pos):
        num //= 10
      return num % 10

    digitSize = 1
    startNum = 1
    count = 9

    while digitSize * count < n:
      n -= digitSize * count
      digitSize += 1
      startNum *= 10
      count *= 10

    targetNum = startNum + (n - 1) // digitSize
    pos = n % digitSize

    return getDigit(targetNum, pos, digitSize)
