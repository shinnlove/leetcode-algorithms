# LeetCode 885 · 螺旋矩阵 III / Spiral Matrix III · Medium
# 配套笔记  ../LT_0885_矩阵与模拟_螺旋矩阵_III.md
# 手算样例 1（参数列表 → 参考结果）  [1,4,0,0] → [[0,0],[0,1],[0,2],[0,3]]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1692
# https://leetcode.cn/problems/spiral-matrix-iii/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0885.Spiral%20Matrix%20III/README.md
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

# 解法 1 · 逐项维护状态
# 从给定起点按东、南、西、北螺旋走遍网格。步长模式为 $1,1,2,2,3,3,\ldots$，网格至多 $100× 100$，模拟即可。 按方向与当前步长前进，落在界内则记录。走完东南后步长加一，走完西北后再加一。收集满 $rows· cols$ 个点即停。
# 设远角与起点最大切比雪夫距离为 R，螺旋行走 O(R²)，除返回坐标外辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0885.Spiral%20Matrix%20III/README.md
class SolutionV1:
    def spiralMatrixIII(
        self, rows: int, cols: int, rStart: int, cStart: int
    ) -> list[list[int]]:
        # 样例 1 中的一步  rStart=0, cStart=0 → ans=[[0,0]]。
        ans = [[rStart, cStart]]
        if rows * cols == 1:
            return ans
        k = 1
        while True:
            for dr, dc, dk in [[0, 1, k], [1, 0, k], [0, -1, k + 1], [-1, 0, k + 1]]:
                for _ in range(dk):
                    rStart += dr
                    cStart += dc
                    if 0 <= rStart < rows and 0 <= cStart < cols:
                        ans.append([rStart, cStart])
                        if len(ans) == rows * cols:
                            return ans
            k += 2

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 这个题目和普通的矩阵遍历的区别就是，它可以走到矩阵的外边。但这也降低了难度。 既然如此，那么我们就完全可以直接按照自己的步骤去走就行，当走到矩阵内部的时候，才去添加到结果之中。 所以，使用了一个生成器，每次就生成下一步走到哪了，不考虑外界条件。然后调用这个生成器，判断是否在矩阵之中并且是否所有的位置都已经遍历了。 代码如下：
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/885.%20Spiral%20Matrix%20III%20%E8%9E%BA%E6%97%8B%E7%9F%A9%E9%98%B5%20III.md
class SolutionV2(object):
    def spiralMatrixIII(self, R, C, r0, c0):
        """
        :type R: int
        :type C: int
        :type r0: int
        :type c0: int
        :rtype: List[List[int]]
        """
        def nxt(r, c):
            step = 1
            yield (r, c)
            while True:
                for _ in range(step):
                    c += 1
                    yield (r, c)
                for _ in range(step):
                    r += 1
                    yield (r, c)
                step += 1
                for _ in range(step):
                    c -= 1
                    yield (r, c)
                for _ in range(step):
                    r -= 1
                    yield (r, c)
                step += 1
        ans = []
        for r, c in nxt(r0, c0):
            if 0 <= r < R and 0 <= c < C:
                ans.append([r, c])
            if len(ans) == R * C:
                break
        return ans
