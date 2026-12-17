# LeetCode 1301 · 最大得分的路径数目 / Number of Paths with Max Score · Hard
# 配套笔记  ../LT_1301_动态规划_最大得分的路径数目.md
# 手算样例 1（参数列表 → 参考结果）  [["E23","2X2","12S"]] → [7,1]
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #1899
# https://leetcode.cn/problems/number-of-paths-with-max-score/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1301.Number%20of%20Paths%20with%20Max%20Score/README.md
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
# 从右下走到左上，每步只能向左、向上或左上。若枚举全部路径再比较得分， $n ≤ 100$，路径条数随格子增长而迅速增加，无法完成。同一格子会被多条路径到达，且题目同时要求最大得分及其方案数。 因此从终点倒推：记 $f[i][j]$ 为到达 $(i,j)$ 的最大得分， $g[i][j]$ 为取得该得分的方案数。格子 $(i,j)$ 只可能来自 $(i+1,j)$、 $(i,j+1)$、 $(i+1,j+1)$ 三者中可达且得分最优的前驱；得分严格更优则覆盖方案数，得分相同则累加。障碍与起点不计入数字，最后对方案数取模。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组的边长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1301.Number%20of%20Paths%20with%20Max%20Score/README.md
class SolutionV1:
    def pathsWithMaxScore(self, board: list[str]) -> list[int]:
        def update(i, j, x, y):
            if x >= n or y >= n or f[x][y] == -1 or board[i][j] in "XS":
                return
            if f[x][y] > f[i][j]:
                f[i][j] = f[x][y]
                g[i][j] = g[x][y]
            elif f[x][y] == f[i][j]:
                g[i][j] += g[x][y]

        n = len(board)
        # 样例 1 中的一步  n=3 → f=[[-1,-1,-1],[-1,-1,-1],[-1,-1,-1]]。
        f = [[-1] * n for _ in range(n)]
        g = [[0] * n for _ in range(n)]
        f[-1][-1], g[-1][-1] = 0, 1
        for i in range(n - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                update(i, j, i + 1, j)
                update(i, j, i, j + 1)
                update(i, j, i + 1, j + 1)
                if f[i][j] != -1 and board[i][j].isdigit():
                    f[i][j] += int(board[i][j])
        mod = 10**9 + 7
        return [0, 0] if f[0][0] == -1 else [f[0][0], g[0][0] % mod]

Solution = SolutionV1



# 解法 2 · 反转顺序实现
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-paths-with-max-score.cpp
# Time:  O(n^2)
# Space: O(n)

class SolutionV2(object):
    def pathsWithMaxScore(self, board):
        """
        :type board: List[str]
        :rtype: List[int]
        """
        MOD = 10**9+7
        directions = [[1, 0], [0, 1], [1, 1]]
        dp = [[[0, 0] for r in range(len(board[0])+1)]
              for r in range(2)]
        dp[(len(board)-1)%2][len(board[0])-1] = [0, 1]
        for r in reversed(range(len(board))):
            for c in reversed(range(len(board[0]))):
                if board[r][c] in "XS":
                    continue
                dp[r%2][c] = [0, 0]
                for dr, dc in directions:
                    if dp[r%2][c][0] < dp[(r+dr)%2][c+dc][0]:
                        dp[r%2][c] = dp[(r+dr)%2][c+dc][:]
                    elif dp[r%2][c][0] == dp[(r+dr)%2][c+dc][0]:
                        dp[r%2][c][1] = (dp[r%2][c][1]+dp[(r+dr)%2][c+dc][1]) % MOD
                if dp[r%2][c][1] and board[r][c] != 'E':
                    dp[r%2][c][0] += int(board[r][c])
        # 需要交出的状态是 dp[0][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[0][0]



# 解法 3 · 优化前
# 前置题目： - 如果只算路径和，则本题类似 64. 最小路径和，我的题解。 - 如果只算方案数，则本题类似 63. 不同路径 II，我的题解。 本题是前置题目的综合题。 - 如果往左走的路径和，严格大于往上走的路径和，那么计算方案数时，只需考虑往左走的方案数。 - 如果往上走的路径和，严格大于往左走的路径和，那么计算方案数时，只需考虑往上走的方案数。 - 如果二者一样大，那么根据加法原理，要把两种方案数相加。 本题还可以往左上移动，要额外考虑往左上走的路径和以及方案数。 注意取模。为什么可以在中途取模？原理见 模运算的世界：当加减乘除遇上取模。
# 时间复杂度：O(mn)，其中 m 和 n 分别是 board 的行数和列数。 空间复杂度：O(mn)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/16/d/1301.md
class SolutionV3:
    def pathsWithMaxScore(self, board: List[str]) -> List[int]:
        MOD = 1_000_000_007
        m, n = len(board), len(board[0])
        max_sum = [[-inf] * (n + 1) for _ in range(m + 1)]  # 定义同 64 题（改成最大路径和）
        ways = [[0] * (n + 1) for _ in range(m + 1)]  # 定义同 63 题
        max_sum[0][0] = 0
        ways[0][0] = 1

        for i, row in enumerate(board):
            for j, ch in enumerate(row):
                if ch == 'X':
                    continue
                # 左上、正上、正左
                max_sum[i + 1][j + 1] = s = max(max_sum[i][j], max_sum[i][j + 1], max_sum[i + 1][j])
                # 如果路径和相同，则累加方案数（加法原理）
                if max_sum[i][j] == s:
                    ways[i + 1][j + 1] += ways[i][j]
                if max_sum[i][j + 1] == s:
                    ways[i + 1][j + 1] += ways[i][j + 1]
                if max_sum[i + 1][j] == s:
                    ways[i + 1][j + 1] += ways[i + 1][j]
                ways[i + 1][j + 1] %= MOD
                if ch.isdigit():
                    max_sum[i + 1][j + 1] += int(ch)  # 加上当前格子的值

        return [max_sum[m][n], ways[m][n]] if max_sum[m][n] != -inf else [0, 0]
