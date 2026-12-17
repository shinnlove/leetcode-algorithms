# LeetCode 3394 · 判断网格图能否被切割成块 / Check if Grid can be Cut into Sections · Medium
# 配套笔记  ../LT_3394_排序与分治_判断网格图能否被切割成块.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[1,0,5,2],[0,2,2,4],[3,2,5,3],[0,4,4,5]]] → true
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1348
# https://leetcode.cn/problems/check-if-grid-can-be-cut-into-sections/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3394.Check%20if%20Grid%20can%20be%20Cut%20into%20Sections/README.md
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

# 解法 1 · 排序
# 矩形互不重叠，问能否用两条平行于轴的直线把它们切成三块非空。 $n$ 可达 $10^9$，只能看投影。 把每个矩形的左右（或上下）端点做成扫描线：起点 $+1$、终点 $-1$，相同坐标时终点优先，以便贴边处断开。 覆盖数回到 $0$ 就形成一条完整缝。横竖任一方向的缝不少于 $3$（两刀形成三块）即合法。
# 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3394.Check%20if%20Grid%20can%20be%20Cut%20into%20Sections/README.md
class SolutionV1:
    def countLineIntersections(self, coordinates: list[tuple[int, int]]) -> bool:
        lines = 0
        overlap = 0
        for value, marker in coordinates:
            if marker == 0:
                overlap -= 1
            else:
                overlap += 1

            if overlap == 0:
                lines += 1

        return lines >= 3

    def checkValidCuts(self, n: int, rectangles: list[list[int]]) -> bool:
        y_coordinates = []
        x_coordinates = []

        for rect in rectangles:
            # 样例 1 中的一步  rect=[1,0,5,2] → x1=1, y1=0, x2=5, y2=2。
            x1, y1, x2, y2 = rect
            y_coordinates.append((y1, 1))  # start
            y_coordinates.append((y2, 0))  # end

            x_coordinates.append((x1, 1))  # start
            x_coordinates.append((x2, 0))  # end

        # Sort by coordinate value, and for tie, put end (0) before start (1)
        y_coordinates.sort(key=lambda x: (x[0], x[1]))
        x_coordinates.sort(key=lambda x: (x[0], x[1]))

        return self.countLineIntersections(
            y_coordinates
        ) or self.countLineIntersections(x_coordinates)

Solution = SolutionV1
