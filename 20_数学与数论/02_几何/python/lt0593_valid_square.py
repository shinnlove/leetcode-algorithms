# LeetCode 593 · 有效的正方形 / Valid Square · Medium
# 配套笔记  ../LT_0593_数学与数论_有效的正方形.md
# 手算样例 1（参数列表 → 参考结果）  [[0,0],[1,1],[1,0],[0,1]] → true
# 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
# 20_数学与数论 / 02_几何 · 全局 #868
# https://leetcode.cn/problems/valid-square/
# 数学、哈希集合、回溯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0593.Valid%20Square/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/593.%20Valid%20Square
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

# 解法 1 · 数学
# 四点能否构成正方形：四边相等且邻边垂直，或等价地任意三点都是等腰直角三角形。枚举排列再判断 quadrilateral 较繁。 对每三个点检查三条边是否满足两边相等且勾股（并排除零边长）。四个三点组都成立则四点构成正方形。用平方距离避免开方。 若任选三个点，都能构成等腰直角三角形，说明是有效的正方形。
# 时间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0593.Valid%20Square/README.md
class SolutionV1:
    def validSquare(
        self, p1: list[int], p2: list[int], p3: list[int], p4: list[int]
    ) -> bool:
        def check(a, b, c):
            (x1, y1), (x2, y2), (x3, y3) = a, b, c
            # 样例 1 中的一步  x1=0, x2=1, y1=0 → d1=2。
            d1 = (x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2)
            d2 = (x1 - x3) * (x1 - x3) + (y1 - y3) * (y1 - y3)
            d3 = (x2 - x3) * (x2 - x3) + (y2 - y3) * (y2 - y3)
            return any(
                [
                    d1 == d2 and d1 + d2 == d3 and d1,
                    d2 == d3 and d2 + d3 == d1 and d2,
                    d1 == d3 and d1 + d3 == d2 and d1,
                ]
            )

        return (
            check(p1, p2, p3)
            and check(p2, p3, p4)
            and check(p1, p3, p4)
            and check(p1, p2, p4)
        )

# 解法 2 · 哈希集合、回溯
# 时间 O(4^2) = O(1)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/593.%20Valid%20Square
class SolutionV2:
  def validSquare(
      self,
      p1: list[int],
      p2: list[int],
      p3: list[int],
      p4: list[int],
  ) -> bool:
    def dist(p1: list[int], p2: list[int]) -> int:
      return (p1[0] - p2[0])**2 + (p1[1] - p2[1])**2

    distSet = set([dist(*pair)
                   for pair in list(
                       itertools.combinations([p1, p2, p3, p4], 2))])
    return 0 not in distSet and len(distSet) == 2

Solution = SolutionV1



# 解法 3 · 哈希集合
# 数学问题还得数学好才行。我们想一想，肯定要按照边来判断。一个四边形有6条边，如果是正方形的话需要满足，4条相等的短边，以及两边相等的对角线边。 所以我们计算一下边的长度，然后判断一下是否只有两类边即可。注意四边形没有长度为0的边。
# 时间复杂度是O(1)，空间复杂度是O(1).
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/593.%20Valid%20Square%20%E6%9C%89%E6%95%88%E7%9A%84%E6%AD%A3%E6%96%B9%E5%BD%A2.md
class SolutionV3(object):
    def validSquare(self, p1, p2, p3, p4):
        """
        :type p1: List[int]
        :type p2: List[int]
        :type p3: List[int]
        :type p4: List[int]
        :rtype: bool
        """
        def d(point1, point2):
            return (point1[0] - point2[0]) ** 2 + (point1[1] - point2[1]) ** 2
        s = set([d(p1, p2), d(p1, p3), d(p1, p4), d(p2, p3), d(p2, p4), d(p3, p4)])
        return 0 not in s and len(s) == 2
