# LeetCode 2517 · 礼盒的最大甜蜜度 / Maximum Tastiness of Candy Basket · Medium
# 配套笔记  ../LT_2517_二分查找_礼盒的最大甜蜜度.md
# 手算样例 1（参数列表 → 参考结果）  [[13,5,1,8,21,2],3] → 8
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1841
# https://leetcode.cn/problems/maximum-tastiness-of-candy-basket/
# 贪心 + 二分查找、二分查找、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2517.Maximum%20Tastiness%20of%20Candy%20Basket/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2517.%20Maximum%20Tastiness%20of%20Candy%20Basket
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

# 解法 1 · 贪心 + 二分查找
# 礼盒的甜蜜度是所选 $k$ 个价格中任意两两差的最小值，要求该最小值尽量大。枚举子集在 $n≤ 10^5$ 时不可行。 若甜蜜度 $x$ 可达，则更小的值也可达，故对 $x$ 二分。排序后从左到右贪心：与上一所选价格之差至少为 $x$ 就选，能选出 $k$ 个则 $x$ 可行。上界为最大价与最小价之差。
# 时间复杂度 O(n(log n + log M))，空间复杂度 O(log n)。其中 n 是数组 price 的长度；而 M 是数组 price 中的最大值，本题中 M ≤ 10^9。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2517.Maximum%20Tastiness%20of%20Candy%20Basket/README.md
class SolutionV1:
    def maximumTastiness(self, price: list[int], k: int) -> int:
        def check(x: int) -> bool:
            cnt, pre = 0, -x
            for cur in price:
                if cur - pre >= x:
                    pre = cur
                    # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
            return cnt >= k

        # 2. 先使 price 有序，后面的二分才能根据中点判断整侧元素。
        price.sort()
        l, r = 0, price[-1] - price[0]
        while l < r:
            # 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return l

# 解法 2 · 二分查找、排序
# 时间 O(sort + n · (max(price) - min(price)))，空间 O(sort + 1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2517.%20Maximum%20Tastiness%20of%20Candy%20Basket
class SolutionV2:
  def maximumTastiness(self, price: list[int], k: int) -> int:
    # 先使 price 有序，后面的二分才能根据中点判断整侧元素。
    price.sort()

    def numBaskets(m: int) -> int:
      """Returns the number of baskets we can pick for m tastiness."""
      baskets = 0
      prevPrice = -m
      for p in price:
        if p >= prevPrice + m:
          prevPrice = p
          baskets += 1
      return baskets

    # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
    l = bisect.bisect_left(range(max(price) - min(price) + 1), True,
                           key=lambda m: numBaskets(m) < k)
    return l - 1

Solution = SolutionV1
