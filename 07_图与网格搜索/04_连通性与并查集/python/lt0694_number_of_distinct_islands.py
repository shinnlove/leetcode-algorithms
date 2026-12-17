# LeetCode 694 · 不同岛屿的数量 / Number of Distinct Islands · Medium
# 配套笔记  ../LT_0694_图与网格搜索_不同岛屿的数量.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1,0,0,0],[1,1,0,0,0],[0,0,0,1,1],[0,0,0,1,1]]] → 1
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #576
# https://leetcode.cn/problems/number-of-distinct-islands/
# 哈希表 + DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0694.Number%20of%20Distinct%20Islands/README.md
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

# 解法 1 · 哈希表 + DFS
# 两座岛相同当且仅当平移后重合，旋转镜像不算。记录相对坐标要对齐起点。 DFS 把前进方向与回溯方向都写入路径串，形状不同则序列不同。哈希集合去重后计数。访问过的陆地改成 $0$。 我们遍历网格中的每个位置 $(i, j)$，如果该位置为 $1$，则以其为起始节点开始进行深度优先搜索，过程中将 $1$ 修改为 $0$，并且将搜索的方向记录下来，等搜索结束后将方向序列加入哈希表中，最后返回哈希表中不同方向序列的数量即可。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0694.Number%20of%20Distinct%20Islands/README.md
class SolutionV1:
    def numDistinctIslands(self, grid: list[list[int]]) -> int:
        def dfs(i: int, j: int, k: int):
            grid[i][j] = 0
            path.append(str(k))
            # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
            dirs = (-1, 0, 1, 0, -1)
            for h in range(1, 5):
                x, y = i + dirs[h - 1], j + dirs[h]
                if 0 <= x < m and 0 <= y < n and grid[x][y]:
                    dfs(x, y, h)
            # 2. 样例 1 中的一步  k=4, path=["0","2","3","4"] → path=["0","2","3","4","-4"]。
            path.append(str(-k))

        paths = set()
        path = []
        m, n = len(grid), len(grid[0])
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x:
                    dfs(i, j, 0)
                    paths.add("".join(path))
                    path.clear()
        return len(paths)

Solution = SolutionV1
