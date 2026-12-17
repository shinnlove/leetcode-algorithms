# LeetCode 1891 · 割绳子 / Cutting Ribbons · Medium
# 配套笔记  ../LT_1891_二分查找_割绳子.md
# 手算样例 1（参数列表 → 参考结果）  [[9,7,5],3] → 5
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #992
# https://leetcode.cn/problems/cutting-ribbons/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1891.Cutting%20Ribbons/README.md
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

# 解法 1 · 二分查找
# 绳子只能切短，求能得到至少 $k$ 段的最大等长。长度越大段数越少，具有单调性。 对长度在 $[0,max ribbons]$ 上二分：统计 $\sum ⌊ x/mid⌋$ 是否不少于 $k$。可行则尝试更长，否则缩短。 我们发现，如果我们能够得到长度为 $x$ 的 $k$ 根绳子，那么我们一定能够得到长度为 $x - 1$ 的 $k$ 根绳子，这存在着单调性。因此，我们可以使用二分查找的方法，找到最大的长度 $x$，使得我们能够得到长度为 $x$ 的 $k$ 根绳子。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别为绳子的数量和绳子的最大长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1891.Cutting%20Ribbons/README.md
class SolutionV1:
    def maxLength(self, ribbons: list[int], k: int) -> int:
        left, right = 0, max(ribbons)
        while left < right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right + 1) >> 1
            cnt = sum(x // mid for x in ribbons)
            if cnt >= k:
                # 2. 样例 1 中的一步  mid=5 → left=5。
                left = mid
            else:
                right = mid - 1
        return left

Solution = SolutionV1



# 解法 2 · 二分查找、双指针
# 时间 O(nlog(max - min))，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1891.%20Cutting%20Ribbons
class SolutionV2:
  def maxLength(self, ribbons: list[int], k: int) -> int:
    def isCutPossible(length: int) -> bool:
      count = 0
      for ribbon in ribbons:
        count += ribbon // length
      return count >= k

    l = 1
    r = sum(ribbons) // k + 1

    while l < r:
      m = (l + r) // 2
      if not isCutPossible(m):
        r = m
      else:
        # 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1

    return l - 1
