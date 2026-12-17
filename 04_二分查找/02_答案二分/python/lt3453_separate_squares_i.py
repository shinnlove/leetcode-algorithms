# LeetCode 3453 · 分割正方形 I / Separate Squares I · Medium
# 配套笔记  ../LT_3453_二分查找_分割正方形_I.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,0,1],[2,2,1]]] → 1.0
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #617
# https://leetcode.cn/problems/separate-squares-i/
# 二分查找、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3453.Separate%20Squares%20I/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3453.%20Separate%20Squares%20I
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

# 解法 1 · 二分查找
# 要用水平线把正方形总面积二等分。面积随切割线高度单调增加，总面积 $≤ 10^{12}$，坐标很大，离散枚举高度不可行。 实数域上的单调性适合二分。判定函数计算直线 $y=y_1$ 以下被切到的面积是否已达一半。 对每个正方形，若底边低于 $y_1$，贡献边长乘以切入深度（不超过边长）。二分至误差 $10^{-5}$，返回右端。 根据题意，我们需要找到一个水平线，使得该线以上正方形的总面积等于该线以下正方形的总面积。由于随着 $y$ 坐标的增加，线以下的面积会增加，线以上的面积会减少，因此我们可以使用二分查找来找到这个水平线的 $y$ 坐标。 我们定义二分查找的左边界 $l = 0$，右边界 $r = max(y_i + l_i)$，即所有正方形的最高点。然后我们计算中间点 $mid = (l + r) / 2$，并计算该水平线以下的面积。如果该面积大于等于总面积的一半，则说明我们需要向下移动右边界 $r$，否则向上移动左边界 $l$。
# 时间复杂度 O(n log(M × U))，空间复杂度 O(1)。其中 n 是正方形的数量，而 M = 10^5, U = max(y_i + l_i)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3453.Separate%20Squares%20I/README.md
class SolutionV1:
    def separateSquares(self, squares: list[list[int]]) -> float:
        def check(y1: float) -> bool:
            t = 0
            for _, y, l in squares:
                if y < y1:
                    # 1. 样例 1 中的一步  t=0, l=1, y1=1.5 → t=1。
                    t += l * min(y1 - y, l)
            return t >= s / 2

        s = sum(a[2] * a[2] for a in squares)
        l, r = 0, max(a[1] + a[2] for a in squares)
        eps = 1e-5
        while r - l > eps:
            # 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (l + r) / 2
            if check(mid):
                # 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid
            else:
                l = mid
        return r

# 解法 2 · 排序
# 时间 O(sort)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3453.%20Separate%20Squares%20I
class SolutionV2:
  def separateSquares(self, squares: list[list[int]]) -> float:
    halfArea = sum((l**2 for _, _, l in squares)) / 2
    events = sorted([(y, True, l) for _, y, l in squares] +
                    [(y + l, False, l) for _, y, l in squares])
    area = 0
    width = 0
    prevY = 0

    for y, isStart, l in events:
      areaGain = width * (y - prevY)
      if area + areaGain >= halfArea:
        return prevY + (halfArea - area) / width
      area += areaGain
      width += l if isStart else -l
      prevY = y

Solution = SolutionV1
