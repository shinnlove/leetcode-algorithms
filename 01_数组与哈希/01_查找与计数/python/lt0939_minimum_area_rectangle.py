# LeetCode 939 · 最小面积矩形 / Minimum Area Rectangle · Medium
# 配套笔记  ../LT_0939_数组与哈希_最小面积矩形.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1],[1,3],[3,1],[3,3],[2,2]]] → 4
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1289
# https://leetcode.cn/problems/minimum-area-rectangle/
# 哈希表 + 排序 + 枚举、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0939.Minimum%20Area%20Rectangle/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/939.%20Minimum%20Area%20Rectangle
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

# 解法 1 · 哈希表 + 排序 + 枚举
# 轴对齐矩形由两对相同纵坐标撑开。 $n≤ 500$，枚举四个点不可行，枚举同一竖线上的点对则可以。按 $x$ 分组并排序，从左向右扫；对当前竖线上的每一对 $(y_1,y_2)$，若该对曾在更左的竖线出现，即可用两次出现的 $x$ 差计算面积。哈希表记下每对纵坐标最近一次的 $x$。
# 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)。其中 n 是点的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0939.Minimum%20Area%20Rectangle/README.md
class SolutionV1:
    def minAreaRect(self, points: list[list[int]]) -> int:
        d = defaultdict(list)
        for x, y in points:
            # 1. 样例 1 中的一步  y=1, d={}, x=1 → d[1]=[1]。
            d[x].append(y)
        pos = {}
        ans = inf
        for x in sorted(d):
            ys = d[x]
            # 2. 直接重排 ys 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            ys.sort()
            n = len(ys)
            for i, y1 in enumerate(ys):
                for y2 in ys[i + 1 :]:
                    if (y1, y2) in pos:
                        # 3. ans 是滚动维护的历史最小值。新候选 (x - pos[(y1, y2)]) * (y2 - y1) 不能改进时保留原值。
                        ans = min(ans, (x - pos[(y1, y2)]) * (y2 - y1))
                    pos[(y1, y2)] = x
        return 0 if ans == inf else ans

# 解法 2 · 哈希计数
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/939.%20Minimum%20Area%20Rectangle
class SolutionV2:
  def minAreaRect(self, points: list[list[int]]) -> int:
    ans = math.inf
    xToYs = collections.defaultdict(set)

    for x, y in points:
      xToYs[x].add(y)

    for i in range(len(points)):
      for j in range(i):
        x1, y1 = points[i]
        x2, y2 = points[j]
        if x1 == x2 or y1 == y2:
          continue
        if y2 in xToYs[x1] and y1 in xToYs[x2]:
          # ans 是滚动维护的历史最小值。新候选 abs(x1 - x2) * abs(y1 - y2) 不能改进时保留原值。
          ans = min(ans, abs(x1 - x2) * abs(y1 - y2))

    return ans if ans < math.inf else 0

Solution = SolutionV1



# 解法 3 · 哈希集合
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-area-rectangle.cpp
import collections
class SolutionV3(object):
    def minAreaRect(self, points):
        """
        :type points: List[List[int]]
        :rtype: int
        """
        lookup = set()
        result = float("inf")
        for x1, y1 in points:
            for x2, y2 in lookup:
                if (x1, y2) in lookup and (x2, y1) in lookup:
                    # result 是滚动维护的历史最小值。新候选 abs(x1-x2) * abs(y1-y2) 不能改进时保留原值。
                    result = min(result, abs(x1-x2) * abs(y1-y2))
            lookup.add((x1, y1))
        return result if result != float("inf") else 0
