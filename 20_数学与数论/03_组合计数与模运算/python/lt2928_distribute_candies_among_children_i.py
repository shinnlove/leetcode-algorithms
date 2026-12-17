# LeetCode 2928 · 给小朋友们分糖果 I / Distribute Candies Among Children I · Easy
# 配套笔记  ../LT_2928_数学与数论_给小朋友们分糖果_I.md
# 手算样例 1（参数列表 → 参考结果）  [5,2] → 3
# 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
# 20_数学与数论 / 03_组合计数与模运算 · 全局 #1965
# https://leetcode.cn/problems/distribute-candies-among-children-i/
# 组合数学 + 容斥原理
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2928.Distribute%20Candies%20Among%20Children%20I/README.md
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

# 解法 1 · 组合数学 + 容斥原理
# 与 III 相同的三点分配，仅 $n,limit ≤ 50$。三重枚举可行，但隔板加容斥仍是闭式： $C_{n+2}^{2}$ 减去三个「某人超过 $limit$」的情形，再加回两人同时越界。 $n>3· limit$ 时无解。约束很小，公式与较大数据版本共用，避免两套逻辑。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2928.Distribute%20Candies%20Among%20Children%20I/README.md
class SolutionV1:
    def distributeCandies(self, n: int, limit: int) -> int:
        if n > 3 * limit:
            return 0
        ans = comb(n + 2, 2)
        # 边界自测  令 n 恰好等于 limit，不会进入这一分支。若改变比较符号，最小反例是什么？
        if n > limit:
            ans -= 3 * comb(n - limit + 1, 2)
        if n - 2 >= 2 * limit:
            ans += 3 * comb(n - 2 * limit, 2)
        return ans

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2928.%20Distribute%20Candies%20Among%20Children%20I
class SolutionV2:
  def distributeCandies(self, n: int, limit: int) -> int:
    def ways(n: int) -> int:
      """Returns the number of ways to distribute n candies to 3 children."""
      # 边界自测  令 n 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
      if n < 0:
        return 0
      # Stars and bars method:
      # e.g. '**|**|*' means to distribute 5 candies to 3 children, where
      # stars (*) := candies and bars (|) := dividers between children.
      return math.comb(n + 2, 2)

    limitPlusOne = limit + 1
    oneChildExceedsLimit = ways(n - limitPlusOne)
    twoChildrenExceedLimit = ways(n - 2 * limitPlusOne)
    threeChildrenExceedLimit = ways(n - 3 * limitPlusOne)
    # Principle of Inclusion-Exclusion (PIE)
    return (ways(n)
            - 3 * oneChildExceedsLimit
            + 3 * twoChildrenExceedLimit
            - threeChildrenExceedLimit)
