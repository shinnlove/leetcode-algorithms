# LeetCode 2658 · 网格图中鱼的最大数目 / Maximum Number of Fish in a Grid · Medium
# 配套笔记  ../LT_2658_图与网格搜索_网格图中鱼的最大数目.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,2,1,0],[4,0,0,3],[1,0,0,4],[0,3,2,0]]] → 7
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1125
# https://leetcode.cn/problems/maximum-number-of-fish-in-a-grid/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2658.Maximum%20Number%20of%20Fish%20in%20a%20Grid/README.md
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

# 解法 1 · DFS
# 一次出发只能在四连通水域内走遍并累加鱼数。网格至多 $10 × 10$，枚举起点并对每个连通块 DFS/BFS 即可，陆地隔开不同块。 访问过的水域置 $0$ 以免重复，块内和的最大值即答案；没有水域则为 $0$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格图的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2658.Maximum%20Number%20of%20Fish%20in%20a%20Grid/README.md
class SolutionV1:
    def findMaxFish(self, grid: list[list[int]]) -> int:
        def dfs(i: int, j: int) -> int:
            # 1. 样例 1 中的一步  grid[0][1]=2, i=0, j=1 → cnt=2。
            cnt = grid[i][j]
            grid[i][j] = 0
            for a, b in pairwise((-1, 0, 1, 0, -1)):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and grid[x][y]:
                    cnt += dfs(x, y)
            return cnt

        m, n = len(grid), len(grid[0])
        ans = 0
        for i in range(m):
            for j in range(n):
                if grid[i][j]:
                    # 2. ans 是滚动维护的历史最大值。新候选 dfs(i, j) 不能改进时保留原值。
                    ans = max(ans, dfs(i, j))
        return ans

Solution = SolutionV1



# 解法 2 · 广度优先搜索
# 时间 O(m * n)，空间 O(m + n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-fish-in-a-grid.cpp
# Time:  O(m * n)
# Space: O(m + n)

# bfs
class SolutionV2(object):
    def findMaxFish(self, grid):
        """
        :type grid: List[List[int]]
        :rtype: int
        """
        DIRECTIONS = ((1, 0), (0, 1), (-1, 0), (0, -1))
        def bfs(i, j):
            result = grid[i][j]
            grid[i][j] = 0
            q = [(i, j)]
            while q:
                new_q = []
                for i, j in q:
                    for di, dj in DIRECTIONS:
                        ni, nj = i+di, j+dj
                        if not (0 <= ni < len(grid) and
                                0 <= nj < len(grid[0]) and
                                grid[ni][nj]):
                            continue
                        result += grid[ni][nj]
                        grid[ni][nj] = 0
                        new_q.append((ni, nj))
                q = new_q
            return result

        result = 0
        for i in range(len(grid)):
            for j in range(len(grid[0])):
                if grid[i][j]:
                    # result 是滚动维护的历史最大值。新候选 bfs(i, j) 不能改进时保留原值。
                    result = max(result, bfs(i, j))
        return result


