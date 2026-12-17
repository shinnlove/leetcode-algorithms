# LeetCode 84 · 柱状图中最大的矩形 / Largest Rectangle in Histogram · Hard
# 配套笔记  ../LT_0084_栈与队列_柱状图中最大的矩形.md
# 单调栈确定每根柱子能扩展的范围。
# 手算样例 1（参数列表 → 参考结果）  [[2,1,5,6,2,3]] → 10
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #88
# https://leetcode.cn/problems/largest-rectangle-in-histogram/
# 单调栈、分治 (线段树)、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0084.Largest%20Rectangle%20in%20Histogram/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-rectangle-in-histogram.md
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
# 若枚举左右边界 $[l, r]$，高度取区间最小值，面积为 $(r - l + 1) × min$，时间复杂度为 $O(n^2)$。 $n ≤ 10^5$，无法通过。 可以改换枚举对象：以第 $i$ 根柱作为矩形的最矮柱，宽度就是它向左右延伸到第一根更矮柱之间的距离。求每个位置「左右两侧最近的更小值」，适合用单调栈：栈中下标对应的高度单调递增，遇到更矮的柱便弹出，同时得到被弹柱的右边界，栈顶即为左边界。每根柱入栈、出栈各一次，线性即可扫完。 我们可以枚举每根柱子的高度 $h$ 作为矩形的高度，利用单调栈，向左右两边找第一个高度小于 $h$ 的下标 $left_i$, $right_i$。那么此时矩形面积为 $h × (right_i-left_i-1)$，求最大值即可。 单调栈常见模型：找出每个数左/右边离它最近的且比它大/小的数。模板：
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示 heights 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0084.Largest%20Rectangle%20in%20Histogram/README.md
class SolutionV1:
    def largestRectangleArea(self, heights: list[int]) -> int:
        n = len(heights)
        stk = []
        # 1. 样例 1 中的一步  n=6 → left=[-1,-1,-1,-1,-1,-1]。
        left = [-1] * n
        right = [n] * n
        for i, h in enumerate(heights):
            # 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and heights[stk[-1]] >= h:
                right[stk[-1]] = i
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        return max(h * (right[i] - left[i] - 1) for i, h in enumerate(heights))

# 解法 2 · 分治 (线段树)
# A large rectangle in the histogram must have some bar as its shortest bar. If we know the index of the minimum height bar in any range, then: - The largest rectangle that uses that bar as the limiting height spans the entire range. - Anything larger must lie entirely on the left or entirely on the right of that bar. So we can solve the problem with a divide and conquer idea: 1. In a given range `[L, R]`, find the index of t…
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-rectangle-in-histogram.md
class MinIdx_SegtreeV2:
    def __init__(self, N, A):
        self.n = N
        self.INF = int(1e9)
        self.A = A
        while (self.n & (self.n - 1)) != 0:
            self.A.append(self.INF)
            self.n += 1
        self.tree = [0] * (2 * self.n)
        self.build()

    def build(self):
        for i in range(self.n):
            self.tree[self.n + i] = i
        for j in range(self.n - 1, 0, -1):
            a = self.tree[j << 1]
            b = self.tree[(j << 1) + 1]
            if self.A[a] <= self.A[b]:
                self.tree[j] = a
            else:
                self.tree[j] = b

    def update(self, i, val):
        self.A[i] = val
        j = (self.n + i) >> 1
        # 边界自测  令 j 恰好等于 1，仍会进入循环体。若改变比较符号，最小反例是什么？
        while j >= 1:
            a = self.tree[j << 1]
            b = self.tree[(j << 1) + 1]
            if self.A[a] <= self.A[b]:
                self.tree[j] = a
            else:
                self.tree[j] = b
            j >>= 1

    def query(self, ql, qh):
        return self._query(1, 0, self.n - 1, ql, qh)

    def _query(self, node, l, h, ql, qh):
        if ql > h or qh < l:
            return self.INF
        if l >= ql and h <= qh:
            return self.tree[node]
        a = self._query(node << 1, l, (l + h) >> 1, ql, qh)
        b = self._query((node << 1) + 1, ((l + h) >> 1) + 1, h, ql, qh)
        if a == self.INF:
            return b
        if b == self.INF:
            return a
        return a if self.A[a] <= self.A[b] else b

class SolutionV2:
    def getMaxArea(self, heights, l, r, st):
        if l > r:
            return 0
        if l == r:
            return heights[l]
        minIdx = st.query(l, r)
        return max(max(self.getMaxArea(heights, l, minIdx - 1, st),
                       self.getMaxArea(heights, minIdx + 1, r, st)),
                   (r - l + 1) * heights[minIdx])

    def largestRectangleArea(self, heights):
        n = len(heights)
        st = MinIdx_SegtreeV2(n, heights)
        return self.getMaxArea(heights, 0, n - 1, st)

# 解法 3 · 枚举所有候选
# For every bar, we try to treat it as the shortest bar in the rectangle. To find how wide this rectangle can extend, we look left and right until we hit a bar shorter than the current one. The width between these two boundaries gives the largest rectangle where this bar is the limiting height. We repeat this for every bar and keep track of the maximum rectangle found.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-rectangle-in-histogram.md
class SolutionV3:
    def largestRectangleArea(self, heights: List[int]) -> int:
        n = len(heights)
        maxArea = 0

        for i in range(n):
            height = heights[i]

            rightMost = i + 1
            while rightMost < n and heights[rightMost] >= height:
                rightMost += 1

            leftMost = i
            while leftMost >= 0 and heights[leftMost] >= height:
                leftMost -= 1

            rightMost -= 1
            leftMost += 1
            maxArea = max(maxArea, height * (rightMost - leftMost + 1))
        return maxArea

Solution = SolutionV1
