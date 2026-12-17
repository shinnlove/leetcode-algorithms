# LeetCode 2872 · 可以被 K 整除连通块的最大数目 / Maximum Number of K-Divisible Components · Hard
# 配套笔记  ../LT_2872_二叉树与多叉树_可以被_K_整除连通块的最大数目.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[0,2],[1,2],[1,3],[2,4]],[1,8,1,4,4],6] → 2
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1622
# https://leetcode.cn/problems/maximum-number-of-k-divisible-components/
# DFS、显式栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2872.Maximum%20Number%20of%20K-Divisible%20Components/README.md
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
# 以 dfs(j, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 整棵树的权和已被 $k$ 整除，删去一棵权和也被 $k$ 整除的子树后，剩余各连通块仍然合法。自底向上 DFS 累计子树和，每遇到一个能被 $k$ 整除的子树便计一份连通块。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2872.Maximum%20Number%20of%20K-Divisible%20Components/README.md
class SolutionV1:
    def maxKDivisibleComponents(
        self, n: int, edges: list[list[int]], values: list[int], k: int
    ) -> int:
        def dfs(i: int, fa: int) -> int:
            s = values[i]
            for j in g[i]:
                if j != fa:
                    s += dfs(j, i)
            nonlocal ans
            ans += s % k == 0
            return s

        g = [[] for _ in range(n)]
        for a, b in edges:
            # 样例 1 中的一步  b=2, g[0]=[], a=0 → g[0]=[2]。
            g[a].append(b)
            g[b].append(a)
        ans = 0
        dfs(0, -1)
        return ans

# 解法 2 · 显式栈
# 整棵树的权和已被 $k$ 整除，删去一棵权和也被 $k$ 整除的子树后，剩余各连通块仍然合法。 $n ≤ 3 × 10^4$，自底向上累计子树和即可。 从根递归进入孩子，链上的调用深度就是 $n$，会超出递归栈。子树和与兄弟的访问顺序无关。 因此用显式栈按 $(\text{节点}, \text{父节点}, \text{状态})$ 做后序。进入时先压出栈标记再压孩子，离开时把子女的子树和加上自己的点权；和能被 $k$ 整除就计一份连通块。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2872.Maximum%20Number%20of%20K-Divisible%20Components/README.md
class SolutionV2:
    def maxKDivisibleComponents(
        self, n: int, edges: list[list[int]], values: list[int], k: int
    ) -> int:
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        sub = [0] * n
        ans = 0
        stk = [(0, -1, 0)]
        while stk:
            i, fa, state = stk.pop()
            if state == 0:
                stk.append((i, fa, 1))
                for j in g[i]:
                    if j != fa:
                        stk.append((j, i, 0))
            else:
                s = values[i]
                for j in g[i]:
                    if j != fa:
                        # 1. 本轮对 s 的贡献是 sub[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += sub[j]
                if s % k == 0:
                    # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 1
                sub[i] = s
        return ans

Solution = SolutionV1



# 解法 3 · 广度优先搜索, 贪心
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-k-divisible-components.cpp
# Time:  O(n)
# Space: O(n)

# bfs, greedy
class SolutionV3(object):
    def maxKDivisibleComponents(self, n, edges, values, k):
        """
        :type n: int
        :type edges: List[List[int]]
        :type values: List[int]
        :type k: int
        :rtype: int
        """
        def bfs():
            result = 0
            dp = [x%k for x in values]
            cnt = [len(adj[u]) for u in range(len(adj))]
            q = [u for u in range(n) if cnt[u] == 1]
            while q:
                new_q = []
                for u in q:
                    if not dp[u]:
                        result += 1
                    for v in adj[u]:
                        dp[v] = (dp[v]+dp[u])%k
                        cnt[v] -= 1
                        if cnt[v] == 1:
                            new_q.append(v)
                q = new_q
            return max(result, 1)

        adj = [[] for _ in range(n)]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
        return bfs()
