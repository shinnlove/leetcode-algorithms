# LeetCode 1857 · 有向图中最大颜色值 / Largest Color Value in a Directed Graph · Hard
# 配套笔记  ../LT_1857_图与网格搜索_有向图中最大颜色值.md
# 手算样例 1（参数列表 → 参考结果）  ["abaca",[[0,1],[0,2],[2,3],[3,4]]] → 3
# 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #952
# https://leetcode.cn/problems/largest-color-value-in-a-directed-graph/
# 拓扑排序 + 动态规划、深度优先搜索、Topological Sort (Kahn's Algorithm)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1857.Largest%20Color%20Value%20in%20a%20Directed%20Graph/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-color-value-in-a-directed-graph.md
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

# 解法 1 · 拓扑排序 + 动态规划
# 有向图路径上某种颜色出现次数的最大值，若存在环则无解。路径条数指数级， $n,m≤ 10^5$，不能枚举路径。 拓扑序保证每个点在其前驱之后处理。 $dp[i][c]$ 表示到达 $i$ 时颜色 $c$ 的最大次数，沿出边把 $26$ 维取 $max$ 并加上终点自身颜色。若出队点数不足 $n$ 则有环。 求出每个点的入度，进行拓扑排序。 定义一个二维数组 $dp$，其中 $dp[i][j]$ 表示从起点到 $i$ 点，颜色为 $j$ 的节点数目。 从 $i$ 点出发，遍历所有出边 $i \to j$，更新 $dp[j][k] = max(dp[j][k], dp[i][k] + (c = k))$，其中 $c$ 是 $j$ 点的颜色。 答案为数组 $dp$ 中的最大值。 如果图中有环，则无法遍历完所有点，返回 $-1$。
# 时间复杂度 O((n + m)／\Sigma／)，空间复杂度 O(m + n／\Sigma／)。其中 ／\Sigma／ 是字母表大小，这里为 26，而且 n 和 m 分别是节点数和边数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1857.Largest%20Color%20Value%20in%20a%20Directed%20Graph/README.md
class SolutionV1:
    def largestPathValue(self, colors: str, edges: list[list[int]]) -> int:
        n = len(colors)
        # 1. 样例 1 中的一步  n=5 → indeg=[0,0,0,0,0]。
        indeg = [0] * n
        g = defaultdict(list)
        for a, b in edges:
            g[a].append(b)
            indeg[b] += 1
        q = deque()
        dp = [[0] * 26 for _ in range(n)]
        for i, v in enumerate(indeg):
            if v == 0:
                q.append(i)
                c = ord(colors[i]) - ord('a')
                dp[i][c] += 1
        cnt = 0
        ans = 1
        while q:
            i = q.popleft()
            # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            cnt += 1
            for j in g[i]:
                # 3. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                indeg[j] -= 1
                if indeg[j] == 0:
                    q.append(j)
                c = ord(colors[j]) - ord('a')
                for k in range(26):
                    # 4. 写入 dp[j][k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[j][k] = max(dp[j][k], dp[i][k] + (c == k))
                    ans = max(ans, dp[j][k])
        return -1 if cnt < n else ans

# 解法 2 · 深度优先搜索
# 以 dfs(node) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Instead of checking one color at a time, we can track all 26 color counts simultaneously for each node. Using memoization, once we compute the maximum color counts reachable from a node, we store and reuse that result. We use two sets: one for globally visited nodes (already fully processed) and one for the current DFS path (to detect cycles).
# 时间: O(V + E) 空间: O(V + E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-color-value-in-a-directed-graph.md
class SolutionV2:
    def largestPathValue(self, colors: str, edges: list[list[int]]) -> int:
        adj = defaultdict(list)
        for src, dst in edges:
            adj[src].append(dst)

        def dfs(node):
            if node in path:
                return float("inf")
            if node in visit:
                return 0

            visit.add(node)
            path.add(node)
            colorIndex = ord(colors[node]) - ord('a')
            count[node][colorIndex] = 1

            for nei in adj[node]:
                if dfs(nei) == float("inf"):
                    return float("inf")
                for c in range(26):
                    count[node][c] = max(
                        count[node][c],
                        (1 if c == colorIndex else 0) + count[nei][c]
                    )

            path.remove(node)
            return 0

        n, res = len(colors), 0
        visit, path = set(), set()
        count = [[0] * 26 for _ in range(n)]

        for i in range(n):
            if dfs(i) == float("inf"):
                return -1
            # res 是滚动维护的历史最大值。新候选 max(count[i]) 不能改进时保留原值。
            res = max(res, max(count[i]))

        return res

# 解法 3 · Topological Sort (Kahn's Algorithm)
# Since we need valid paths in a directed graph, topological sorting naturally fits. We process nodes in topological order using Kahn's algorithm (BFS with indegree tracking). For each node, we propagate color counts to its neighbors before they are processed. If we cannot process all nodes, a cycle exists. This approach avoids recursion and handles cycle detection elegantly.
# 时间: O(V + E) 空间: O(V + E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-color-value-in-a-directed-graph.md
class SolutionV3:
    def largestPathValue(self, colors: str, edges: list[list[int]]) -> int:
        n = len(colors)
        adj = [[] for _ in range(n)]
        indegree = [0] * n
        count = [[0] * 26 for _ in range(n)]

        for u, v in edges:
            adj[u].append(v)
            indegree[v] += 1

        q = deque()
        for i in range(n):
            if indegree[i] == 0:
                q.append(i)

        visit = res = 0
        while q:
            node = q.popleft()
            visit += 1
            colorIndex = ord(colors[node]) - ord('a')
            count[node][colorIndex] += 1
            # 1. res 是滚动维护的历史最大值。新候选 count[node][colorIndex] 不能改进时保留原值。
            res = max(res, count[node][colorIndex])

            for nei in adj[node]:
                for c in range(26):
                    count[nei][c] = max(count[nei][c], count[node][c])

                # 2. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                indegree[nei] -= 1
                if indegree[nei] == 0:
                    q.append(nei)

        return res if visit == n else -1

Solution = SolutionV1
