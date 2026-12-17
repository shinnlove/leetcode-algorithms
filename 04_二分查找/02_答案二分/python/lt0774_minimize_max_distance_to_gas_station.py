# LeetCode 774 · 最小化去加油站的最大距离 / Minimize Max Distance to Gas Station · Hard
# 配套笔记  ../LT_0774_二分查找_最小化去加油站的最大距离.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8,9,10],9] → 0.5
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1570
# https://leetcode.cn/problems/minimize-max-distance-to-gas-station/
# 二分查找（浮点数二分）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0774.Minimize%20Max%20Distance%20to%20Gas%20Station/README.md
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

# 解法 1 · 二分查找（浮点数二分）
# 在已有站之间插入至多 $k$ 个新站，最小化相邻站的最大间距。 $k$ 可达 $10^6$，不能枚举每段插几个。 答案关于「最大间距 $x$」单调：间距越小需要的插入越多。一段长 $d$ 需要 $⌊ d/x⌋$ 个新站才能把间距压到 $x$ 以下。 对 $x$ 做浮点二分，判定插入总数是否 $≤ k$。精度 $10^{-6}$。
# 时间复杂度 O(n log M)。其中 n 为加油站的数量；而 M 为答案的范围，即 10^8 除以答案的精度 10^{-6}。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0774.Minimize%20Max%20Distance%20to%20Gas%20Station/README.md
class SolutionV1:
    def minmaxGasDist(self, stations: list[int], k: int) -> float:
        def check(x):
            return sum(int((b - a) / x) for a, b in pairwise(stations)) <= k

        left, right = 0, 1e8
        while right - left > 1e-6:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right) / 2
            if check(mid):
                # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid
            else:
                left = mid
        return left

Solution = SolutionV1



# 解法 2 · 省去二分定位的实现
# 与首解相比，省去二分定位。 完整实现位于本题的 Python 文件。返回处 `return l` 给出了这一版最终取值的位置。
# 时间 O(nlog \frac{max - min}{10^{-6}})，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/774.%20Minimize%20Max%20Distance%20to%20Gas%20Station
class SolutionV2:
  def minmaxGasDist(self, stations: list[int], k: int) -> float:
    ERR = 1e-6
    l = 0
    r = stations[-1] - stations[0]

    def possible(k: int, m: float) -> bool:
      """
      Returns True if can use <= k gas stations to ensure that each adjacent
      distance between gas stations <= m.
      """
      for a, b in zip(stations, stations[1:]):
        diff = b - a
        # 边界自测  令 diff 恰好等于 m，不会进入这一分支。若改变比较符号，最小反例是什么？
        if diff > m:
          k -= math.ceil(diff / m) - 1
          if k < 0:
            return False
      return True

    while r - l > ERR:
      m = (l + r) / 2
      if possible(k, m):
        r = m
      else:
        l = m

    return l
