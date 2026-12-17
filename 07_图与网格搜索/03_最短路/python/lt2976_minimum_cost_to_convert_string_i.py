# LeetCode 2976 · 转换字符串的最小成本 I / Minimum Cost to Convert String I · Medium
# 07_图与网格搜索 / 03_最短路 · 全局 #1696
# https://leetcode.cn/problems/minimum-cost-to-convert-string-i/
# Floyd 算法
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2976.Minimum%20Cost%20to%20Convert%20String%20I/README.md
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

# 解法 1 · Floyd 算法
# 每次把一个字母改成另一个，有代价，求 $source$ 到 $target$ 的最小总价。字母仅 $26$ 个，改写可串联，故需任意字母对的最短路。Floyd 在 $26^3$ 内求出 $g[x][y]$。 逐位累加；若某对不可达则整体无解。重边取最小代价。串长 $10^5$，预处理与扫描分离。
# 时间复杂度 O(m + n + ／\Sigma／^3)，空间复杂度 O(／\Sigma／^2)。其中 m 和 n 分别是数组 original 和 source 的长度；而 ／\Sigma／ 是字母表的大小，即 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2976.Minimum%20Cost%20to%20Convert%20String%20I/README.md
class SolutionV1:
    def minimumCost(
        self,
        source: str,
        target: str,
        original: list[str],
        changed: list[str],
        cost: list[int],
    ) -> int:
        g = [[inf] * 26 for _ in range(26)]
        for i in range(26):
            g[i][i] = 0
        for x, y, z in zip(original, changed, cost):
            x = ord(x) - ord('a')
            y = ord(y) - ord('a')
            g[x][y] = min(g[x][y], z)
        for k in range(26):
            for i in range(26):
                for j in range(26):
                    g[i][j] = min(g[i][j], g[i][k] + g[k][j])
        ans = 0
        for a, b in zip(source, target):
            if a != b:
                x, y = ord(a) - ord('a'), ord(b) - ord('a')
                if g[x][y] >= inf:
                    return -1
                ans += g[x][y]
        return ans

Solution = SolutionV1



# 解法 2 · Dijkstra's algorithm, 记忆化
# 同一组递归参数只展开一次；返回值保存在缓存中，后续命中时直接复用。候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。
# 时间 O(o + k * eloge + n), k = len(set(original)), e is the number of edges reachable from a given node u，空间 O(o + k * v), v is the number of nodes reachable from a given node u
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-cost-to-convert-string-i.cpp
# Time:  O(o + k * eloge + n), k = len(set(original)), e is the number of edges reachable from a given node u
# Space: O(o + k * v), v is the number of nodes reachable from a given node u

import heapq


# dijkstra's algorithm, memoization
class SolutionV2(object):
    def minimumCost(self, source, target, original, changed, cost):
        """
        :type source: str
        :type target: str
        :type original: List[str]
        :type changed: List[str]
        :type cost: List[int]
        :rtype: int
        """
        INF = float("inf")
        def dijkstra(start):
            best = {start:0}
            min_heap = [(0, start)]
            while min_heap:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                curr, u = heapq.heappop(min_heap)
                if curr > best[u]:
                    continue
                if u not in dist:
                    continue
                for v, w in dist[u].items():     
                    if v in best and best[v] <= curr+w:
                        continue
                    best[v] = curr+w
                    heapq.heappush(min_heap, (best[v], v))
            return best

        memo = {}
        def memoization(u, v):
            if u not in memo:
                memo[u] = dijkstra(u)
            return memo[u][v] if v in memo[u] else INF

        dist = {}
        for i in range(len(original)):
            u, v = ord(original[i])-ord('a'), ord(changed[i])-ord('a')
            if u not in dist:
                dist[u] = {v:INF}
            if v not in dist[u]:
                dist[u][v] = INF
            dist[u][v] = min(dist[u][v], cost[i])
        result = sum(memoization(ord(source[i])-ord('a'), ord(target[i])-ord('a')) for i in range(len(source)))
        return result if result != INF else -1



# 解法 3 · Floyd-Warshall algorithm
# 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。
# 时间 O(o + 26^3 + n)，空间 O(26^2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-cost-to-convert-string-i.cpp
import heapq
class SolutionV3(object):
    def minimumCost(self, source, target, original, changed, cost):
        """
        :type source: str
        :type target: str
        :type original: List[str]
        :type changed: List[str]
        :type cost: List[int]
        :rtype: int
        """
        INF = float("inf")
        def floydWarshall(dist):
            for k in range(len(dist)):
                for i in range(len(dist)):
                    if dist[i][k] == INF:
                        continue
                    for j in range(len(dist[i])):
                        if dist[k][j] == INF:
                            continue
                        dist[i][j] = min(dist[i][j], dist[i][k]+dist[k][j])

        dist = [[0 if u == v else INF for v in range(26)] for u in range(26)]
        for i in range(len(original)):
            u, v = ord(original[i])-ord('a'), ord(changed[i])-ord('a')
            dist[u][v] = min(dist[u][v], cost[i])
        floydWarshall(dist)
        result = sum(dist[ord(source[i])-ord('a')][ord(target[i])-ord('a')] for i in range(len(source)))
        return result if result != INF else -1
