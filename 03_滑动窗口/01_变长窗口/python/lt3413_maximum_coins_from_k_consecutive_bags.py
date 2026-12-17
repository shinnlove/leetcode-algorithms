# LeetCode 3413 · 收集连续 K 个袋子可以获得的最多硬币数量 / Maximum Coins From K Consecutive Bags · Medium
# 03_滑动窗口 / 01_变长窗口 · 全局 #958
# https://leetcode.cn/problems/maximum-coins-from-k-consecutive-bags/
# 排序
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3413.%20Maximum%20Coins%20From%20K%20Consecutive%20Bags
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

# 解法 1 · 排序
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(sort)，空间 O(sort)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3413.%20Maximum%20Coins%20From%20K%20Consecutive%20Bags
class SolutionV1:
  def maximumCoins(self, coins: list[list[int]], k: int) -> int:
    return max(self._slide(coins, k),
               self._slide([[-r, -l, c] for l, r, c in coins], k))

  def _slide(self, coins: list[list[int]], k: int) -> int:
    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    coins.sort()
    res = 0
    windowSum = 0
    j = 0
    for li, ri, ci in coins:  # Consider the number line [li..li + k).
      rightBoundary = li + k

      # [lj, rj] is fully in [li..li + k).
      while j + 1 < len(coins) and coins[j + 1][0] < rightBoundary:
        lj, rj, cj = coins[j]
        windowSum += (rj - lj + 1) * cj
        j += 1

      # [lj, rj] may be partially in [l..l + k).
      last = 0
      if j < len(coins) and coins[j][0] < rightBoundary:
        lj, rj, cj = coins[j]
        last = (min(rightBoundary - 1, rj) - lj + 1) * cj

      res = max(res, windowSum + last)
      windowSum -= (ri - li + 1) * ci
    return res

Solution = SolutionV1
