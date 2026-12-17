# LeetCode 3607 · 电网维护 / Power Grid Maintenance · Medium
# 配套笔记  ../LT_3607_图与网格搜索_电网维护.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[1,2],[2,3],[3,4],[4,5]],[[1,3],[2,1],[1,1],[2,2],[1,2]]] → [3,2,3]
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #921
# https://leetcode.cn/problems/power-grid-maintenance/
# 并查集 + 有序集合、懒删除堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3607.Power%20Grid%20Maintenance/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/457/b/README.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 并查集 + 有序集合
# 连接关系在查询前已经固定，之后只会离线、不会加边。查询达 $2× 10^5$，每次在电网内线性寻找最小在线编号不可行。 并查集预处理每个电站所属连通块。块内在线编号需要支持删除与查最小，有序集合恰好提供这两种操作。 初始将 $1\ldots c$ 插入各自根的有序集合。查询 $[1,x]$ 时若 $x$ 仍在集合中则返回 $x$，否则返回集合最小元（空则 $-1$）；查询 $[2,x]$ 将其从根集合中删除。 我们可以使用并查集（Union-Find）来维护电站之间的连接关系，从而确定每个电站所属的电网。对于每个电网，我们使用有序集合（如 Python 中的 `SortedList`、Java 中的 `TreeSet` 或 C++ 中的 `std::set`）来存储该电网中所有在线的电站编号，以便能够高效地查询和删除电站。 具体步骤如下： 1. 初始化并查集，处理所有连接关系，将连接的电站合并到同一个集合中。
# 时间复杂度 O((c + n + q) log c)，空间复杂度 O(c)。其中 c 是电站数量，而 n 和 q 分别是连接数量和查询数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3607.Power%20Grid%20Maintenance/README.md
class UnionFindV1:
    def __init__(self, n):
        self.p = list(range(n))
        # 样例 1 中的一步  n=6 → self.size=[1,1,1,1,1,1]。
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class SolutionV1:
    def processQueries(
        self, c: int, connections: list[list[int]], queries: list[list[int]]
    ) -> list[int]:
        uf = UnionFindV1(c + 1)
        for u, v in connections:
            uf.union(u, v)
        st = [SortedList() for _ in range(c + 1)]
        for i in range(1, c + 1):
            st[uf.find(i)].add(i)
        ans = []
        for a, x in queries:
            root = uf.find(x)
            if a == 1:
                if x in st[root]:
                    ans.append(x)
                elif len(st[root]):
                    ans.append(st[root][0])
                else:
                    ans.append(-1)
            else:
                st[root].discard(x)
        return ans

# 解法 2 · 懒删除堆
# 以 dfs(y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 首先，建图 + DFS，把每个连通块中的节点加到各自的最小堆中。每个最小堆维护对应连通块的节点编号。 然后处理询问。 对于类型二，用一个 $offline$ 布尔数组表示离线的电站。这一步不修改堆。 对于类型一： - 如果电站 $x$ 在线，那么答案为 $x$。 - 否则检查 $x$ 所处堆的堆顶是否在线。若离线，则弹出堆顶，重复该过程。如果堆为不空，那么答案为堆顶，否则为 $-1$。 为了找到 $x$ 所属的堆，还需要一个数组 $belong$ 记录每个节点在哪个堆中。
# 时间复杂度：O(clog c+n + qlog c) 或者 O(c+n + qlog c)，取决于实现，其中 n 是 connections 的长度，q 是 queries 的长度。 空间复杂度：O(c+n)。返回值不计入。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/457/b/README.md
class SolutionV2:
    def processQueries(self, c: int, connections: List[List[int]], queries: List[List[int]]) -> List[int]:
        g = [[] for _ in range(c + 1)]
        for x, y in connections:
            g[x].append(y)
            g[y].append(x)

        belong = [-1] * (c + 1)
        heaps = []

        def dfs(x: int) -> None:
            belong[x] = len(heaps)  # 记录节点 x 在哪个堆
            h.append(x)
            for y in g[x]:
                if belong[y] < 0:
                    dfs(y)

        for i in range(1, c + 1):
            if belong[i] >= 0:
                continue
            h = []
            dfs(i)
            heapify(h)
            heaps.append(h)

        ans = []
        offline = [False] * (c + 1)
        for op, x in queries:
            if op == 2:
                offline[x] = True
                continue
            if not offline[x]:
                ans.append(x)
                continue
            h = heaps[belong[x]]
            # 懒删除：取堆顶的时候，如果离线，才删除
            while h and offline[h[0]]:
                heappop(h)
            ans.append(h[0] if h else -1)
        return ans

Solution = SolutionV1



# 解法 3 · 倒序处理 + 维护最小值
# 以 dfs(y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# - 时间复杂度：$O(clog c+n + qlog c)$ 或者 $O(c+n + qlog c)$，取决于实现，其中 $n$ 是 $connections$ 的长度，$q$ 是 $queries$ 的长度。 - 空间复杂度：$O(c+n)$。返回值不计入。 倒序处理询问，离线变成在线，删除变成添加，每个连通块只需要一个 $int$ 变量就可以维护最小值。 注意可能存在同一个节点多次离线的情况，我们需要记录节点离线的最早时间（询问的下标）。对于倒序处理来说，离线的最早时间才是真正的在线时间。
# 时间复杂度：O(c+n + q)，其中 n 是 connections 的长度，q 是 queries 的长度。 空间复杂度：O(c+n)。返回值不计入。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/457/b/README.md
class SolutionV3:
    def processQueries(self, c: int, connections: List[List[int]], queries: List[List[int]]) -> List[int]:
        g = [[] for _ in range(c + 1)]
        for x, y in connections:
            g[x].append(y)
            g[y].append(x)

        belong = [-1] * (c + 1)
        cc = 0  # 连通块编号

        def dfs(x: int) -> None:
            belong[x] = cc  # 记录节点 x 在哪个连通块
            for y in g[x]:
                if belong[y] < 0:
                    dfs(y)

        for i in range(1, c + 1):
            if belong[i] < 0:
                dfs(i)
                cc += 1

        # 记录每个节点的离线时间，初始为无穷大（始终在线）
        offline_time = [inf] * (c + 1)
        for i in range(len(queries) - 1, -1, -1):
            t, x = queries[i]
            if t == 2:
                offline_time[x] = i  # 记录离线时间

        # 每个连通块中仍在线的电站的最小编号
        mn = [inf] * cc
        for i in range(1, c + 1):
            if offline_time[i] == inf:  # 最终仍在线
                j = belong[i]
                mn[j] = min(mn[j], i)

        ans = []
        for i in range(len(queries) - 1, -1, -1):
            t, x = queries[i]
            j = belong[x]
            if t == 2:
                if offline_time[x] == i:
                    mn[j] = min(mn[j], x)  # 变回在线
            elif i < offline_time[x]:  # 已经在线（写 < 或者 <= 都可以）
                ans.append(x)
            elif mn[j] != inf:
                ans.append(mn[j])
            else:
                ans.append(-1)
        ans.reverse()
        return ans
