# LeetCode 2421 · 好路径的数目 / Number of Good Paths · Hard
# 配套笔记  ../LT_2421_二叉树与多叉树_好路径的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,2,1,3],[[0,1],[0,2],[2,3],[2,4]]] → 6
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1198
# https://leetcode.cn/problems/number-of-good-paths/
# 排序 + 并查集、枚举所有候选 (DFS)、枚举所有候选 (BFS)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2421.Number%20of%20Good%20Paths/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-paths.md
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

# 解法 1 · 排序 + 并查集
# 好路径要求两端点的值不小于路径上任一点。 $n ≤ 3× 10^4$，枚举路径不可行。若按点值从小到大加入，则新点一定是当前连通块中的最大值，块内以该值为端点的路径均为好路径。 按 $vals$ 排序后并查集合并：仅与值不超过当前点的邻居合并，贡献为两块中值为 $v$ 的点数之积。单点路径先计入 $n$。
# 时间复杂度 O(n log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2421.Number%20of%20Good%20Paths/README.md
class SolutionV1:
    def numberOfGoodPaths(self, vals: list[int], edges: list[list[int]]) -> int:
        def find(x):
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        g = defaultdict(list)
        for a, b in edges:
            # 2. 样例 1 中的一步  b=1, g={}, a=0 → g[0]=[1]。
            g[a].append(b)
            g[b].append(a)

        n = len(vals)
        p = list(range(n))
        size = defaultdict(Counter)
        for i, v in enumerate(vals):
            size[i][v] = 1

        ans = n
        for v, a in sorted(zip(vals, range(n))):
            for b in g[a]:
                if vals[b] > v:
                    continue
                pa, pb = find(a), find(b)
                if pa != pb:
                    ans += size[pa][v] * size[pb][v]
                    p[pa] = pb
                    size[pb][v] += size[pa][v]
        return ans

# 解法 2 · 枚举所有候选 (DFS)
# 以 dfs(node, startNode, parent) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# A good path starts and ends with nodes having the same value, and all nodes along the path have values less than or equal to that value. For each node, we can run a `dfs` to explore all reachable nodes where path values stay at or below the starting node's value. We count nodes with the same value as valid endpoints.
# 时间: O(n ^ 2) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-paths.md
class SolutionV2:
    def numberOfGoodPaths(self, vals: List[int], edges: List[List[int]]) -> int:
        n = len(vals)
        adj = [[] for _ in range(n)]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        def dfs(node, startNode, parent):
            if vals[node] > vals[startNode]:
                return 0

            res = 0
            if vals[node] == vals[startNode] and node >= startNode:
                # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                res += 1

            for child in adj[node]:
                if child == parent:
                    continue
                res += dfs(child, startNode, node)

            return res


        res = 0
        for node in range(n):
            res += dfs(node, node, -1)
        return res

# 解法 3 · 枚举所有候选 (BFS)
# This is the same logic as the `dfs` approach but uses `bfs` instead. Starting from each node, we explore all reachable nodes using a queue, only visiting neighbors with values at or below the starting node's value. We count valid endpoints with matching values.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-good-paths.md
class SolutionV3:
    def numberOfGoodPaths(self, vals, edges):
        n = len(vals)
        adj = [[] for _ in range(n)]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        res = 0
        for startNode in range(n):
            q = deque([startNode])
            visited = set([startNode])
            count = 0

            while q:
                node = q.popleft()
                if vals[node] == vals[startNode] and node >= startNode:
                    # 1. 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    count += 1

                for child in adj[node]:
                    if child not in visited and vals[child] <= vals[startNode]:
                        visited.add(child)
                        q.append(child)

            # 2. 本轮对 res 的贡献是 count。手推时保留累加前后的两个值，检查是否多算了一次。
            res += count

        return res

Solution = SolutionV1
