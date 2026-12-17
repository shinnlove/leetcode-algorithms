# LeetCode 999 · 可以被一步捕获的棋子数 / Available Captures for Rook · Easy
# 配套笔记  ../LT_0999_矩阵与模拟_可以被一步捕获的棋子数.md
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1540
# https://leetcode.cn/problems/available-captures-for-rook/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0999.Available%20Captures%20for%20Rook/README.md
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
# $8× 8$ 棋盘上一辆车，沿直线吃卒、象挡路。先定位 `'R'`，再向四向走：遇象停止，遇卒计数并停止该方向。规模固定，模拟即可。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是棋盘的行数和列数，本题中 m = n = 8。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0999.Available%20Captures%20for%20Rook/README.md
class SolutionV1:
    def numRookCaptures(self, board: list[list[str]]) -> int:
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        n = len(board)
        for i in range(n):
            for j in range(n):
                if board[i][j] == "R":
                    ans = 0
                    for a, b in pairwise(dirs):
                        x, y = i + a, j + b
                        while 0 <= x < n and 0 <= y < n and board[x][y] != "B":
                            if board[x][y] == "p":
                                # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                                ans += 1
                                break
                            x, y = x + a, y + b
                    return ans

Solution = SolutionV1
