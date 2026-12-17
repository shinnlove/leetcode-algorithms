# LeetCode 827 · 最大人工岛 / Making A Large Island · Hard
# 配套笔记  ../LT_0827_图与网格搜索_最大人工岛.md
# 先标记岛屿编号与面积，翻零时对相邻编号去重后求和。
# 手算样例 1（参数列表 → 参考结果）  [[[1,0],[0,1]]] → 3
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #227
# https://leetcode.cn/problems/making-a-large-island/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0827.Making%20A%20Large%20Island/README.md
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
# 最多把一个 $0$ 改成 $1$，求最大连通块。 $n≤ 500$，对每个 $0$ 做一次洪水填充会重复访问同一岛屿。 先 DFS 给每座岛编号并记下面积。再枚举每个 $0$，把其四邻不同岛的面积相加再加一。若全是 $1$，答案即最大岛面积。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为矩阵的边长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0827.Making%20A%20Large%20Island/README.md
class SolutionV1:
    def largestIsland(self, grid: list[list[int]]) -> int:
        def dfs(i: int, j: int):
            p[i][j] = root
            cnt[root] += 1
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < n and 0 <= y < n and grid[x][y] and p[x][y] == 0:
                    dfs(x, y)

        n = len(grid)
        cnt = Counter()
        p = [[0] * n for _ in range(n)]
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        root = 0
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x and p[i][j] == 0:
                    # 2. 样例 1 中的一步  root=1 → root=2。
                    root += 1
                    dfs(i, j)
        ans = max(cnt.values() or [0])
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x == 0:
                    s = set()
                    for a, b in pairwise(dirs):
                        x, y = i + a, j + b
                        if 0 <= x < n and 0 <= y < n:
                            s.add(p[x][y])
                    # 3. ans 是滚动维护的历史最大值。新候选 sum(cnt[root] for root in s) + 1 不能改进时保留原值。
                    ans = max(ans, sum(cnt[root] for root in s) + 1)
        return ans

Solution = SolutionV1



# 解法 2 · 深度优先搜索、哈希集合
# 时间 O(n^2)，空间 O(n^2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/making-a-large-island.cpp
# Time:  O(n^2)
# Space: O(n^2)


class SolutionV2(object):
    def largestIsland(self, grid):
        """
        :type grid: List[List[int]]
        :rtype: int
        """
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [(0, -1), (0, 1), (-1, 0), (1, 0)]

        def dfs(r, c, index, grid):
            if not (0 <= r < len(grid) and
                    0 <= c < len(grid[0]) and
                    grid[r][c] == 1):
                return 0
            result = 1
            grid[r][c] = index
            for d in directions:
                result += dfs(r+d[0], c+d[1], index, grid)
            return result

        area = {}
        index = 2
        for r in range(len(grid)):
            for c in range(len(grid[r])):
                if grid[r][c] == 1:
                    area[index] = dfs(r, c, index, grid)
                    index += 1

        result = max(area.values() or [0])
        for r in range(len(grid)):
            for c in range(len(grid[r])):
                if grid[r][c] == 0:
                    seen = set()
                    for d in directions:
                        nr, nc = r+d[0], c+d[1]
                        if not (0 <= nr < len(grid) and
                                0 <= nc < len(grid[0]) and
                                grid[nr][nc] > 1):
                            continue
                        seen.add(grid[nr][nc])
                    # 2. result 是滚动维护的历史最大值。新候选 1 + sum(area[i] for i in seen) 不能改进时保留原值。
                    result = max(result, 1 + sum(area[i] for i in seen))
        return result

