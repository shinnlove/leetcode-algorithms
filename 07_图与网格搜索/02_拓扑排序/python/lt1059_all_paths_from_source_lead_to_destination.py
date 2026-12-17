# LeetCode 1059 · 从起点到终点的所有路径 / All Paths from Source Lead to Destination · Medium
# 配套笔记  ../LT_1059_图与网格搜索_从起点到终点的所有路径.md
# 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[0,2]],0,2] → false
# 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #1736
# https://leetcode.cn/problems/all-paths-from-source-lead-to-destination/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1059.All%20Paths%20from%20Source%20Lead%20to%20Destination/README.md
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
# 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 要确认从 $source$ 出发的每条路径都停在 $destination$ 且图中无环通向别处。 $n,m≤ 10^4$，应对每个点记忆「正在访问 / 已确认可达终点」，以免重复搜索。 终点若仍有出边则不能作为终止。DFS 遇状态 $1$ 为环；无出边则必须等于终点；否则先标 $1$ 再要求所有后继成功，最后标 $2$。 从 $source$ 出发的搜索结果即为答案。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1059.All%20Paths%20from%20Source%20Lead%20to%20Destination/README.md
class SolutionV1:
    def leadsToDestination(
        self, n: int, edges: list[list[int]], source: int, destination: int
    ) -> bool:
        def dfs(i: int) -> bool:
            if st[i]:
                return st[i] == 2
            if not g[i]:
                return i == destination

            st[i] = 1
            for j in g[i]:
                if not dfs(j):
                    return False
            st[i] = 2
            return True

        # 样例 1 中的一步  n=3 → g=[[],[],[]]。
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
        if g[destination]:
            return False

        st = [0] * n
        return dfs(source)

Solution = SolutionV1



# 解法 2 · 深度优先搜索、哈希计数
# 时间 O(n + e)，空间 O(n + e)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/all-paths-from-source-lead-to-destination.cpp
# Time:  O(n + e)
# Space: O(n + e)

import collections


class SolutionV2(object):
    def leadsToDestination(self, n, edges, source, destination):
        """
        :type n: int
        :type edges: List[List[int]]
        :type source: int
        :type destination: int
        :rtype: bool
        """
        UNVISITED, VISITING, DONE = range(3)
        def dfs(children, node, destination, status):
            if status[node] == DONE:
                return True
            if status[node] == VISITING:
                return False
            status[node] = VISITING
            if node not in children and node != destination:
                return False
            if node in children:
                for child in children[node]:
                    if not dfs(children, child, destination, status):
                        return False
            status[node] = DONE
            return True
        
        children = collections.defaultdict(list)
        for parent, child in edges:
            children[parent].append(child)
        return dfs(children, source, destination, [0]*n)
