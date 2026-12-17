# LeetCode 391 · 完美矩形 / Perfect Rectangle · Hard
# 配套笔记  ../LT_0391_数学与数论_完美矩形.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1,3,3],[3,1,4,2],[3,2,4,4],[1,3,2,4],[2,3,3,4]]] → true
# 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
# 20_数学与数论 / 02_几何 · 全局 #1518
# https://leetcode.cn/problems/perfect-rectangle/
# 题解实现、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0391.Perfect%20Rectangle/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/391.%20Perfect%20Rectangle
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

# 解法 1 · 哈希计数
# 小矩形能否无重叠、无缝铺成一个大矩形。扫描线或暴力对齐复杂。完美覆盖当且仅当面积相等，且除大矩形四角外每个顶点出现偶数次（ $2$ 或 $4$）。 累加面积并统计顶点出现次数。大矩形四角须恰出现一次，其余顶点次数为 $2$ 或 $4$，面积等于包围盒。
# n 个矩形，每个处理四个角，通常哈希版期望 O(n) 时间与 O(n) 空间；有序树或排序版 O(n log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0391.Perfect%20Rectangle/README.md
class SolutionV1:
    def isRectangleCover(self, rectangles: list[list[int]]) -> bool:
        area = 0
        minX, minY = rectangles[0][0], rectangles[0][1]
        maxX, maxY = rectangles[0][2], rectangles[0][3]
        cnt = defaultdict(int)

        for r in rectangles:
            area += (r[2] - r[0]) * (r[3] - r[1])

            # 1. minX 是滚动维护的历史最小值。新候选 r[0] 不能改进时保留原值。
            minX = min(minX, r[0])
            minY = min(minY, r[1])
            # 2. maxX 是滚动维护的历史最大值。新候选 r[2] 不能改进时保留原值。
            maxX = max(maxX, r[2])
            maxY = max(maxY, r[3])

            cnt[(r[0], r[1])] += 1
            cnt[(r[0], r[3])] += 1
            cnt[(r[2], r[3])] += 1
            cnt[(r[2], r[1])] += 1

        if (
            area != (maxX - minX) * (maxY - minY)
            or cnt[(minX, minY)] != 1
            or cnt[(minX, maxY)] != 1
            or cnt[(maxX, maxY)] != 1
            or cnt[(maxX, minY)] != 1
        ):
            return False

        del cnt[(minX, minY)], cnt[(minX, maxY)], cnt[(maxX, maxY)], cnt[(maxX, minY)]

        return all(c == 2 or c == 4 for c in cnt.values())

# 解法 2 · 哈希集合
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/391.%20Perfect%20Rectangle
class SolutionV2:
  def isRectangleCover(self, rectangles: list[list[int]]) -> bool:
    area = 0
    x1 = math.inf
    y1 = math.inf
    x2 = -math.inf
    y2 = -math.inf
    corners: set[tuple[int, int]] = set()

    for x, y, a, b in rectangles:
      area += (a - x) * (b - y)
      # 1. x1 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
      x1 = min(x1, x)
      y1 = min(y1, y)
      # 2. x2 是滚动维护的历史最大值。新候选 a 不能改进时保留原值。
      x2 = max(x2, a)
      y2 = max(y2, b)

      # the four points of the current rectangle
      for point in [(x, y), (x, b), (a, y), (a, b)]:
        if point in corners:
          corners.remove(point)
        else:
          corners.add(point)

    if len(corners) != 4:
      return False
    if ((x1, y1) not in corners or
        (x1, y2) not in corners or
        (x2, y1) not in corners or
            (x2, y2) not in corners):
      return False
    return area == (x2 - x1) * (y2 - y1)

Solution = SolutionV1
