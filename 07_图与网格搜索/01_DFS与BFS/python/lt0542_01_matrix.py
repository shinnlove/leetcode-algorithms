# LeetCode 542 · 01 矩阵 / 01 Matrix · Medium
# 配套笔记  ../LT_0542_图与网格搜索_01_矩阵.md
# 所有零同时作为距离零的源。
# 手算样例 1（参数列表 → 参考结果）  [[[0,0,0],[0,1,0],[0,0,0]]] → [[0,0,0],[0,1,0],[0,0,0]]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #429
# https://leetcode.cn/problems/01-matrix/
# BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0542.01%20Matrix/README.md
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

# 解法 1 · BFS
# 每个 $1$ 要到最近的 $0$ 的距离。从每个 $1$ 单独 BFS 是 $O(mn)$ 次搜索。 多源 BFS：所有 $0$ 同时入队，距离为 $0$，向四向扩展未访问格子，距离加一。第一次到达即为最近 $0$。一次队列扫描覆盖全图。 我们创建一个大小和 $mat$ 一样的矩阵 $ans$，并将所有的元素初始化为 $-1$。 然后我们遍历 $mat$，将所有的 $0$ 元素的坐标 $(i, j)$ 加入队列 $q$，并将 $ans[i][j]$ 设为 $0$。 接下来，我们使用广度优先搜索，从队列中取出一个元素 $(i, j)$，并遍历其四个方向，如果该方向的元素 $(x, y)$ 满足 $0 ≤ x < m$, $0 ≤ y < n$ 且 $ans[x][y] = -1$，则将 $ans[x][y]$ 设为 $ans[i][j] + 1$，并将 $(x, y)$ 加入队列 $q$。 最后返回 $ans$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵 mat 的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0542.01%20Matrix/README.md
class SolutionV1:
    def updateMatrix(self, mat: list[list[int]]) -> list[list[int]]:
        m, n = len(mat), len(mat[0])
        # 1. 样例 1 中的一步  n=3, m=3 → ans=[[-1,-1,-1],[-1,-1,-1],[-1,-1,-1]]。
        ans = [[-1] * n for _ in range(m)]
        q = deque()
        for i, row in enumerate(mat):
            for j, x in enumerate(row):
                if x == 0:
                    ans[i][j] = 0
                    q.append((i, j))
        # 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        while q:
            i, j = q.popleft()
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and ans[x][y] == -1:
                    ans[x][y] = ans[i][j] + 1
                    q.append((x, y))
        return ans

Solution = SolutionV1



# 解法 2 · 动态规划 solution
# 时间 O(m * n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/01-matrix.cpp
# Time:  O(m * n)
# Space: O(1)

# dp solution
class SolutionV2(object):
    def updateMatrix(self, matrix):
        """
        :type matrix: List[List[int]]
        :rtype: List[List[int]]
        """
        for i in range(len(matrix)):
            for j in range(len(matrix[i])):
                if not matrix[i][j]:
                    continue
                matrix[i][j] = float("inf")
                # 边界自测  令 i 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                if i > 0:
                    matrix[i][j] = min(matrix[i][j], matrix[i-1][j]+1)
                if j > 0:
                    matrix[i][j] = min(matrix[i][j], matrix[i][j-1]+1)
        for i in reversed(range(len(matrix))):
            for j in reversed(range(len(matrix[i]))):
                if not matrix[i][j]:
                    continue
                if i < len(matrix)-1:
                    matrix[i][j] = min(matrix[i][j], matrix[i+1][j]+1)
                if j < len(matrix[i])-1:
                    matrix[i][j] = min(matrix[i][j], matrix[i][j+1]+1)
        return matrix


