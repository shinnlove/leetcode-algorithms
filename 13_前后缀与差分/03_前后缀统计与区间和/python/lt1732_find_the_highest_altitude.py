# LeetCode 1732 · 找到最高海拔 / Find the Highest Altitude · Easy
# 配套笔记  ../LT_1732_前后缀与差分_找到最高海拔.md
# 海拔是增量前缀和，起点高度零也参与最大值。
# 手算样例 1（参数列表 → 参考结果）  [[-5,1,5,0,-7]] → 1
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #179
# https://leetcode.cn/problems/find-the-highest-altitude/
# 前缀和（差分数组）、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1732.Find%20the%20Highest%20Altitude/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1732.%20Find%20the%20Highest%20Altitude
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

# 解法 1 · 前缀和（差分数组）
# $gain$ 是相邻海拔之差，起点海拔为 $0$。最高点即差分数组前缀和的最大值。 从 $0$ 起累加 $gain$，同步记录前缀最大值。 我们假设每个点的海拔为 $h_i$，由于 $gain[i]$ 表示第 $i$ 个点和第 $i + 1$ 个点的海拔差，因此 $gain[i] = h_{i + 1} - h_i$。那么： $$ \sum_{i = 0}^{n-1} gain[i] = h_1 - h_0 + h_2 - h_1 + … + h_n - h_{n - 1} = h_n - h_0 = h_n $$ 即： $$ h_{i+1} = \sum_{j = 0}^{i} gain[j] $$ 可以发现，每个点的海拔都可以通过前缀和的方式计算出来。因此，我们只需要遍历一遍数组，求出前缀和的最大值，即为最高点的海拔。 > 实际上题目中的 $gain$ 数组是一个差分数组，对差分数组求前缀和即可得到原海拔数组。然后求出原海拔数组的最大值即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 gain 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1732.Find%20the%20Highest%20Altitude/README.md
class SolutionV1:
    def largestAltitude(self, gain: list[int]) -> int:
        return max(accumulate(gain, initial=0))

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1732.%20Find%20the%20Highest%20Altitude
class SolutionV2:
  def largestAltitude(self, gain: list[int]) -> int:
    ans = 0
    currAltitude = 0
    for g in gain:
      currAltitude += g
      # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, currAltitude)
    return ans

Solution = SolutionV1
