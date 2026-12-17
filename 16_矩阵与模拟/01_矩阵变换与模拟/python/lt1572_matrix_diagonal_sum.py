# LeetCode 1572 · 矩阵对角线元素的和 / Matrix Diagonal Sum · Easy
# 配套笔记  ../LT_1572_矩阵与模拟_矩阵对角线元素的和.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → 25
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #798
# https://leetcode.cn/problems/matrix-diagonal-sum/
# 逐行遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1572.Matrix%20Diagonal%20Sum/README.md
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

# 解法 1 · 逐行遍历
# 求方阵主副对角线之和，中心在奇数阶时会被加两次。 $n$ 不大，按行各取两个对角元即可，注意中心只加一次。 第 $i$ 行主对角为 $row[i]$，副对角为 $row[n-i-1]$。当 $j=i$ 时只累加一个；否则两个都加。一遍行扫描完成。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是矩阵的行数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1572.Matrix%20Diagonal%20Sum/README.md
class SolutionV1:
    def diagonalSum(self, mat: list[list[int]]) -> int:
        ans = 0
        n = len(mat)
        for i, row in enumerate(mat):
            # 样例 1 中的一步  n=3, i=0 → j=2。
            j = n - i - 1
            ans += row[i] + (0 if j == i else row[j])
        return ans

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# The matrix has two diagonals: the primary diagonal (top-left to bottom-right) and the secondary diagonal (top-right to bottom-left). We can collect elements from both diagonals by reversing each row after processing the primary diagonal, then processing it again. The center element appears on both diagonals for odd-sized matrices, so we subtract it once to avoid double-counting.
# 时间: O(n ^ 2) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matrix-diagonal-sum.md
class SolutionV2:
    def diagonalSum(self, mat: List[List[int]]) -> int:
        n = len(mat)

        def helper(matrix):
            res = 0
            for i in range(n):
                for j in range(n):
                    if i == j:
                        # 本轮对 res 的贡献是 matrix[i][j]。手推时保留累加前后的两个值，检查是否多算了一次。
                        res += matrix[i][j]
                matrix[i].reverse()
            return res

        return helper(mat) + helper(mat) - (mat[n // 2][n // 2] if n & 1 else 0)
