# LeetCode 2145 · 统计隐藏数组数目 / Count the Hidden Sequences · Medium
# 配套笔记  ../LT_2145_前后缀与差分_统计隐藏数组数目.md
# 增量前缀的最大最小跨度决定可行起始值数目。
# 手算样例 1（参数列表 → 参考结果）  [[1,-3,4],1,6] → 2
# 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
# 13_前后缀与差分 / 04_差分与事件累加 · 全局 #468
# https://leetcode.cn/problems/count-the-hidden-sequences/
# 前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2145.Count%20the%20Hidden%20Sequences/README.md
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

# 解法 1 · 前缀和
# 相邻差已给定，隐数组在平移意义下形状固定，合法起点必须使全程落在 $[lower,upper]$。若枚举起点再模拟，值域可达 $10^5$ 量级以外的平移，且 $n$ 也大。 设首项为 $0$ 做前缀和，记最小、最大前缀为 $mi$、 $mx$。真实首项 $x$ 需满足 $lower-mi≤ x≤ upper-mx$，个数为区间长度与 $0$ 的较大者。 一遍扫描维护前缀极值即可。 由于数组 $differences$ 已经确定，那么数组 $hidden$ 的元素最大值与最小值之差也是固定的，我们只要确保差值不超过 $upper - lower$ 即可。 我们不妨假设数组 $hidden$ 的第一个元素为 $0$，那么 $hidden[i] = hidden[i - 1] + differences[i - 1]$，其中 $1 ≤ i ≤ n$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 differences 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2145.Count%20the%20Hidden%20Sequences/README.md
class SolutionV1:
    def numberOfArrays(self, differences: list[int], lower: int, upper: int) -> int:
        x = mi = mx = 0
        for d in differences:
            x += d
            # mi 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
            mi = min(mi, x)
            mx = max(mx, x)
        return max(upper - lower - (mx - mi) + 1, 0)

Solution = SolutionV1



# 解法 2 · 1D 前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2145.%20Count%20the%20Hidden%20Sequences
class SolutionV2:
  def numberOfArrays(
      self,
      differences: list[int],
      lower: int,
      upper: int,
  ) -> int:
    prefix = 0
    mn = 0  # Starts from 0.
    mx = 0  # Starts from 0.

    for d in differences:
      prefix += d
      # mn 是滚动维护的历史最小值。新候选 prefix 不能改进时保留原值。
      mn = min(mn, prefix)
      mx = max(mx, prefix)

    return max(0, (upper - lower) - (mx - mn) + 1)
