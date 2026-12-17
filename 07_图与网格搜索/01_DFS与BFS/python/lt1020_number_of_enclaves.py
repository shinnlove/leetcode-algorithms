# LeetCode 1020 · 飞地的数量 / Number of Enclaves · Medium
# 配套笔记  ../LT_1020_图与网格搜索_飞地的数量.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,0,0,0],[1,0,1,0],[0,1,1,0],[0,0,0,0]]] → 3
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #871
# https://leetcode.cn/problems/number-of-enclaves/
# DFS、BFS、显式栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1020.Number%20of%20Enclaves/README.md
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
# 对每一块陆地判断是否能走到边界，最坏要对整张图反复搜索， $m,n≤ 500$ 时常数不佳。飞地是无法走到边界的陆地，其补集恰为「与边界连通的陆地」。 从四条边界上的 $1$ 出发淹没所有能走到的陆地，剩下的 $1$ 便无法离岛。 深度优先搜索即可完成淹没，最后统计网格中剩余 $1$ 的个数。 我们可以从边界上的陆地开始进行深度优先搜索，将所有与边界相连的陆地都标记为 $0$。最后，统计剩余的 $1$ 的个数，即为答案。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1020.Number%20of%20Enclaves/README.md
class SolutionV1:
    def numEnclaves(self, grid: list[list[int]]) -> int:
        def dfs(i: int, j: int):
            # 1. 样例 1 中的一步  j=0 → grid[1][0]=0。
            grid[i][j] = 0
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and grid[x][y]:
                    dfs(x, y)

        m, n = len(grid), len(grid[0])
        # 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        for j in range(n):
            for i in (0, m - 1):
                if grid[i][j]:
                    dfs(i, j)
        for i in range(m):
            for j in (0, n - 1):
                if grid[i][j]:
                    dfs(i, j)
        return sum(sum(row) for row in grid)

# 解法 2 · BFS
# 方法一从边界递归淹没陆地。贴着边界的长链会先用尽调用栈。连通性不依赖搜索顺序，也可以把边界陆地放入队列按层扩展。 队列弹出后同样把四个方向上的 $1$ 标成 $0$。四条边界处理完后，剩下的 $1$ 仍是飞地。 我们也可以使用广度优先搜索的方法，将边界上的陆地入队，然后进行广度优先搜索，将所有与边界相连的陆地都标记为 $0$。最后，统计剩余的 $1$ 的个数，即为答案。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1020.Number%20of%20Enclaves/README.md
class SolutionV2:
    def numEnclaves(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        q = deque()
        for j in range(n):
            for i in (0, m - 1):
                if grid[i][j]:
                    q.append((i, j))
                    grid[i][j] = 0
        for i in range(m):
            for j in (0, n - 1):
                if grid[i][j]:
                    q.append((i, j))
                    grid[i][j] = 0
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        while q:
            i, j = q.popleft()
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and grid[x][y]:
                    q.append((x, y))
                    grid[x][y] = 0
        return sum(sum(row) for row in grid)

# 解法 3 · 显式栈
# 飞地是到不了边界的陆地。对每一块陆地单独判断能否离岛，会在同一张图上反复搜索。 $m,n≤ 500$，补集是「与边界连通的陆地」。 从边界上的 $1$ 递归淹没时，一条贴着边界蜿蜒的陆地链会长到上千格，调用栈会先被用尽。 淹没只要求把能走到的格子标成 $0$，不依赖递归返回值。 因此用显式栈保存待淹没的格子。弹出后把四个方向上仍为 $1$ 的邻居标 $0$ 并入栈。四条边界都处理完后，网格里剩下的 $1$ 就是飞地。 从四条边界上的陆地出发，用显式栈淹没所有能走到的陆地，将其标为 $0$。最后统计网格中剩余 $1$ 的个数。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1020.Number%20of%20Enclaves/README.md
class SolutionV3:
    def numEnclaves(self, grid: list[list[int]]) -> int:
        def flood(i: int, j: int):
            stk = [(i, j)]
            grid[i][j] = 0
            while stk:
                i, j = stk.pop()
                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n and grid[x][y]:
                        grid[x][y] = 0
                        stk.append((x, y))

        m, n = len(grid), len(grid[0])
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        for j in range(n):
            for i in (0, m - 1):
                if grid[i][j]:
                    flood(i, j)
        for i in range(m):
            for j in (0, n - 1):
                if grid[i][j]:
                    flood(i, j)
        return sum(sum(row) for row in grid)

Solution = SolutionV1
