# LeetCode 261 · 以图判树 / Graph Valid Tree · Medium
# 配套笔记  ../LT_0261_图与网格搜索_以图判树.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[0,1],[0,2],[0,3],[1,4]]] → true
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #784
# https://leetcode.cn/problems/graph-valid-tree/
# 并查集、DFS、广度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0261.Graph%20Valid%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-tree.md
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

# 解法 1 · 并查集
# 无向图是树当且仅当连通且无环，边数必为 $n-1$。并查集在加边时若两端已同属一个集合则成环。 每合并一次连通分量减一，全部边处理完后分量应为 $1$。 判断是否是树，需要满足以下两个条件： 1. 边的数量等于节点数减一； 2. 不存在环。 我们可以使用并查集来判断是否存在环。遍历边，如果两个节点已经在同一个集合中，说明存在环。否则，我们将两个节点合并到同一个集合中。然后将连通分量的数量减一，最后判断连通分量的数量是否为 $1$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0261.Graph%20Valid%20Tree/README.md
class SolutionV1:
    def validTree(self, n: int, edges: list[list[int]]) -> bool:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        p = list(range(n))
        for a, b in edges:
            pa, pb = find(a), find(b)
            if pa == pb:
                return False
            p[pa] = pb
            # 2. 样例 1 中的一步  n=5 → n=4。
            n -= 1
        return n == 1

# 解法 2 · DFS
# 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 并查集按边检测环。也可先要求边数为 $n-1$，再从 $0$ 做 DFS，访问结点数等于 $n$ 则连通且无额外边。 我们也可以使用深度优先搜索来判断是否存在环。我们可以使用一个数组 $vis$ 来记录访问过的节点，搜索时，我们先将节点标记为已访问，然后遍历与该节点相邻的节点，如果相邻节点已经访问过，则跳过，否则递归访问相邻节点。最后，我们判断是否所有节点都被访问过，如果有未访问过的节点，说明无法构成树，返回 `false`。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0261.Graph%20Valid%20Tree/README.md
class SolutionV2:
    def validTree(self, n: int, edges: list[list[int]]) -> bool:
        def dfs(i: int):
            vis.add(i)
            for j in g[i]:
                if j not in vis:
                    dfs(j)

        if len(edges) != n - 1:
            return False
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        vis = set()
        dfs(0)
        return len(vis) == n

# 解法 3 · 广度优先搜索
# A graph is a valid tree if: 1. It has no cycles 2. It is fully connected Using BFS, we traverse the graph level by level. - If we ever reach a node that was already visited (and is not the parent) → a cycle exists. - After BFS, if all nodes are visited, the graph is connected. Also, a tree with `n` nodes can have at most `n - 1` edges.
# 时间: O(V + E) 空间: O(V + E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-tree.md
class SolutionV3:
    def validTree(self, n: int, edges: List[List[int]]) -> bool:
        if len(edges) > n - 1:
            return False

        adj = [[] for _ in range(n)]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        visit = set()
        q = deque([(0, -1)])  # (current node, parent node)
        visit.add(0)

        while q:
            node, parent = q.popleft()
            for nei in adj[node]:
                if nei == parent:
                    continue
                if nei in visit:
                    return False
                visit.add(nei)
                q.append((nei, node))

        return len(visit) == n

Solution = SolutionV1
