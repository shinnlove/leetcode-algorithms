# LeetCode 1245 · 树的直径 / Tree Diameter · Medium
# 配套笔记  ../LT_1245_二叉树与多叉树_树的直径.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2]]] → 2
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #614
# https://leetcode.cn/problems/tree-diameter/
# 两次 DFS、两次显式栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1245.Tree%20Diameter/README.md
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

# 解法 1 · 两次 DFS
# 以 dfs(j, i, t + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 树的直径是最长简单路径。 $n ≤ 10^4$，枚举所有端点对过慢。树上任意点出发的最远点必为某条直径的一端，再从该端走最远即得直径。 两次 DFS：第一次从 $0$ 找到最远点 $a$，第二次从 $a$ 得到距离即为直径长度。树无环，DFS 与 BFS 等价于求最远点。 我们首先任选一个节点，从该节点开始进行深度优先搜索，找到距离该节点最远的节点，记为节点 $a$。然后从节点 $a$ 开始进行深度优先搜索，找到距离节点 $a$ 最远的节点，记为节点 $b$。可以证明，节点 $a$ 和节点 $b$ 之间的路径即为树的直径。 相似题目： - 1522. N 叉树的直径 🔒
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1245.Tree%20Diameter/README.md
class SolutionV1:
    def treeDiameter(self, edges: list[list[int]]) -> int:
        def dfs(i: int, fa: int, t: int):
            for j in g[i]:
                if j != fa:
                    dfs(j, i, t + 1)
            nonlocal ans, a
            if ans < t:
                ans = t
                a = i

        g = defaultdict(list)
        for a, b in edges:
            # 样例 1 中的一步  b=1, g={}, a=0 → g[0]=[1]。
            g[a].append(b)
            g[b].append(a)
        ans = a = 0
        dfs(0, -1, 0)
        dfs(a, -1, 0)
        return ans

# 解法 2 · 两次显式栈
# 树的直径是最长简单路径的边数。 $n ≤ 10^4$，枚举所有端点对再两两求距离无法接受。从任意一点走到最远的点，一定是某条直径的一个端点，再从该端点走到最远就得到直径长度。沿一条链递归时调用深度等于节点数，长度达到 $1000$ 就会超出 Python 的递归上限。因此每次搜索用栈保存 $(\text{节点}, \text{父节点}, \text{距离})$：弹出时若距离更大就记下当前点，再把其余邻接点以距离加一压入。第一次从 $0$ 得到端点 $a$，第二次从 $a$ 得到的最远距离就是直径。 我们从节点 $0$ 出发，用显式栈找出离它最远的节点 $a$，再从 $a$ 做同样的搜索。第二次得到的最远距离就是树的直径。 栈里每个元素是 $(i, fa, t)$，表示走到节点 $i$、父节点为 $fa$、已经经过 $t$ 条边。弹出后如果 $t$ 更大，就更新最远点和答案，然后把除父节点以外的邻接点以距离 $t + 1$ 压入。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1245.Tree%20Diameter/README.md
class SolutionV2:
    def treeDiameter(self, edges: list[list[int]]) -> int:
        n = len(edges) + 1
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)

        def farthest(start: int) -> (int, int):
            ans = 0
            node = start
            stk = [(start, -1, 0)]
            while stk:
                i, fa, t = stk.pop()
                # 边界自测  令 ans 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
                if ans < t:
                    ans = t
                    node = i
                for j in g[i]:
                    if j != fa:
                        stk.append((j, i, t + 1))
            return node, ans

        node, _ = farthest(0)
        return farthest(node)[1]

Solution = SolutionV1



# 解法 3 · 广度优先搜索, 树 动态规划
# 时间 O(／V／ + ／E／)，空间 O(／E／)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/tree-diameter.cpp

class SolutionV3(object):
    def treeDiameter(self, edges):
        """
        :type edges: List[List[int]]
        :rtype: int
        """
        def bfs():
            result = 0
            dp = [0]*len(adj)
            degree = list(map(len, adj))
            q = [u for u in range(len(degree)) if degree[u] == 1]
            while q:
                new_q = []
                for u in q:
                    if degree[u] == 0:
                        continue
                    degree[u] -= 1
                    for v in adj[u]:
                        if degree[v] == 0:
                            continue
                        # 1. result 是滚动维护的历史最大值。新候选 dp[v]+(dp[u]+1) 不能改进时保留原值。
                        result = max(result, dp[v]+(dp[u]+1))
                        # 2. 写入 dp[v] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        dp[v] = max(dp[v], (dp[u]+1))
                        degree[v] -= 1
                        if degree[v] == 1:
                            new_q.append(v)
                q = new_q
            return result
        
        adj = [[] for _ in range(len(edges)+1)]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
        return bfs()


