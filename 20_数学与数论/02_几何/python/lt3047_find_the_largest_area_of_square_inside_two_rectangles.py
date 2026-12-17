# LeetCode 3047 · 求交集区域内的最大正方形面积 / Find the Largest Area of Square Inside Two Rectangles · Medium
# 配套笔记  ../LT_3047_数学与数论_求交集区域内的最大正方形面积.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,2],[3,1]],[[3,3],[4,4],[6,6]]] → 1
# 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
# 20_数学与数论 / 02_几何 · 全局 #1296
# https://leetcode.cn/problems/find-the-largest-area-of-square-inside-two-rectangles/
# 枚举、优化前
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3047.Find%20the%20Largest%20Area%20of%20Square%20Inside%20Two%20Rectangles/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/386/b/README.md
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

# 解法 1 · 枚举
# $n ≤ 10^3$ 个矩形，正方形必须完全落在某两个矩形的交集内。边长受交集宽高的较小者限制。 两矩形交集的宽高可 $O(1)$ 算出，枚举所有矩形对并取 $min(w,h)^2$ 的最大值即可。 无正面积交集时贡献为 $0$。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是矩形的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3047.Find%20the%20Largest%20Area%20of%20Square%20Inside%20Two%20Rectangles/README.md
class SolutionV1:
    def largestSquareArea(
        self, bottomLeft: list[list[int]], topRight: list[list[int]]
    ) -> int:
        ans = 0
        for ((x1, y1), (x2, y2)), ((x3, y3), (x4, y4)) in combinations(
            zip(bottomLeft, topRight), 2
        ):
            # 1. 样例 1 中的一步  x2=3, x4=4, x1=1 → w=1。
            w = min(x2, x4) - max(x1, x3)
            h = min(y2, y4) - max(y1, y3)
            e = min(w, h)
            if e > 0:
                # 2. ans 是滚动维护的历史最大值。新候选 e * e 不能改进时保留原值。
                ans = max(ans, e * e)
        return ans

# 解法 2 · 优化前
# 枚举从 $n$ 个矩形中选出两个矩形。 如果两个矩形有交集，那么交集也是矩形。 求出这个交集矩形的左下角和右上角，就可以算出交集矩形的长和宽。 - 左下角横坐标：两个矩形左下角横坐标的最大值。 - 左下角纵坐标：两个矩形左下角纵坐标的最大值。 - 右上角横坐标：两个矩形右上角横坐标的最小值。 - 右上角纵坐标：两个矩形右上角纵坐标的最小值。 长和宽的最小值，就是能放入交集区域的正方形的最大边长 $side$。 最大的 $side$ 的平方（正方形面积）即为答案。
# 时间复杂度：O(n^2)，其中 n 是 bottomLeft 的长度。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/386/b/README.md
class SolutionV2:
    def largestSquareArea(self, bottomLeft: List[List[int]], topRight: List[List[int]]) -> int:
        max_side = 0
        for i, ((bx, by), (tx, ty)) in enumerate(zip(bottomLeft, topRight)):
            for j in range(i):
                bx2, by2 = bottomLeft[j]
                tx2, ty2 = topRight[j]
                width = min(tx, tx2) - max(bx, bx2)  # 右上横坐标 - 左下横坐标
                height = min(ty, ty2) - max(by, by2)  # 右上纵坐标 - 左下纵坐标
                side = min(width, height)
                # max_side 是滚动维护的历史最大值。新候选 side 不能改进时保留原值。
                max_side = max(max_side, side)
        return max_side ** 2

Solution = SolutionV1
