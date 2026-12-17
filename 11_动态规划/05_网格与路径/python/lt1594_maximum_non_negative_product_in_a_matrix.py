# LeetCode 1594 · 矩阵的最大非负积 / Maximum Non Negative Product in a Matrix · Medium
# 配套笔记  ../LT_1594_动态规划_矩阵的最大非负积.md
# 手算样例 1（参数列表 → 参考结果）  [[[-1,-2,-3],[-2,-3,-3],[-3,-3,-2]]] → -1
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #894
# https://leetcode.cn/problems/maximum-non-negative-product-in-a-matrix/
# 动态规划、DFS、记忆化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1594.Maximum%20Non%20Negative%20Product%20in%20a%20Matrix/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/207/c/1594.md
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
# 只能向右或向下，求路径乘积的最大非负值。网格含负数，最大乘积可能来自「最小（最负）乘积再乘一个负数」。只记最大值会漏掉这条通道。 对每个格子同时记录到达该格的最小积与最大积，由上方、左方的两个极值与当前值相乘更新。终点最大积若为负则返回 $-1$，否则取模。 我们定义一个三维数组 $f$，其中 $f[i][j][0]$ 和 $f[i][j][1]$ 分别表示从左上角 $(0, 0)$ 出发到达位置 $(i, j)$ 的路径中积的最小值和最大值。对于每个位置 $(i, j)$，我们可以从上方 $(i - 1, j)$ 或左方 $(i, j - 1)$ 转移过来，因此我们需要考虑这两条路径的积的最小值和最大值与当前单元格的值相乘后的结果。 最后，我们需要返回 $f[m - 1][n - 1][1]$ 对 $10^9 + 7$ 取余的结果，如果 $f[m - 1][n - 1][1]$ 小于 $0$，则返回 $-1$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1594.Maximum%20Non%20Negative%20Product%20in%20a%20Matrix/README.md
class SolutionV1:
    def maxProductPath(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        f = [[[0, 0] for _ in range(n)] for _ in range(m)]

        for i in range(m):
            for j in range(n):
                # 1. 样例 1 中的一步  grid[0][0]=-1, i=0, j=0 → x=-1。
                x = grid[i][j]
                if i == 0 and j == 0:
                    f[i][j][0] = x
                    f[i][j][1] = x
                    continue

                mn, mx = inf, -inf

                if i > 0:
                    a, b = f[i - 1][j]
                    # 2. mn 是滚动维护的历史最小值。新候选 a * x, b * x 不能改进时保留原值。
                    mn = min(mn, a * x, b * x)
                    mx = max(mx, a * x, b * x)

                if j > 0:
                    a, b = f[i][j - 1]
                    mn = min(mn, a * x, b * x)
                    # 3. mx 是滚动维护的历史最大值。新候选 a * x, b * x 不能改进时保留原值。
                    mx = max(mx, a * x, b * x)

                f[i][j][0], f[i][j][1] = mn, mx

        ans = f[m - 1][n - 1][1]
        mod = 10**9 + 7
        return -1 if ans < 0 else ans % mod

# 解法 2 · DFS、记忆化
# 1. 152. 乘积最大子数组，我的题解。 2. 64. 最小路径和，我的题解。 思路和 152 题是一样的，除了计算最大路径乘积，还要计算最小路径乘积（因为负负得正）。 定义 $dfs(i,j)$ 表示从左上角 $(0,0)$ 到 $(i,j)$ 的最小路径乘积以及最大路径乘积（$dfs$ 返回两个数）。 设 $x = grid[i][j]$。分类讨论如何到达 $(i,j)$： - 如果是从上边过来，那么必须先到达 $(i-1,j)$，我们需要知道从 $(0,0)$ 到 $(i-1,j)$ 的最小路径乘积 $mn$ 以及最大路径乘积 $mx$，这可以从 $dfs(i-1,j)$ 获取到。从左上角 $(0,0)$ 到 $(i,j)$ 的最小路径乘积为 $min(mn· x, mx· x)$，从左上角 $(0,0)$ 到 $(i,j)$ 的最大路径乘积为 $max(mn· x, mx· x)$。理由同 152 题。
# 时间复杂度：O(mn)，其中 m 和 n 分别是 grid 的行数和列数。由于每个状态只会计算一次，动态规划的时间复杂度 = 状态个数 × 单个状态的计算时间。本题状态个数等于 O(mn)，单个状态的计算时间为 O(1)，所以总的时间复杂度为 O(mn)。 空间复杂度：O(mn)。保存多少状态，就需要多少空间。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/207/c/1594.md
class SolutionV2:
    def maxProductPath(self, grid: List[List[int]]) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache  # 缓存装饰器，避免重复计算 dfs（一行代码实现记忆化）
        def dfs(i: int, j: int) -> Tuple[int, int]:
            x = grid[i][j]
            if i == j == 0:
                return x, x

            res_min, res_max = inf, -inf
            if i > 0:
                mn, mx = dfs(i - 1, j)
                res_min = min(mn * x, mx * x)
                res_max = max(mn * x, mx * x)
            if j > 0:
                mn, mx = dfs(i, j - 1)
                # 2. res_min 是滚动维护的历史最小值。新候选 mn * x, mx * x 不能改进时保留原值。
                res_min = min(res_min, mn * x, mx * x)
                res_max = max(res_max, mn * x, mx * x)

            return res_min, res_max

        ans = dfs(len(grid) - 1, len(grid[0]) - 1)[1]
        return -1 if ans < 0 else ans % 1_000_000_007

Solution = SolutionV1
