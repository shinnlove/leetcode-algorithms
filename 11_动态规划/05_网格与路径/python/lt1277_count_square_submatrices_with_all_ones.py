# LeetCode 1277 · 统计全为 1 的正方形子矩阵 / Count Square Submatrices with All Ones · Medium
# 配套笔记  ../LT_1277_动态规划_统计全为_1_的正方形子矩阵.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1,1,1],[1,1,1,1],[0,1,1,1]]] → 15
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #521
# https://leetcode.cn/problems/count-square-submatrices-with-all-ones/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1277.Count%20Square%20Submatrices%20with%20All%20Ones/README.md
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

# 解法 1 · 动态规划
# 统计全 $1$ 正方形个数， $m,n ≤ 300$，枚举每个正方形 $O(n^3)$ 偏慢。以 $(i,j)$ 为右下角的最大边长受限于上、左、左上三个位置的边长。 $f[i][j]$ 为该边长，格子为 $1$ 时取三者最小再加一。每个这样的正方形贡献 $f[i][j]$ 个（边长 $1\ldots f$）。DP 把计数变成一遍填表。 我们定义 $f[i][j]$ 为以 $(i,j)$ 为右下角的正方形子矩阵的边长，初始时 $f[i][j] = 0$，答案为 $\sum_{i,j} f[i][j]$。 考虑 $f[i][j]$ 如何进行状态转移。 - 当 $matrix[i][j] = 0$ 时，有 $f[i][j] = 0$。 - 当 $matrix[i][j] = 1$ 时，状态 $f[i][j]$ 的值取决于其上、左、左上三个位置的值： - 如果 $i = 0$ 或 $j = 0$，则 $f[i][j] = 1$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1277.Count%20Square%20Submatrices%20with%20All%20Ones/README.md
class SolutionV1:
    def countSquares(self, matrix: list[list[int]]) -> int:
        m, n = len(matrix), len(matrix[0])
        # 1. 样例 1 中的一步  n=4, m=3 → f=[[0,0,0,0],[0,0,0,0],[0,0,0,0]]。
        f = [[0] * n for _ in range(m)]
        ans = 0
        for i, row in enumerate(matrix):
            for j, v in enumerate(row):
                if v == 0:
                    continue
                if i == 0 or j == 0:
                    f[i][j] = 1
                else:
                    # 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = min(f[i - 1][j - 1], f[i - 1][j], f[i][j - 1]) + 1
                ans += f[i][j]
        return ans

Solution = SolutionV1



# 解法 2 · 单调栈
# - 时间复杂度：$O(mn)$，其中 $m$ 和 $n$ 分别为 $matrix$ 的行数和列数。 - 空间复杂度：优化前 $O(mn)$，优化后 $O(1)$。 请先完成前置题目 85. 最大矩形，接着 我的题解 继续讲。 注：在宽度为 $w$ 的空间内，有 $w-k+1$ 个不同位置可以放边长为 $k$ 的正方形。 对于某个高为 $h$ 的柱子，设其对应的矩形底边长为 $w = heights[r] - heights[l] + 1$。其中 $heights[l]$ 是 $h$ 左侧的高度小于 $h$ 的最近柱子（没有则为 $0$），$heights[r]$ 是 $h$ 右侧的高度小于 $h$ 的最近柱子（没有则为 $n$）。 正方形边长下界为 $lower = max(heights[l], heights[r]) + 1$。 正方形边长上界为 $upper = min(h,w)$。
# 时间复杂度：O(mn)，其中 m 和 n 分别为 matrix 的行数和列数。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/165/c/1277.md
class SolutionV2:
    def solve(self, heights: List[int]) -> int:
        st = [-1]  # 哨兵：在栈中只有一个数的时候，栈顶的「下面那个数」是 -1，对应 left[i] = -1 的情况
        ans = 0
        for r, hr in enumerate(heights):
            while len(st) > 1 and heights[st[-1]] >= hr:
                h = heights[st.pop()]  # 矩形的高
                l = st[-1]  # 栈顶下面那个数就是 l
                w = r - l - 1
                upper = min(h, w)
                lower = (hr if l < 0 else max(heights[l], hr)) + 1
                if lower <= upper:
                    ans += (w * 2 + 2 - lower - upper) * (upper - lower + 1) // 2
            st.append(r)
        return ans

    def countSquares(self, matrix: List[List[int]]) -> int:
        heights = [0] * (len(matrix[0]) + 1)  # 末尾多一个 0，理由见我 84 题题解
        ans = 0
        for row in matrix:
            # 计算底边为 row 的柱子高度
            for j, x in enumerate(row):
                if x == 0:
                    heights[j] = 0  # 柱子高度为 0
                else:
                    heights[j] += 1  # 柱子高度加一
            # 本轮对 ans 的贡献是 self.solve(heights)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += self.solve(heights)
        return ans
