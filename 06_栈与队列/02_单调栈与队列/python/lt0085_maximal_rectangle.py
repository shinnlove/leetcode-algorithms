# LeetCode 85 · 最大矩形 / Maximal Rectangle · Hard
# 配套笔记  ../LT_0085_栈与队列_最大矩形.md
# 把每一行累积高度转成柱状图问题。
# 手算样例 1（参数列表 → 参考结果）  [[["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]] → 6
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #369
# https://leetcode.cn/problems/maximal-rectangle/
# 单调栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0085.Maximal%20Rectangle/README.md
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

# 解法 1 · 单调栈
# 若枚举矩形的左上、右下两个角点，再检查内部是否全为 $1$，时间复杂度为 $O(m^2 n^2)$。 $m, n ≤ 200$，无法通过。 同一片区域会被反复检查。注意到：固定底边所在行 $i$ 后，第 $j$ 列向上连续 $1$ 的个数，恰好是一根柱子的高度。因此每一行都可以化成一道「柱状图中最大的矩形」，而后者已由第 84 题用单调栈在线性时间内解决。 为此我们逐行维护 $heights[j]$：当前格为 $1$ 则高度加一，为 $0$ 则清零，再对当前直方图求最大矩形。总时间 $O(mn)$。 我们把每一行视为柱状图的底部，对每一行求柱状图的最大面积即可。 具体地，我们维护一个与矩阵列数相同的数组 $heights$，其中 $heights[j]$ 表示以当前行为底部、以第 $j$ 列为高度的柱子的高度。对于每一行，我们遍历每一列： - 如果当前元素为 '1'，则将 $heights[j]$ 加 $1$。
# 时间复杂度 O(mn)。其中 m 表示 matrix 的行数， n 表示 matrix 的列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0085.Maximal%20Rectangle/README.md
class SolutionV1:
    def maximalRectangle(self, matrix: list[list[str]]) -> int:
        # 1. 样例 1 中的一步  matrix[0]=["1","0","1","0","0"] → heights=[0,0,0,0,0]。
        heights = [0] * len(matrix[0])
        ans = 0
        for row in matrix:
            for j, v in enumerate(row):
                if v == "1":
                    heights[j] += 1
                else:
                    heights[j] = 0
            # 2. ans 是滚动维护的历史最大值。新候选 self.largestRectangleArea(heights) 不能改进时保留原值。
            ans = max(ans, self.largestRectangleArea(heights))
        return ans

    def largestRectangleArea(self, heights: list[int]) -> int:
        n = len(heights)
        stk = []
        left = [-1] * n
        right = [n] * n
        for i, h in enumerate(heights):
            # 3. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and heights[stk[-1]] >= h:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        for i in range(n - 1, -1, -1):
            h = heights[i]
            while stk and heights[stk[-1]] >= h:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)
        return max(h * (right[i] - left[i] - 1) for i, h in enumerate(heights))

Solution = SolutionV1



# 解法 2 · 反转顺序实现
# 时间 O(m * n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximal-rectangle.cpp

class SolutionV2(object):
    def maximalRectangle(self, matrix):
        """
        :type matrix: List[List[str]]
        :rtype: int
        """
        if not matrix:
            return 0

        result = 0
        m = len(matrix)
        n = len(matrix[0])
        L = [0 for _ in range(n)]
        H = [0 for _ in range(n)]
        R = [n for _ in range(n)]

        for i in range(m):
            left = 0
            for j in range(n):
                if matrix[i][j] == '1':
                    L[j] = max(L[j], left)
                    H[j] += 1
                else:
                    L[j] = 0
                    H[j] = 0
                    R[j] = n
                    left = j + 1

            right = n
            for j in reversed(range(n)):
                if matrix[i][j] == '1':
                    R[j] = min(R[j], right)
                    # result 是滚动维护的历史最大值。新候选 H[j] * (R[j] - L[j]) 不能改进时保留原值。
                    result = max(result, H[j] * (R[j] - L[j]))
                else:
                    right = j

        return result

