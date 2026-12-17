# LeetCode 223 · 矩形面积 / Rectangle Area · Medium
# 配套笔记  ../LT_0223_数学与数论_矩形面积.md
# 两个矩形面积之和减交集，边界不交时交集为零。
# 手算样例 1（参数列表 → 参考结果）  [-3,0,3,4,0,-1,9,2] → 45
# 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
# 20_数学与数论 / 02_几何 · 全局 #502
# https://leetcode.cn/problems/rectangle-area/
# 计算重叠面积
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0223.Rectangle%20Area/README.md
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

# 解法 1 · 计算重叠面积
# 两矩形并面积等于各自面积之和减去重叠。重叠宽度为右边界较小者减去左边界较大者，高度同理；若为负则不相交。 为此先算两面积，再用 $max(width,0)×max(height,0)$ 扣掉重叠。 我们先计算出两个矩形各自的面积，记为 $a$ 和 $b$，然后计算重叠的宽度 $width$ 和高度 $height$，那么重叠的面积为 $max(width, 0) × max(height, 0)$，最后将 $a$, $b$ 和重叠面积相减即可。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0223.Rectangle%20Area/README.md
class SolutionV1:
    def computeArea(
        self,
        ax1: int,
        ay1: int,
        ax2: int,
        ay2: int,
        bx1: int,
        by1: int,
        bx2: int,
        by2: int,
    ) -> int:
        # 样例 1 中的一步  ax2=3, ax1=-3, ay2=4 → a=24。
        a = (ax2 - ax1) * (ay2 - ay1)
        b = (bx2 - bx1) * (by2 - by1)
        width = min(ax2, bx2) - max(ax1, bx1)
        height = min(ay2, by2) - max(ay1, by1)
        return a + b - max(height, 0) * max(width, 0)

Solution = SolutionV1



# 解法 2 · 排序
# 很好理解，总面积等于两个矩形的面积和 - 公共面积。实际上就是让我们求公共面积。 拿到两个矩形的问题，我一般都会先对坐标进行排序，这样的好处是可以使两者的位置相对固定，按照相对顺序的模式求解。排序的方式就是按照四个坐标对应关系去排。因为总的只有两个矩形，排序这步速度很快。 但是这个题并不需要排序也可以，因为求公共面积使用了最小最大值关系，所以没必要排序。事实上，排不排序这一步对时间没有影响，都是56ms，因此我建议还是排序。 公共面积等于``(min(C, G) - max(A, E)) × (min(D, H) - max(B, F))``，从图中很容易看出来。就不讲了。需要注意的是不能把两个直接相乘，因为当两个矩形不想交的时候，这两个部分可能都是负值，相乘得到了正值，误以为相交了，其实没有。所以需要一个判断。 !在这里插入图片描述
# 时间复杂度是O(1)，空间复杂度是O(1)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/200-299/223.%20Rectangle%20Area%20%E7%9F%A9%E5%BD%A2%E9%9D%A2%E7%A7%AF.md
class SolutionV2(object):
    def computeArea(self, A, B, C, D, E, F, G, H):
        """
        :type A: int
        :type B: int
        :type C: int
        :type D: int
        :type E: int
        :type F: int
        :type G: int
        :type H: int
        :rtype: int
        """
        points = [((A, B), (C, D)), ((E, F), (G, H))]
        # 直接重排 points 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        points.sort()
        ((A, B), (C, D)), ((E, F), (G, H)) = points
        area1 = (D - B) * (C - A)
        area2 = (H - F) * (G - E)
        x, y = (min(C, G) - max(A, E)), (min(D, H) - max(B, F))
        area = 0
        if x > 0 and y > 0:
            area = x * y
        return area1 + area2 - area
