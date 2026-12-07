# LeetCode 2256 · 最小平均差 / Minimum Average Difference · Medium
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1433
# https://leetcode.cn/problems/minimum-average-difference/
# 遍历、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2256.Minimum%20Average%20Difference/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2256.%20Minimum%20Average%20Difference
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

# 解法 1 · 遍历
# 对每个分割点求左右两段整数平均值之差的绝对值，取最小者的最左下标。 $n ≤ 10^5$，每点重新求和不可行。左右和可以一边扫描一边维护。 先记下总和 $suf$，从左往右把 $x$ 加入 $pre$ 并从 $suf$ 减去。左段长度为 $i+1$，右段为空时平均视为 $0$。记下差值最小的下标。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2256.Minimum%20Average%20Difference/README.md
class SolutionV1:
    def minimumAverageDifference(self, nums: list[int]) -> int:
        pre, suf = 0, sum(nums)
        n = len(nums)
        ans, mi = 0, inf
        for i, x in enumerate(nums):
            pre += x
            suf -= x
            a = pre // (i + 1)
            b = 0 if n - i - 1 == 0 else suf // (n - i - 1)
            if (t := abs(a - b)) < mi:
                ans = i
                mi = t
        return ans

# 解法 2 · 前缀和
# 完整实现位于本题的 Python 文件。返回处 `return ans` 给出了这一版最终取值的位置。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2256.%20Minimum%20Average%20Difference
class SolutionV2:
  def minimumAverageDifference(self, nums: list[int]) -> int:
    n = len(nums)
    ans = 0
    minDiff = inf
    prefix = 0
    suffix = sum(nums)

    for i, num in enumerate(nums):
      prefix += num
      suffix -= num
      prefixAvg = prefix // (i + 1)
      suffixAvg = 0 if i == n - 1 else suffix // (n - 1 - i)
      diff = abs(prefixAvg - suffixAvg)
      if diff < minDiff:
        ans = i
        minDiff = diff

    return ans

Solution = SolutionV1
