# LeetCode 2055 · 蜡烛之间的盘子 / Plates Between Candles · Medium
# 配套笔记  ../LT_2055_二分查找_蜡烛之间的盘子.md
# 手算样例 1（参数列表 → 参考结果）  ["**|**|***|",[[2,5],[5,9]]] → [2,3]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1443
# https://leetcode.cn/problems/plates-between-candles/
# 题解实现、二分查找、Linear
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2055.Plates%20Between%20Candles/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2055.%20Plates%20Between%20Candles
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
# 询问次数与串长均为 $10^5$，不能对每个区间再扫盘子。一段盘子被计入当且仅当左右都有蜡烛夹住。 盘子前缀和给出任意开区间内的 `*` 个数；再预处理每个位置左侧最近与右侧最近的 `|`。询问 $[l,r]$ 取右侧第一根蜡烛 $i$ 与左侧最后一根 $j$，若 $i<j$ 则答案为 $presum[j]-presum[i+1]$。
# 数组长度 n，询问 q。前后向预处理 O(n)，查询或区间更新 O(q)，总 O(n+q)，辅助 O(n)。没有询问时取 q=0。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2055.Plates%20Between%20Candles/README.md
class SolutionV1:
    def platesBetweenCandles(self, s: str, queries: list[list[int]]) -> list[int]:
        n = len(s)
        presum = [0] * (n + 1)
        for i, c in enumerate(s):
            # 样例 1 中的一步  i=1, presum[1]=1, c="*" → presum[2]=2。
            presum[i + 1] = presum[i] + (c == '*')

        left, right = [0] * n, [0] * n
        l = r = -1
        for i, c in enumerate(s):
            if c == '|':
                l = i
            left[i] = l
        for i in range(n - 1, -1, -1):
            if s[i] == '|':
                r = i
            right[i] = r

        ans = [0] * len(queries)
        for k, (l, r) in enumerate(queries):
            i, j = right[l], left[r]
            if i >= 0 and j >= 0 and i < j:
                ans[k] = presum[j] - presum[i + 1]
        return ans

# 解法 2 · 二分查找
# 时间 O(n + qlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2055.%20Plates%20Between%20Candles
class SolutionV2:
  def platesBetweenCandles(self, s: str, queries: list[list[int]]) -> list[int]:
    n = len(s)
    ans = []
    closestLeftCandle = [0] * n
    closestRightCandle = [0] * n
    candleCount = [0] * n  # candleCount[i] := the number of candles in s[0..i]
    candle = -1
    count = 0

    for i, c in enumerate(s):
      if c == '|':
        candle = i
        # 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
        count += 1
      closestLeftCandle[i] = candle
      candleCount[i] = count

    candle = -1
    for i, c in reversed(list(enumerate(s))):
      if c == '|':
        candle = i
      closestRightCandle[i] = candle

    for left, right in queries:
      l = closestRightCandle[left]
      r = closestLeftCandle[right]
      if l == -1 or r == -1 or l > r:
        ans.append(0)
      else:
        lengthBetweenCandles = r - l + 1
        numCandles = candleCount[r] - candleCount[l] + 1
        ans.append(lengthBetweenCandles - numCandles)

    return ans

# 解法 3 · Linear
# 时间 O(n + q)，空间 O(n + q)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2055.%20Plates%20Between%20Candles
class SolutionV3:
  def platesBetweenCandles(self, s: str, queries: list[list[int]]) -> list[int]:
    ans = []
    indices = [i for i, c in enumerate(s) if c == '|']  # indices of '|'

    for left, right in queries:
      # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
      l = bisect.bisect_left(indices, left)
      # 相等项也划归左侧。这个插入位置和左边界之差就是相等项的数量。
      r = bisect.bisect_right(indices, right) - 1
      if l < r:
        lengthBetweenCandles = indices[r] - indices[l] + 1
        numCandles = r - l + 1
        ans.append(lengthBetweenCandles - numCandles)
      else:
        ans.append(0)

    return ans

Solution = SolutionV1
