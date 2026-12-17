# LeetCode 711 · 不同岛屿的数量 II / Number of Distinct Islands II · Hard
# 配套笔记  ../LT_0711_图与网格搜索_不同岛屿的数量_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1,0,0,0],[1,0,0,0,0],[0,0,0,0,1],[0,0,0,1,1]]] → 1
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1358
# https://leetcode.cn/problems/number-of-distinct-islands-ii/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0711.Number%20of%20Distinct%20Islands%20II/README.md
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

# 解法 1 · DFS与排序
# 统计网格中四连通岛屿的个数，旋转与镜像视为同一形状。网格不超过 $50× 50$，枚举每个岛屿后比较形状是可行的。 普通「不同岛屿」只需把相对坐标规范化；本题同一块陆地在 $8$ 种二面体变换下都算相同，因此要把每种变换后的坐标都算出来，再平移到原点并取其中字典序最小者作为签名。 DFS 收集一座岛的格子，对 $(i,j)$ 生成 $(\pm i,\pm j)$ 与 $(\pm j,\pm i)$ 共八组，各组排序后减去首点，再在八组中取最小元组放入集合。集合大小即为答案。
# n 个格子。对每个岛的八种变换归一化、排序，整体 O(n log n) 时间，空间 O(n)，含形状签名。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0711.Number%20of%20Distinct%20Islands%20II/README.md
class SolutionV1:
    def numDistinctIslands2(self, grid: list[list[int]]) -> int:
        def dfs(i, j, shape):
            # 1. 样例 1 中的一步  i=0, j=0, shape=[] → shape=[[0,0]]。
            shape.append([i, j])
            grid[i][j] = 0
            for a, b in [[1, 0], [-1, 0], [0, 1], [0, -1]]:
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and grid[x][y] == 1:
                    dfs(x, y, shape)

        def normalize(shape):
            shapes = [[] for _ in range(8)]
            for i, j in shape:
                shapes[0].append([i, j])
                shapes[1].append([i, -j])
                shapes[2].append([-i, j])
                shapes[3].append([-i, -j])
                shapes[4].append([j, i])
                shapes[5].append([j, -i])
                shapes[6].append([-j, i])
                shapes[7].append([-j, -i])
            for e in shapes:
                # 2. 直接重排 e 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                e.sort()
                for i in range(len(e) - 1, -1, -1):
                    e[i][0] -= e[0][0]
                    e[i][1] -= e[0][1]
            # 3. 直接重排 shapes 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            shapes.sort()
            return tuple(tuple(e) for e in shapes[0])

        m, n = len(grid), len(grid[0])
        s = set()
        for i in range(m):
            for j in range(n):
                if grid[i][j]:
                    shape = []
                    dfs(i, j, shape)
                    s.add(normalize(shape))
        return len(s)

Solution = SolutionV1
