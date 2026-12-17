# LeetCode 3568 · 清理教室的最少移动 / Minimum Moves to Clean the Classroom · Medium
# 配套笔记  ../LT_3568_图与网格搜索_清理教室的最少移动.md
# 手算样例 1（参数列表 → 参考结果）  [["S.","XL"],2] → 2
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1152
# https://leetcode.cn/problems/minimum-moves-to-clean-the-classroom/
# BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3568.Minimum%20Moves%20to%20Clean%20the%20Classroom/README.md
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
# 格子少、垃圾个数更少，状态可取「位置 × 剩余能量 × 未收垃圾掩码」。能量耗尽不能走，踩到 $R$ 恢复满能量。 分层 BFS 按步数扩展；垃圾掩码为 $0$ 时返回步数。同一状态只入队一次，避免重复。
# 时间复杂度 O(mn energy 2^{count})，空间复杂度 O(mn energy 2^{count})。其中 m 和 n 分别是网格的行数和列数，而 count 是垃圾单元格的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3568.Minimum%20Moves%20to%20Clean%20the%20Classroom/README.md
class SolutionV1:
    def minMoves(self, classroom: list[str], energy: int) -> int:
        m, n = len(classroom), len(classroom[0])
        d = [[0] * n for _ in range(m)]
        x = y = cnt = 0
        for i, row in enumerate(classroom):
            for j, c in enumerate(row):
                if c == "S":
                    x, y = i, j
                elif c == "L":
                    d[i][j] = cnt
                    # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
        if cnt == 0:
            return 0
        vis = [
            [[[False] * (1 << cnt) for _ in range(energy + 1)] for _ in range(n)]
            for _ in range(m)
        ]
        q = [(x, y, energy, (1 << cnt) - 1)]
        vis[x][y][energy][(1 << cnt) - 1] = True
        # 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        ans = 0
        while q:
            t = q
            q = []
            for i, j, cur_energy, mask in t:
                if mask == 0:
                    return ans
                if cur_energy <= 0:
                    continue
                for k in range(4):
                    x, y = i + dirs[k], j + dirs[k + 1]
                    if 0 <= x < m and 0 <= y < n and classroom[x][y] != "X":
                        nxt_energy = (
                            energy if classroom[x][y] == "R" else cur_energy - 1
                        )
                        nxt_mask = mask
                        if classroom[x][y] == "L":
                            nxt_mask &= ~(1 << d[x][y])
                        if not vis[x][y][nxt_energy][nxt_mask]:
                            vis[x][y][nxt_energy][nxt_mask] = True
                            q.append((x, y, nxt_energy, nxt_mask))
            # 3. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return -1

Solution = SolutionV1



# 解法 2 · 广度优先搜索, 状态压缩
# 时间 O(m * n * 2^l)，空间 O(m * n * 2^l)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-moves-to-clean-the-classroom.cpp
# Time:  O(m * n * 2^l)
# Space: O(m * n * 2^l)

# bfs, bitmasks
class SolutionV2(object):
    def minMoves(self, classroom, energy):
        """
        :type classroom: List[str]
        :type energy: int
        :rtype: int
        """
        DIRECTIONS = ((1, 0), (0, 1), (-1, 0), (0, -1))
        m, n = len(classroom), len(classroom[0])
        lookup = {}
        r = c = -1
        for i in range(m):
            for j in range(len(classroom[i])):
                curr = classroom[i][j]
                if curr == 'S':
                    r, c = i, j
                elif curr == 'L':
                    lookup[(i, j)] = len(lookup)
        lookup2 = [[[-1]*(1<<len(lookup)) for _ in range(n)] for _ in range(m)]
        lookup2[r][c][0] = energy
        q = [(r, c, 0, energy)]
        result = 0
        while q:
            new_q = []
            for i, j, mask, e in q:
                if lookup2[i][j][mask] != e:
                    continue
                if mask == (1<<len(lookup))-1:
                    return result
                for di, dj in DIRECTIONS:
                    ni, nj = i+di, j+dj
                    ne = e-1
                    if not (0 <= ni < m and 0 <= nj < n and classroom[ni][nj] != 'X' and ne >= 0):
                        continue
                    new_mask = mask
                    if classroom[ni][nj] == 'R':
                        ne = energy
                    elif classroom[ni][nj] == 'L':
                        new_mask |= 1<<lookup[(ni, nj)]
                    if ne <= lookup2[ni][nj][new_mask]:
                        continue
                    lookup2[ni][nj][new_mask] = ne
                    new_q.append((ni, nj, new_mask, ne))
            q = new_q
            result += 1
        return -1
