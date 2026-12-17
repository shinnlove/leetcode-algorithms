# LeetCode 963 · 最小面积矩形 II / Minimum Area Rectangle II · Medium
# 配套笔记  ../LT_0963_数组与哈希_最小面积矩形_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,1],[1,0],[0,1]]] → 2.0
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1633
# https://leetcode.cn/problems/minimum-area-rectangle-ii/
# 哈希表 + 枚举、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0963.Minimum%20Area%20Rectangle%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/963.%20Minimum%20Area%20Rectangle%20II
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

# 解法 1 · 哈希表 + 枚举
# 求任意方向矩形的最小面积， $n≤ 50$，枚举三个顶点即可。以 $p_1$ 为直角顶点时，第四个顶点由两条边的向量和确定。 打包键 $x × 40001 + y$ 在坐标越出 $[0, 4 × 10^4]$ 后会与范围内的点重合，两条边的平方和也会超过 $2^{31}-1$。 坐标落在这个正方形内时键是唯一的，平方和放进 64 位整数才不会回绕。 因此第四点要同时落在范围内且键已存在，再用 64 位整数累加两条边的平方，最后开方得到面积。
# 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 为数组 points 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0963.Minimum%20Area%20Rectangle%20II/README.md
class SolutionV1:
    def minAreaFreeRect(self, points: list[list[int]]) -> float:
        s = {(x, y) for x, y in points}
        n = len(points)
        ans = inf
        for i in range(n):
            # 1. 样例 1 中的一步  points[0]=[1,2], i=0 → x1=1, y1=2。
            x1, y1 = points[i]
            for j in range(n):
                if j != i:
                    x2, y2 = points[j]
                    for k in range(j + 1, n):
                        if k != i:
                            x3, y3 = points[k]
                            x4 = x2 - x1 + x3
                            y4 = y2 - y1 + y3
                            if 0 <= x4 <= 40000 and 0 <= y4 <= 40000 and (x4, y4) in s:
                                v21 = (x2 - x1, y2 - y1)
                                v31 = (x3 - x1, y3 - y1)
                                if v21[0] * v31[0] + v21[1] * v31[1] == 0:
                                    w = sqrt(v21[0] ** 2 + v21[1] ** 2)
                                    h = sqrt(v31[0] ** 2 + v31[1] ** 2)
                                    # 2. ans 是滚动维护的历史最小值。新候选 w * h 不能改进时保留原值。
                                    ans = min(ans, w * h)
        return 0 if ans == inf else ans

# 解法 2 · 哈希计数
# 时间 O(n^6)，空间 O(n^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/963.%20Minimum%20Area%20Rectangle%20II
class SolutionV2:
  def minAreaFreeRect(self, points: list[list[int]]) -> float:
    ans = math.inf
    # For each A, B pair points, {hash(A, B): (ax, ay, bx, by)}.
    centerToPoints = collections.defaultdict(list)

    for ax, ay in points:
      for bx, by in points:
        center = ((ax + bx) / 2, (ay + by) / 2)
        centerToPoints[center].append((ax, ay, bx, by))

    def dist(px: int, py: int, qx: int, qy: int) -> float:
      return (px - qx)**2 + (py - qy)**2

    # For all pair points "that share the same center".
    for points in centerToPoints.values():
      for ax, ay, _, _ in points:
        for cx, cy, dx, dy in points:
          # AC is perpendicular to AD.
          # AC dot AD = (cx - ax, cy - ay) dot (dx - ax, dy - ay) == 0.
          if (cx - ax) * (dx - ax) + (cy - ay) * (dy - ay) == 0:
            squaredArea = dist(ax, ay, cx, cy) * dist(ax, ay, dx, dy)
            if squaredArea > 0:
              # ans 是滚动维护的历史最小值。新候选 squaredArea 不能改进时保留原值。
              ans = min(ans, squaredArea)

    return 0 if ans == math.inf else math.sqrt(ans)

Solution = SolutionV1



# 解法 3 · 排序、哈希计数、回溯
# 时间 O(n^2) ~ O(n^3)，空间 O(n^2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-area-rectangle-ii.cpp
# Time:  O(n^2) ~ O(n^3)
# Space: O(n^2)

import collections
import itertools


class SolutionV3(object):
    def minAreaFreeRect(self, points):
        """
        :type points: List[List[int]]
        :rtype: float
        """
        # 1. 直接重排 points 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        points.sort()
        points = [complex(*z) for z in points]
        lookup = collections.defaultdict(list)
        for P, Q in itertools.combinations(points, 2):
            lookup[P-Q].append((P+Q) / 2)

        result = float("inf")
        for A, candidates in lookup.items():
            for P, Q in itertools.combinations(candidates, 2):
                if A.real * (P-Q).real + A.imag * (P-Q).imag == 0.0:
                    # 2. result 是滚动维护的历史最小值。新候选 abs(A) * abs(P-Q) 不能改进时保留原值。
                    result = min(result, abs(A) * abs(P-Q))
        return result if result < float("inf") else 0.0
