# LeetCode 1943 · 描述绘画结果 / Describe the Painting · Medium
# 配套笔记  ../LT_1943_前后缀与差分_描述绘画结果.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,4,5],[4,7,7],[1,7,9]]] → [[1,4,14],[4,7,16]]
# 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
# 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1569
# https://leetcode.cn/problems/describe-the-painting/
# 差分数组、有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1943.Describe%20the%20Painting/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1943.%20Describe%20the%20Painting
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 差分数组
# 重叠区间混色，输出每种颜色连续且非空的段。按段切分再扫描重叠为 $O(n^2)$。 端点处颜色增减可用差分：左端加色、右端减色。将端点排序后做前缀和，相邻端点之间若和不为零即为一段混色。 哈希记录差分，排序后线性扫一遍即可。
# 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1943.Describe%20the%20Painting/README.md
class SolutionV1:
    def splitPainting(self, segments: list[list[int]]) -> list[list[int]]:
        d = defaultdict(int)
        for l, r, c in segments:
            # 样例 1 中的一步  l=1, c=5 → d[1]=5。
            d[l] += c
            d[r] -= c
        s = sorted([[k, v] for k, v in d.items()])
        n = len(s)
        for i in range(1, n):
            s[i][1] += s[i - 1][1]
        return [[s[i][0], s[i + 1][0], s[i][1]] for i in range(n - 1) if s[i][1]]

# 解法 2 · 有序集合
# 时间 O(sort + nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1943.%20Describe%20the%20Painting
from sortedcontainers import SortedDict


class SolutionV2:
  def splitPainting(self, segments: list[list[int]]) -> list[list[int]]:
    ans = []
    prevIndex = 0
    runningMix = 0
    line = SortedDict()

    for start, end, color in segments:
      line[start] = line.get(start, 0) + color
      line[end] = line.get(end, 0) - color

    for i, mix in line.items():
      # 边界自测  令 runningMix 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
      if runningMix > 0:
        ans.append([prevIndex, i, runningMix])
      runningMix += mix
      prevIndex = i

    return ans

Solution = SolutionV1
