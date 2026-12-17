# LeetCode 120 · 三角形最小路径和 / Triangle · Medium
# 配套笔记  ../LT_0120_动态规划_三角形最小路径和.md
# 三角形只需考虑两个相邻下层位置。
# 手算样例 1（参数列表 → 参考结果）  [[[2],[3,4],[6,5,7],[4,1,8,3]]] → 11
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #186
# https://leetcode.cn/problems/triangle/
# 动态规划、动态规划（空间优化）、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0120.Triangle/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/triangle.md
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
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 自顶向下每步只能走到下一行相邻位置，枚举路径的数量随行数指数增长。行数不大，但重叠子问题很多：从某格出发的最小路径只依赖它下方两个格子。 自底向上定义 $f[i][j]$ 为从该格走到最后一行的最小和，每个格子取下方左右的较小值再加自身，顶点 $f[0][0]$ 即答案。 我们定义 $f[i][j]$ 表示从三角形底部走到位置 $(i, j)$ 的最小路径和。这里的位置 $(i, j)$ 指的是三角形中第 $i$ 行第 $j$ 列（均从 $0$ 开始编号）的位置。那么我们有如下的状态转移方程： $$ f[i][j] = min(f[i + 1][j], f[i + 1][j + 1]) + triangle[i][j] $$ 答案即为 $f[0][0]$。
# 我们注意到，状态 f[i][j] 仅与状态 f[i + 1][j] 和状态 f[i + 1][j + 1] 有关，因此我们可以使用一维数组代替二维数组，将空间复杂度从 O(n^2) 降低至 O(n)。 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是三角形的行数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0120.Triangle/README.md
class SolutionV1:
    def minimumTotal(self, triangle: list[list[int]]) -> int:
        n = len(triangle)
        f = [[0] * (n + 1) for _ in range(n + 1)]
        for i in range(n - 1, -1, -1):
            for j in range(i + 1):
                # 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j] = min(f[i + 1][j], f[i + 1][j + 1]) + triangle[i][j]
        return f[0][0]

# 解法 2 · 动态规划（空间优化）
# 推演 f[j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一的 $f[i][j]$ 只依赖下一行。用一维数组从下往上覆盖，空间从 $O(n^2)$ 降到 $O(n)$，符合进阶要求。
# 我们注意到，状态 f[i][j] 仅与状态 f[i + 1][j] 和状态 f[i + 1][j + 1] 有关，因此我们可以使用一维数组代替二维数组，将空间复杂度从 O(n^2) 降低至 O(n)。 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是三角形的行数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0120.Triangle/README.md
class SolutionV2:
    def minimumTotal(self, triangle: list[list[int]]) -> int:
        n = len(triangle)
        f = [0] * (n + 1)
        for i in range(n - 1, -1, -1):
            for j in range(i + 1):
                # 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[j] = min(f[j], f[j + 1]) + triangle[i][j]
        return f[0]

# 解法 3 · 递归
# 以 dfs(row, col) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Starting from the top of the triangle, at each position we can move either directly down or diagonally down-right. We want to find the path from top to bottom with the minimum sum. This naturally leads to a recursive approach: from position `(row, col)`, we add the current value and recurse to both possible next positions, taking the minimum result. The base case is reaching past the bottom row, where we return `0`.
# 时间: O(2 ^ n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/triangle.md
class SolutionV3:
    def minimumTotal(self, triangle: List[List[int]]) -> int:
        def dfs(row, col):
            if row >= len(triangle):
                return 0
            return triangle[row][col] + min(dfs(row + 1, col), dfs(row + 1, col + 1))

        return dfs(0, 0)

Solution = SolutionV1
