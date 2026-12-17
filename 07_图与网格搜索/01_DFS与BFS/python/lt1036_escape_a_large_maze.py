# LeetCode 1036 · 逃离大迷宫 / Escape a Large Maze · Hard
# 配套笔记  ../LT_1036_图与网格搜索_逃离大迷宫.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]],[0,0],[0,2]] → false
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #1734
# https://leetcode.cn/problems/escape-a-large-maze/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1036.Escape%20a%20Large%20Maze/README.md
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
# 网格为 $10^6× 10^6$，不能建图。障碍至多 $200$ 个，它们围住的区域面积不超过 $|blocked|^2/2$，因此从一点出发只要走到足够多的格子，就说明没有被围死。 分别从起点与终点做深度优先：碰到对方则通路存在；访问数超过该上界则已绕出包围。两侧都能走出去（或相遇）才算可逃。 障碍放入集合以便 $O(1)$ 判断，搜索空间与障碍规模的平方同阶。
# 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 是被封锁的区域的大小，本题中 m ≤ ／blocked／^2 / 2 = 200^2 / 2 = 20000。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1036.Escape%20a%20Large%20Maze/README.md
class SolutionV1:
    def isEscapePossible(
        self, blocked: list[list[int]], source: list[int], target: list[int]
    ) -> bool:
        def dfs(source: list[int], target: list[int], vis: set) -> bool:
            # 1. 样例 1 中的一步  source=[0,0], vis=set() → vis={(0,0)}。
            vis.add(tuple(source))
            if len(vis) > m:
                return True
            for a, b in pairwise(dirs):
                x, y = source[0] + a, source[1] + b
                if 0 <= x < n and 0 <= y < n and (x, y) not in s and (x, y) not in vis:
                    if [x, y] == target or dfs([x, y], target, vis):
                        return True
            return False

        s = {(x, y) for x, y in blocked}
        # 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        n = 10**6
        m = len(blocked) ** 2 // 2
        return dfs(source, target, set()) and dfs(target, source, set())

Solution = SolutionV1



# 解法 2 · 广度优先搜索、哈希集合
# 时间 O(n^2), n is the number of blocked，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/escape-a-large-maze.cpp
# Time:  O(n^2), n is the number of blocked
# Space: O(n)

import collections


class SolutionV2(object):
    def isEscapePossible(self, blocked, source, target):
        """
        :type blocked: List[List[int]]
        :type source: List[int]
        :type target: List[int]
        :rtype: bool
        """
        R, C = 10**6, 10**6
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [(0, -1), (0, 1), (-1, 0), (1, 0)]

        def bfs(blocks, source, target):
            max_area_surrounded_by_blocks = len(blocks)*(len(blocks)-1)//2
            lookup = set([source])
            if len(lookup) > max_area_surrounded_by_blocks:
                return True
            q = collections.deque([source])
            while q:
                source = q.popleft()
                if source == target:
                    return True
                for direction in directions:
                    nr, nc = source[0]+direction[0], source[1]+direction[1]
                    if not ((0 <= nr < R) and
                            (0 <= nc < C) and 
                            (nr, nc) not in lookup and
                            (nr, nc) not in blocks):
                        continue
                    lookup.add((nr, nc))
                    if len(lookup) > max_area_surrounded_by_blocks:
                        return True
                    q.append((nr, nc))
            return False
        
        return bfs(set(map(tuple, blocked)), tuple(source), tuple(target)) and \
               bfs(set(map(tuple, blocked)), tuple(target), tuple(source))
