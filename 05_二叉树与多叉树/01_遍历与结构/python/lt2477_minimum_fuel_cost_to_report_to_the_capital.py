# LeetCode 2477 · 到达首都的最少油耗 / Minimum Fuel Cost to Report to the Capital · Medium
# 配套笔记  ../LT_2477_二叉树与多叉树_到达首都的最少油耗.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2],[0,3]],5] → 3
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1172
# https://leetcode.cn/problems/minimum-fuel-cost-to-report-to-the-capital/
# 贪心 + DFS、贪心 + 显式栈、Topological Sort (Kahn's Algorithm)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2477.Minimum%20Fuel%20Cost%20to%20Report%20to%20the%20Capital/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-fuel-cost-to-report-to-the-capital.md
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

# 解法 1 · 贪心 + DFS
# 以 dfs(b, a) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 所有人最终到首都，车只向根行驶。 $n ≤ 10^5$，子树 $sz$ 人从孩子走到当前节点至少需要 $⌈ sz/seats⌉$ 升油，且应在子树内尽量拼车。 自底向上 DFS：孩子子树大小为 $t$ 时，边油耗加 $⌈ t/seats⌉$，并累加到本子树人数。根无需再向上。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2477.Minimum%20Fuel%20Cost%20to%20Report%20to%20the%20Capital/README.md
class SolutionV1:
    def minimumFuelCost(self, roads: list[list[int]], seats: int) -> int:
        def dfs(a: int, fa: int) -> int:
            nonlocal ans
            sz = 1
            for b in g[a]:
                if b != fa:
                    t = dfs(b, a)
                    ans += ceil(t / seats)
                    sz += t
            return sz

        g = defaultdict(list)
        for a, b in roads:
            # 样例 1 中的一步  b=1, g={}, a=0 → g[0]=[1]。
            g[a].append(b)
            g[b].append(a)
        ans = 0
        dfs(0, -1)
        return ans

# 解法 2 · 贪心 + 显式栈
# 所有人最终到首都，车只向根行驶。 $n$ 可以到 $10^5$。一条链上第一次递归总是走向唯一的孩子，深度就是 $n$，会超出默认递归上限。 每条边的油耗只由孩子子树的人数决定，必须先知道孩子再算父亲。 因此用显式栈做后序：进入节点时先压入离开标记，再压入子节点。离开时孩子的人数已经写好，边油耗加上 $⌈ t/seats⌉$，并累加到本节点。根没有向上的边。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2477.Minimum%20Fuel%20Cost%20to%20Report%20to%20the%20Capital/README.md
class SolutionV2:
    def minimumFuelCost(self, roads: list[list[int]], seats: int) -> int:
        n = len(roads) + 1
        g = [[] for _ in range(n)]
        for a, b in roads:
            g[a].append(b)
            g[b].append(a)
        ans = 0
        sz = [1] * n
        stk = [(0, -1, 0)]
        while stk:
            a, fa, state = stk.pop()
            if state == 0:
                stk.append((a, fa, 1))
                for b in g[a]:
                    if b != fa:
                        stk.append((b, a, 0))
            else:
                for b in g[a]:
                    if b != fa:
                        t = sz[b]
                        ans += (t + seats - 1) // seats
                        sz[a] += t
        return ans

# 解法 3 · Topological Sort (Kahn's Algorithm)
# Instead of recursion, we can process the tree level by level starting from the leaf nodes. Leaves have only one connection, so we identify them by their degree. As each leaf "sends" its passengers toward the capital, we remove it from consideration and check if its neighbor becomes a new leaf. This approach simulates the natural flow of people gathering and moving inward. Each time a node is processed, we calculate how many…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-fuel-cost-to-report-to-the-capital.md
class SolutionV3:
    def minimumFuelCost(self, roads: list[list[int]], seats: int) -> int:
        n = len(roads) + 1
        adj = [[] for _ in range(n)]
        indegree = [0] * n
        passengers = [1] * n
        res = 0

        for src, dst in roads:
            adj[src].append(dst)
            adj[dst].append(src)
            indegree[src] += 1
            indegree[dst] += 1

        q = deque()
        for i in range(1, n):
            if indegree[i] == 1:
                q.append(i)

        while q:
            node = q.popleft()
            res += math.ceil(passengers[node] / seats)
            for parent in adj[node]:
                indegree[parent] -= 1
                if indegree[parent] == 1 and parent != 0:
                    q.append(parent)
                passengers[parent] += passengers[node]

        return res

Solution = SolutionV1
