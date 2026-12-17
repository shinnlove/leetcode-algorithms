# LeetCode 836 · 矩形重叠 / Rectangle Overlap · Easy
# 配套笔记  ../LT_0836_数学与数论_矩形重叠.md
# 手算样例 1（参数列表 → 参考结果）  [[0,0,2,2],[1,1,3,3]] → true
# 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
# 20_数学与数论 / 02_几何 · 全局 #523
# https://leetcode.cn/problems/rectangle-overlap/
# 判断不重叠的情况
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0836.Rectangle%20Overlap/README.md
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

# 解法 1 · 判断不重叠的情况
# 判断两个轴对齐矩形是否有正面积相交。直接描述相交区域的边界较繁，补集更干净：上下错开或左右错开则不相交。 四个不等式任一成立即分离，对其取反便得到重叠判定。题目保证矩形面积非零，无需处理退化边。 我们记矩形 $rec1$ 的坐标点为 $(x_1, y_1, x_2, y_2)$，矩形 $rec2$ 的坐标点为 $(x_3, y_3, x_4, y_4)$。 那么当满足以下任一条件时，矩形 $rec1$ 和 $rec2$ 不重叠： - 满足 $y_3 ≥ y_2$，即 $rec2$ 在 $rec1$ 的上方； - 满足 $y_4 ≤ y_1$，即 $rec2$ 在 $rec1$ 的下方； - 满足 $x_3 ≥ x_2$，即 $rec2$ 在 $rec1$ 的右方； - 满足 $x_4 ≤ x_1$，即 $rec2$ 在 $rec1$ 的左方。 当以上条件都不满足时，矩形 $rec1$ 和 $rec2$ 重叠。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0836.Rectangle%20Overlap/README.md
class SolutionV1:
    def isRectangleOverlap(self, rec1: list[int], rec2: list[int]) -> bool:
        # 样例 1 中的一步  rec1=[0,0,2,2] → x1=0, y1=0, x2=2, y2=2。
        x1, y1, x2, y2 = rec1
        x3, y3, x4, y4 = rec2
        return not (y3 >= y2 or y4 <= y1 or x3 >= x2 or x4 <= x1)

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/rectangle-overlap.cpp
# Time:  O(1)
# Space: O(1)

class SolutionV2(object):
    def isRectangleOverlap(self, rec1, rec2):
        """
        :type rec1: List[int]
        :type rec2: List[int]
        :rtype: bool
        """
        def intersect(p_left, p_right, q_left, q_right):
            return max(p_left, q_left) < min(p_right, q_right)

        return (intersect(rec1[0], rec1[2], rec2[0], rec2[2]) and
                intersect(rec1[1], rec1[3], rec2[1], rec2[3]))

