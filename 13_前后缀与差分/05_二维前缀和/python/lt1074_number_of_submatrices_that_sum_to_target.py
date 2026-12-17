# LeetCode 1074 · 元素和为目标值的子矩阵数量 / Number of Submatrices That Sum to Target · Hard
# 配套笔记  ../LT_1074_前后缀与差分_元素和为目标值的子矩阵数量.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1,0],[1,1,1],[0,1,0]],0] → 4
# 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
# 13_前后缀与差分 / 05_二维前缀和 · 全局 #774
# https://leetcode.cn/problems/number-of-submatrices-that-sum-to-target/
# 枚举上下边界 + 前缀和 + 哈希表、Two Dimensional 前缀和、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1074.Number%20of%20Submatrices%20That%20Sum%20to%20Target/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-submatrices-that-sum-to-target.md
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

# 解法 1 · 枚举上下边界 + 前缀和 + 哈希表
# 四重枚举子矩阵在 $100× 100$ 上为 $O(n^4)$，偏紧。固定上下边界后，每列压缩成一个数，问题变成「一维数组中和为 $target$ 的子数组个数」。 一维可用前缀和哈希：每加入 $x$ 就查询 $s-target$ 出现次数。上下边界 $O(n^2)$ 对，每对扫描一列。 累加所有边界对上 $f(col)$ 的返回值。 我们可以枚举矩阵的上下边界 $i$ 和 $j$，每次算出当前上下边界内每列的元素和，记为数组 $col$，然后问题就转换为如何在数组 $col$ 中寻找和为目标值 $target$ 的子数组个数。我们累加这些子数组的个数，就是题目要求的答案。 那么题目就变成了：给定一个数组 $nums$ 和目标值 $target$，计算有多少个子数组的和为 $target$，我们可以通过函数 $f(nums, target)$ 来求解。 函数 $f(nums, target)$ 的计算方法如下：
# 时间复杂度 O(m^2n)，空间复杂度 O(n)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1074.Number%20of%20Submatrices%20That%20Sum%20to%20Target/README.md
class SolutionV1:
    def numSubmatrixSumTarget(self, matrix: list[list[int]], target: int) -> int:
        def f(nums: list[int]) -> int:
            d = defaultdict(int)
            d[0] = 1
            cnt = s = 0
            for x in nums:
                # 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                s += x
                cnt += d[s - target]
                # 2. d 以 s 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                d[s] += 1
            return cnt

        m, n = len(matrix), len(matrix[0])
        ans = 0
        for i in range(m):
            col = [0] * n
            for j in range(i, m):
                for k in range(n):
                    col[k] += matrix[j][k]
                # 3. 本轮对 ans 的贡献是 f(col)。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += f(col)
        return ans

# 解法 2 · Two Dimensional 前缀和
# By precomputing a 2D prefix sum, any submatrix sum can be calculated in `O(1)` using inclusion-exclusion. We still enumerate all submatrix boundaries, but computing each sum is now constant time instead of proportional to the submatrix size.
# 时间: O(m ^ 2 * n ^ 2) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-submatrices-that-sum-to-target.md
class SolutionV2:
    def numSubmatrixSumTarget(self, matrix: List[List[int]], target: int) -> int:
        ROWS, COLS = len(matrix), len(matrix[0])
        sub_sum = [[0] * COLS for _ in range(ROWS)]

        for r in range(ROWS):
            for c in range(COLS):
                top = sub_sum[r - 1][c] if r > 0 else 0
                left = sub_sum[r][c - 1] if c > 0 else 0
                top_left = sub_sum[r - 1][c - 1] if min(r, c) > 0 else 0
                sub_sum[r][c] = matrix[r][c] + top + left - top_left

        res = 0
        for r1 in range(ROWS):
            for r2 in range(r1, ROWS):
                for c1 in range(COLS):
                    for c2 in range(c1, COLS):
                        top = sub_sum[r1 - 1][c2] if r1 > 0 else 0
                        left = sub_sum[r2][c1 - 1] if c1 > 0 else 0
                        top_left = sub_sum[r1 - 1][c1 - 1] if min(r1, c1) > 0 else 0
                        cur_sum = sub_sum[r2][c2] - top - left + top_left
                        if cur_sum == target:
                            # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                            res += 1
        return res

# 解法 3 · 枚举所有候选
# We consider every possible submatrix by fixing all four corners (top-left and bottom-right). For each submatrix, we sum all its elements and check if it equals the target. This is the most straightforward approach but very slow.
# 时间: O(m ^ 3 * n ^ 3) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-submatrices-that-sum-to-target.md
class SolutionV3:
    def numSubmatrixSumTarget(self, matrix: List[List[int]], target: int) -> int:
        ROWS, COLS = len(matrix), len(matrix[0])
        res = 0

        for r1 in range(ROWS):
            for r2 in range(r1, ROWS):
                for c1 in range(COLS):
                    for c2 in range(c1, COLS):
                        subSum = 0
                        for r in range(r1, r2 + 1):
                            for c in range(c1, c2 + 1):
                                subSum += matrix[r][c]

                        if subSum == target:
                            # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                            res += 1

        return res

Solution = SolutionV1
