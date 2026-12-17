# LeetCode 3643 · 垂直翻转子矩阵 / Flip Square Submatrix Vertically · Easy
# 配套笔记  ../LT_3643_双指针_垂直翻转子矩阵.md
# 手算样例 2（参数列表 → 参考结果）  [[[3,4,2,3],[2,3,4,2]],0,2,2] → [[3,4,4,2],[2,3,2,3]]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1680
# https://leetcode.cn/problems/flip-square-submatrix-vertically/
# 模拟、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3643.Flip%20Square%20Submatrix%20Vertically/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/a/README.md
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

# 解法 1 · 模拟
# 只需把以 $(x,y)$ 为左上角、边长 $k$ 的正方形沿水平中线对换行。 $k≤ 50$，原地交换即可。 对 $i\in [x,x+⌊ k/2⌋)$，与对称行 $x+k-1-(i-x)$ 交换 $[y,y+k)$ 上的元素。 列方向不移动，故内层只扫正方形的列区间。
# 时间复杂度 O(k^2)，空间复杂度 O(1)。其中 k 是子矩阵的边长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3643.Flip%20Square%20Submatrix%20Vertically/README.md
class SolutionV1:
    def reverseSubmatrix(
        self, grid: list[list[int]], x: int, y: int, k: int
    ) -> list[list[int]]:
        for i in range(x, x + k // 2):
            # 样例 1 中的一步  x=1, k=3, i=1 → i2=3。
            i2 = x + k - 1 - (i - x)
            for j in range(y, y + k):
                grid[i][j], grid[i2][j] = grid[i2][j], grid[i][j]
        return grid

# 解法 2 · 双指针
# 时间复杂度：O(k^2)。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/462/a/README.md
class SolutionV2:
    def reverseSubmatrix(self, grid: List[List[int]], x: int, y: int, k: int) -> List[List[int]]:
        l, r = x, x + k - 1
        # 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while l < r:
            grid[l][y: y + k], grid[r][y: y + k] = grid[r][y: y + k], grid[l][y: y + k]
            l += 1
            r -= 1
        return grid

Solution = SolutionV1
