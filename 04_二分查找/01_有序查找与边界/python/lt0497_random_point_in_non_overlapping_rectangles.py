# LeetCode 497 · 非重叠矩形中的随机点 / Random Point in Non-overlapping Rectangles · Medium
# 配套笔记  ../LT_0497_二分查找_非重叠矩形中的随机点.md
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1642
# https://leetcode.cn/problems/random-point-in-non-overlapping-rectangles/
# 前缀和 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0497.Random%20Point%20in%20Non-overlapping%20Rectangles/README.md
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

# 解法 1 · 前缀和 + 二分查找
# 在若干不重叠矩形的整数点上均匀采样。若先等概率选矩形再选点，小矩形被抽中的机会过大。 按格子数做前缀和，在 $[1,total]$ 上均匀取 $v$，二分定位矩形，再在该矩形内均匀取整点。 前缀和把「按面积加权」变成一次二分。矩形不重叠保证每个整点只属于一个矩形。
# R 个互不重叠矩形。面积前缀和建表 O(R)，每次在累计面积中二分 O(log(R+1))，表占 O(R)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0497.Random%20Point%20in%20Non-overlapping%20Rectangles/README.md
class SolutionV1:
    def __init__(self, rects: list[list[int]]):
        self.rects = rects
        self.s = [0] * len(rects)
        for i, (x1, y1, x2, y2) in enumerate(rects):
            self.s[i] = self.s[i - 1] + (x2 - x1 + 1) * (y2 - y1 + 1)

    def pick(self) -> list[int]:
        v = random.randint(1, self.s[-1])
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        idx = bisect_left(self.s, v)
        x1, y1, x2, y2 = self.rects[idx]
        return [random.randint(x1, x2), random.randint(y1, y2)]


# Your SolutionV1 object will be instantiated and called as such:
# obj = SolutionV1(rects)
# param_1 = obj.pick()

Solution = SolutionV1



# 解法 2 · 二分查找、前缀和
# 时间 Constructor: O(n) pick(): O(log n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/497.%20Random%20Point%20in%20Non-overlapping%20Rectangles
class SolutionV2:
  def __init__(self, rects: list[list[int]]):
    self.rects = rects
    self.areas = list(itertools.accumulate(
        [(x2 - x1 + 1) * (y2 - y1 + 1) for x1, y1, x2, y2 in rects]))

  def pick(self) -> list[int]:
    # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
    index = bisect_right(self.areas, random.randint(0, self.areas[-1] - 1))
    x1, y1, x2, y2 = self.rects[index]
    return [random.randint(x1, x2), random.randint(y1, y2)]
