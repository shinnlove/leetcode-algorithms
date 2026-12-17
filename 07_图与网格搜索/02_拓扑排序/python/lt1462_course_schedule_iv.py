# LeetCode 1462 · 课程表 IV / Course Schedule IV · Medium
# 配套笔记  ../LT_1462_图与网格搜索_课程表_IV.md
# 查询间接依赖，需要传递可达关系。
# 手算样例 1（参数列表 → 参考结果）  [2,[[1,0]],[[0,1],[1,0]]] → [false,true]
# 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #464
# https://leetcode.cn/problems/course-schedule-iv/
# Floyd 算法、拓扑排序、深度优先搜索 (哈希集合)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1462.Course%20Schedule%20IV/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule-iv.md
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
# 查询多组「 $a$ 是否为 $b$ 的先修」，即有向图可达性。课程数通常不大，用布尔邻接矩阵跑 Floyd，枚举中转点闭包全部可达对，查询 $O(1)$。 我们创建一个二维数组 $f$，其中 $f[i][j]$ 表示节点 $i$ 到节点 $j$ 是否可达。 接下来，我们遍历先修课程数组 $prerequisites$，对于其中的每一项 $[a, b]$，我们将 $f[a][b]$ 设为 $true$。 然后，我们使用 Floyd 算法计算出所有节点对之间的可达性。 具体地，我们使用三重循环，首先枚举中间点 $k$，接下来枚举起点 $i$，最后枚举终点 $j$。对于每一次循环，如果节点 $i$ 到节点 $k$ 可达，且节点 $k$ 到节点 $j$ 可达，那么节点 $i$ 到节点 $j$ 也是可达的，我们将 $f[i][j]$ 设为 $true$。
# 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1462.Course%20Schedule%20IV/README.md
class SolutionV1:
    def checkIfPrerequisite(
        self, n: int, prerequisites: list[list[int]], queries: list[list[int]]
    ) -> list[bool]:
        # 样例 1 中的一步  n=2 → f=[[False,False],[False,False]]。
        f = [[False] * n for _ in range(n)]
        for a, b in prerequisites:
            f[a][b] = True
        for k in range(n):
            for i in range(n):
                for j in range(n):
                    if f[i][k] and f[k][j]:
                        f[i][j] = True
        return [f[a][b] for a, b in queries]

# 解法 2 · 拓扑排序
# 方法一是 $O(n^3)$ 的全源闭包。按拓扑序把祖先的可达集合并到后继，同样得到 $f[i][j]$，更贴合 DAG 的依赖方向，常数通常更好。 与方法一类似，我们创建一个二维数组 $f$，其中 $f[i][j]$ 表示节点 $i$ 到节点 $j$ 是否可达。另外，我们创建一个邻接表 $g$，其中 $g[i]$ 表示节点 $i$ 的所有后继节点；创建一个数组 $indeg$，其中 $indeg[i]$ 表示节点 $i$ 的入度。 接下来，我们遍历先修课程数组 $prerequisites$，对于其中的每一项 $[a, b]$，我们更新邻接表 $g$ 和入度数组 $indeg$。 然后，我们使用拓扑排序计算出所有节点对之间的可达性。 定义一个队列 $q$，初始时将所有入度为 $0$ 的节点加入队列中。随后不断进行以下操作：取出队首节点 $i$，然后遍历 $g[i]$ 中的所有节点 $j$，将 $f[i][j]$ 设为 $true$。
# 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1462.Course%20Schedule%20IV/README.md
class SolutionV2:
    def checkIfPrerequisite(
        self, n: int, prerequisites: list[list[int]], queries: list[list[int]]
    ) -> list[bool]:
        f = [[False] * n for _ in range(n)]
        g = [[] for _ in range(n)]
        indeg = [0] * n
        for a, b in prerequisites:
            g[a].append(b)
            indeg[b] += 1
        q = deque(i for i, x in enumerate(indeg) if x == 0)
        while q:
            i = q.popleft()
            for j in g[i]:
                f[i][j] = True
                for h in range(n):
                    f[h][j] = f[h][j] or f[h][i]
                # 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                indeg[j] -= 1
                if indeg[j] == 0:
                    q.append(j)
        return [f[a][b] for a, b in queries]

# 解法 3 · 深度优先搜索 (哈希集合)
# 以 dfs(crs) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Instead of running DFS for every query, we can precompute all prerequisites for each course. For each course, we use DFS to find all courses that are prerequisites (directly or indirectly) and store them in a set. Then answering any query becomes a simple set lookup.
# 时间: O(V * (V + E) + m) 空间: O(V ^ 2 + E + m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule-iv.md
class SolutionV3:
    def checkIfPrerequisite(self, numCourses: int, prerequisites: List[List[int]], queries: List[List[int]]) -> List[bool]:
        adj = defaultdict(list)
        for prereq, crs in prerequisites:
            adj[crs].append(prereq)

        def dfs(crs):
            if crs not in prereqMap:
                prereqMap[crs] = set()
                for prereq in adj[crs]:
                    prereqMap[crs] |= dfs(prereq)
                prereqMap[crs].add(crs)
            return prereqMap[crs]

        prereqMap = {}
        for crs in range(numCourses):
            dfs(crs)

        res = []
        for u, v in queries:
            res.append(u in prereqMap[v])
        return res

Solution = SolutionV1
