# LeetCode 864 · 获取所有钥匙的最短路径 / Shortest Path to Get All Keys · Hard
# 配套笔记  ../LT_0864_图与网格搜索_获取所有钥匙的最短路径.md
# 手算样例 1（参数列表 → 参考结果）  [["@.a..","###.#","b.A.B"]] → 8
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #1605
# https://leetcode.cn/problems/shortest-path-to-get-all-keys/
# 状态压缩 + BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0864.Shortest%20Path%20to%20Get%20All%20Keys/README.md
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

# 解法 1 · 状态压缩 + BFS
# 网格中取齐全部钥匙，锁挡住没有对应钥匙的路径。钥匙至多 $6$ 把、网格 $30× 30$，位置加钥匙集合构成可 BFS 的状态。 状态 $(i,j,mask)$ 表示坐标与已持钥匙。遇墙或未开锁则跳过，拾到钥匙就置位。 $mask$ 为全集时的层数即最短步数。
# 时间复杂度 O(mn 2^k)，空间复杂度 O(mn 2^k)。其中 m 和 n 分别为网格的行数和列数，而 k 为钥匙的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0864.Shortest%20Path%20to%20Get%20All%20Keys/README.md
class SolutionV1:
    def shortestPathAllKeys(self, grid: list[str]) -> int:
        m, n = len(grid), len(grid[0])
        si, sj = next((i, j) for i in range(m) for j in range(n) if grid[i][j] == '@')
        k = sum(v.islower() for row in grid for v in row)
        # 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        q = deque([(si, sj, 0)])
        vis = {(si, sj, 0)}
        ans = 0
        while q:
            # 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                i, j, state = q.popleft()
                if state == (1 << k) - 1:
                    return ans

                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    nxt = state
                    if 0 <= x < m and 0 <= y < n:
                        # 3. 样例 1 中的一步  grid[0][1]=".", x=0, y=1 → c="."。
                        c = grid[x][y]
                        if (
                            c == '#'
                            or c.isupper()
                            and (state & (1 << (ord(c) - ord('A')))) == 0
                        ):
                            continue
                        if c.islower():
                            nxt |= 1 << (ord(c) - ord('a'))
                        if (x, y, nxt) not in vis:
                            vis.add((x, y, nxt))
                            q.append((x, y, nxt))
            # 4. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return -1

Solution = SolutionV1



# 解法 2 · 堆、广度优先搜索、哈希计数
# 时间 O(k*r*c + ／E／log／V／) = O(k*r*c + (k*／V／)*log／V／)，空间 O(／V／) = O(k*2^k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/shortest-path-to-get-all-keys.cpp
# Time:  O(k*r*c + |E|log|V|) = O(k*r*c + (k*|V|)*log|V|)
#                             = O(k*r*c + (k*(k*2^k))*log(k*2^k))
#                             = O(k*r*c + (k*(k*2^k))*(logk + k*log2))
#                             = O(k*r*c + (k*(k*2^k))*k)
#                             = O(k*r*c + k^3*2^k)
# Space: O(|V|) = O(k*2^k)

import collections
import heapq


class SolutionV2(object):
    def shortestPathAllKeys(self, grid):
        """
        :type grid: List[str]
        :rtype: int
        """
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        directions = [(0, -1), (0, 1), (-1, 0), (1, 0)]

        def bfs(grid, source, locations):
            r, c = locations[source]
            lookup = [[False]*(len(grid[0])) for _ in range(len(grid))]
            lookup[r][c] = True
            q = collections.deque([(r, c, 0)])
            dist = {}
            while q:
                r, c, d = q.popleft()
                if source != grid[r][c] != '.':
                    dist[grid[r][c]] = d
                    continue
                for direction in directions:
                    cr, cc = r+direction[0], c+direction[1]
                    if not ((0 <= cr < len(grid)) and
                            (0 <= cc < len(grid[cr]))):
                        continue
                    if grid[cr][cc] != '#' and not lookup[cr][cc]:
                        lookup[cr][cc] = True
                        q.append((cr, cc, d+1))
            return dist

        locations = {place: (r, c)
                     for r, row in enumerate(grid)
                     for c, place in enumerate(row)
                     if place not in '.#'}
        dists = {place: bfs(grid, place, locations) for place in locations}

        # Dijkstra's algorithm
        min_heap = [(0, '@', 0)]
        best = collections.defaultdict(lambda: collections.defaultdict(
                                                   lambda: float("inf")))
        best['@'][0] = 0
        target_state = 2**sum(place.islower() for place in locations)-1
        while min_heap:
            cur_d, place, state = heapq.heappop(min_heap)
            if best[place][state] < cur_d:
                continue
            if state == target_state:
                return cur_d
            for dest, d in dists[place].items():
                next_state = state
                if dest.islower():
                    next_state |= (1 << (ord(dest)-ord('a')))
                elif dest.isupper():
                    if not (state & (1 << (ord(dest)-ord('A')))):
                        continue
                if cur_d+d < best[dest][next_state]:
                    best[dest][next_state] = cur_d+d
                    heapq.heappush(min_heap, (cur_d+d, dest, next_state))
        return -1

