# LeetCode 1387 · 将整数按权重排序 / Sort Integers by The Power Value · Medium
# 配套笔记  ../LT_1387_动态规划_将整数按权重排序.md
# 手算样例 1（参数列表 → 参考结果）  [12,15,2] → 13
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1947
# https://leetcode.cn/problems/sort-integers-by-the-power-value/
# 自定义排序、动态规划、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1387.Sort%20Integers%20by%20The%20Power%20Value/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-integers-by-the-power-value.cpp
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

# 解法 1 · 自定义排序
# 区间 $[lo,hi]$ 按「变成 $1$ 的步数」排序，步数相同按数值，取第 $k$ 个。区间长度不超过 $1000$，直接对每个数模拟 Collatz 步数即可；记忆化避免重复计算。自定义键 $f$ 后取下标 $k-1$。
# 时间复杂度 O(n × M log n)，空间复杂度 O(n)。其中 n 是区间 [lo, hi] 内的数字个数，而 M 是 f(x) 的最大值，本题中 M 最大为 178。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1387.Sort%20Integers%20by%20The%20Power%20Value/README.md
@cache
def fV1(x: int) -> int:
    ans = 0
    while x != 1:
        if x % 2 == 0:
            # 1. 样例 1 中的一步  x=46 → x=23。
            x //= 2
        else:
            x = 3 * x + 1
        # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += 1
    return ans


class SolutionV1:
    def getKth(self, lo: int, hi: int, k: int) -> int:
        return sorted(range(lo, hi + 1), key=fV1)[k - 1]

# 解法 2 · 动态规划、排序
# 推演 dp[y] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-integers-by-the-power-value.cpp
import random
class SolutionV2(object):
    dp = {}

    def getKth(self, lo, hi, k):
        """
        :type lo: int
        :type hi: int
        :type k: int
        :rtype: int
        """
        def power_value(x):
            y, result = x, 0
            while x > 1 and x not in SolutionV2.dp:
                result += 1
                if x%2:
                    x = 3*x + 1
                else:
                    x //= 2
            SolutionV2.dp[y] = result + (SolutionV2.dp[x] if x > 1 else 0)
            return SolutionV2.dp[y], y
        
        return sorted(range(lo, hi+1), key=power_value)[k-1]

Solution = SolutionV1



# 解法 3 · 排序
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1387.%20Sort%20Integers%20by%20The%20Power%20Value
class SolutionV3:
  def getKth(self, lo: int, hi: int, k: int) -> int:
    return sorted([(self._getPow(i), i) for i in range(lo, hi + 1)])[k - 1][1]

  def _getPow(self, n: int) -> int:
    if n == 1:
      return 0
    if n % 2 == 0:
      return 1 + self._getPow(n // 2)
    return 1 + self._getPow(n * 3 + 1)
