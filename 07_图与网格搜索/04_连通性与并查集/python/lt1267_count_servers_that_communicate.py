# LeetCode 1267 · 统计参与通信的服务器 / Count Servers that Communicate · Medium
# 配套笔记  ../LT_1267_图与网格搜索_统计参与通信的服务器.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,0],[0,1]]] → 0
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #741
# https://leetcode.cn/problems/count-servers-that-communicate/
# 计数、Iteration (空间压缩)、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1267.Count%20Servers%20that%20Communicate/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-servers-that-communicate.md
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

# 解法 1 · 计数
# 能通信当且仅当同行或同列还有另一台服务器。 $m,n ≤ 250$，先统计每行每列台数，再扫每个服务器：所在行或列计数大于 $1$ 则计入。两次遍历，额外 $O(m+n)$。 我们可以统计每一行、每一列的服务器数量，然后遍历每个服务器，若当前服务器所在的行或者列的服务器数量超过 $1$，说明当前服务器满足条件，结果加 $1$。 遍历结束后，返回结果即可。
# 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别为矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1267.Count%20Servers%20that%20Communicate/README.md
class SolutionV1:
    def countServers(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        # 样例 1 中的一步  m=2 → row=[0,0]。
        row = [0] * m
        col = [0] * n
        for i in range(m):
            for j in range(n):
                row[i] += grid[i][j]
                col[j] += grid[i][j]
        return sum(
            grid[i][j] and (row[i] > 1 or col[j] > 1)
            for i in range(m)
            for j in range(n)
        )

# 解法 2 · 迭代推进 (空间压缩)
# We can avoid using extra arrays by processing rows and columns separately and using the grid itself to mark processed servers. First, we process all rows with multiple servers and mark those servers. Then, we process columns and only count unmarked servers in columns with multiple servers. The marking prevents double counting servers that belong to both a communicating row and column.
# 时间: O(m * n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-servers-that-communicate.md
class SolutionV2:
    def countServers(self, grid: List[List[int]]) -> int:
        res = 0
        ROWS, COLS = len(grid), len(grid[0])

        # Rows
        for r in range(ROWS):
            row_sum = sum(grid[r])
            if row_sum <= 1:
                continue
            # 1. 本轮对 res 的贡献是 row_sum。手推时保留累加前后的两个值，检查是否多算了一次。
            res += row_sum
            for c in range(COLS):
                if grid[r][c]:
                    grid[r][c] = -1  # Mark

        # Cols
        for c in range(COLS):
            col_sum = unmarked = 0
            for r in range(ROWS):
                col_sum += abs(grid[r][c])
                if grid[r][c] > 0:
                    unmarked += 1
                elif grid[r][c] < 0:
                    grid[r][c] = 1 # Unmark
            if col_sum >= 2:
                # 2. 本轮对 res 的贡献是 unmarked。手推时保留累加前后的两个值，检查是否多算了一次。
                res += unmarked

        return res

# 解法 3 · 枚举所有候选
# A server can communicate if there is at least one other server in the same row or column. For each server, we can directly check its entire row and column to see if any other server exists. If we find at least one, this server counts toward our result.
# 时间: O(m * n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-servers-that-communicate.md
class SolutionV3:
    def countServers(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        res = 0

        for r in range(m):
            for c in range(n):
                if grid[r][c] == 0:
                    continue

                found = False
                for col in range(n):
                    if col != c and grid[r][col] == 1:
                        found = True
                        break

                if not found:
                    for row in range(m):
                        if row != r and grid[row][c] == 1:
                            found = True
                            break

                if found:
                    # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += 1

        return res

Solution = SolutionV1
