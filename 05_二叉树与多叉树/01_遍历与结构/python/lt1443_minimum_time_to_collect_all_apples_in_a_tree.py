# LeetCode 1443 · 收集树上所有苹果的最少时间 / Minimum Time to Collect All Apples in a Tree · Medium
# 配套笔记  ../LT_1443_二叉树与多叉树_收集树上所有苹果的最少时间.md
# 手算样例 1（参数列表 → 参考结果）  [7,[[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]],[false,false,true,false,true,true,false]] → 8
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1150
# https://leetcode.cn/problems/minimum-time-to-collect-all-apples-in-a-tree/
# DFS、显式栈、Topological Sort (Kahn's Algorithm)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1443.Minimum%20Time%20to%20Collect%20All%20Apples%20in%20a%20Tree/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-time-to-collect-all-apples-in-a-tree.md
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
# 必须从 $0$ 出发收集全部苹果并返回，每条边走两次（去和回）。 $n≤ 10^5$，只能一遍 DFS。 子树内若既无苹果、子孙也不需继续走，则不必进入。对孩子递归得到的边权（进入该孩子记 $2$）求和，仅当本节点有苹果或子树代价非零时，才把进入边的代价加上返回。根的进入代价为 $0$。
# n 个树节点，每条边常数次处理，时间 O(n)，辅助 O(n) 上界，递归 DFS 另有 O(树高) 栈。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1443.Minimum%20Time%20to%20Collect%20All%20Apples%20in%20a%20Tree/README.md
class SolutionV1:
    def minTime(self, n: int, edges: list[list[int]], hasApple: list[bool]) -> int:
        def dfs(u, cost):
            if vis[u]:
                return 0
            # 1. 记录已访问的位置 u。若其他路径也能到达这里，需要判断标记的有效期。
            vis[u] = True
            nxt_cost = 0
            for v in g[u]:
                nxt_cost += dfs(v, 2)
            if not hasApple[u] and nxt_cost == 0:
                return 0
            return cost + nxt_cost

        g = defaultdict(list)
        for u, v in edges:
            # 2. 样例 1 中的一步  v=1, g={}, u=0 → g[0]=[1]。
            g[u].append(v)
            g[v].append(u)
        vis = [False] * n
        return dfs(0, 0)

# 解法 2 · 显式栈
# 必须从 $0$ 出发收集全部苹果并返回，每条用到的边走两次。 $n ≤ 10^5$，从根递归统计每棵子树的往返代价，链上的调用深度就是 $n$，会超出递归栈。 一棵子树如果自己没有苹果、子孙也不需要再走，就不必进入。孩子都处理完以后，把各孩子的往返代价相加；当前点有苹果或这个和不为 $0$ 时，再加上进入当前点的代价，根是 $0$，其余点是 $2$。 显式栈按 $(\text{节点}, \text{父节点}, \text{状态})$ 做后序。进入时先压出栈标记再压孩子，离开时按上面的规则写入往返代价。根的代价就是答案。
# n 个树节点，每条边常数次处理，时间 O(n)，辅助 O(n) 上界，递归 DFS 另有 O(树高) 栈。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1443.Minimum%20Time%20to%20Collect%20All%20Apples%20in%20a%20Tree/README.md
class SolutionV2:
    def minTime(self, n: int, edges: list[list[int]], hasApple: list[bool]) -> int:
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        cost = [0] * n
        stk = [(0, -1, 0)]
        while stk:
            u, fa, state = stk.pop()
            if state == 0:
                stk.append((u, fa, 1))
                for v in g[u]:
                    if v != fa:
                        stk.append((v, u, 0))
            else:
                nxt = 0
                for v in g[u]:
                    if v != fa:
                        nxt += cost[v]
                if hasApple[u] or nxt:
                    cost[u] = nxt if u == 0 else nxt + 2
        return cost[0]

# 解法 3 · Topological Sort (Kahn's Algorithm)
# Instead of top-down DFS, we can process the tree from leaves to root. Starting from leaf nodes (nodes with only one connection, excluding the root), we propagate the time upward. If a leaf has an apple or already accumulated time from its subtree, we add `2` seconds to its parent. This bottom-up approach naturally handles the aggregation of times from multiple subtrees.
# 时间: O(V + E) 空间: O(V + E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-time-to-collect-all-apples-in-a-tree.md
class SolutionV3:
    def minTime(self, n: int, edges: List[List[int]], hasApple: List[bool]) -> int:
        adj = defaultdict(list)
        indegree = [0] * n
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
            indegree[u] += 1
            indegree[v] += 1

        queue = deque()
        for i in range(1, n):
            if indegree[i] == 1:
                queue.append(i)
                indegree[i] = 0

        time = [0] * n
        while queue:
            node = queue.popleft()
            for nei in adj[node]:
                if indegree[nei] <= 0:
                    continue

                indegree[nei] -= 1
                if hasApple[node] or time[node] > 0:
                    time[nei] += time[node] + 2
                if indegree[nei] == 1 and nei != 0:
                    queue.append(nei)

        return time[0]

Solution = SolutionV1
