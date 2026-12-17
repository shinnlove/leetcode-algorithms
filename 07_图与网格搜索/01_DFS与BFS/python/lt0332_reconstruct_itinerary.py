# LeetCode 332 · 重新安排行程 / Reconstruct Itinerary · Hard
# 配套笔记  ../LT_0332_图与网格搜索_重新安排行程.md
# 要求用完每张机票一次，是欧拉路径而非普通 DFS 到达。
# 手算样例 1（参数列表 → 参考结果）  [[["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]] → ["JFK","MUC","LHR","SFO","SJC"]
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #403
# https://leetcode.cn/problems/reconstruct-itinerary/
# 欧拉路径、Hierholzer's Algorithm (Iteration)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0332.Reconstruct%20Itinerary/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reconstruct-flight-path.md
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

# 解法 1 · 欧拉路径
# 以 dfs(f: str) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 每张机票用且仅用一次，行程字典序最小。这是有向图的欧拉路径，Hierholzer 从 `JFK` 出发即可。 先按终点逆序存边，弹出时即得字典序最小的下一条。后序把结点写入答案再反转，保证死胡同先记下、主干后走。题目保证有解。 题目实际上是给定 $n$ 个点和 $m$ 条边，要求从指定的起点出发，经过所有的边恰好一次，使得路径字典序最小。这是一个典型的欧拉路径问题。 由于本题保证了至少存在一种合理的行程，因此，我们直接利用 Hierholzer 算法，输出从起点出发的欧拉路径即可。
# 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 是边的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0332.Reconstruct%20Itinerary/README.md
class SolutionV1:
    def findItinerary(self, tickets: list[list[str]]) -> list[str]:
        def dfs(f: str):
            while g[f]:
                dfs(g[f].pop())
            ans.append(f)

        g = defaultdict(list)
        for f, t in sorted(tickets, reverse=True):
            # 样例 1 中的一步  t="SJC", g={}, f="SFO" → g["SFO"]=["SJC"]。
            g[f].append(t)
        ans = []
        dfs("JFK")
        return ans[::-1]

# 解法 2 · Hierholzer's Algorithm (迭代推进)
# This is the iterative version of Hierholzer’s Algorithm for finding an Eulerian Path. We must: - use every ticket exactly once, - start from `"JFK"`, - and return the lexicographically smallest valid itinerary. Instead of recursion, we simulate the DFS using a stack: - Keep moving forward while tickets exist. - When stuck (no outgoing flights), backtrack and record the airport. Key idea: > Airports are added to the answer o…
# 时间: O(Elog E) 空间: O(E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reconstruct-flight-path.md
class SolutionV2:
    def findItinerary(self, tickets: List[List[str]]) -> List[str]:
        adj = defaultdict(list)
        for src, dst in sorted(tickets)[::-1]:
            adj[src].append(dst)

        stack = ["JFK"]
        res = []

        while stack:
            curr = stack[-1]
            if not adj[curr]:
                res.append(stack.pop())
            else:
                stack.append(adj[curr].pop())

        return res[::-1]

Solution = SolutionV1



# 解法 3 · 深度优先搜索
# 以 dfs(src) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# We must build an itinerary that: - starts from `"JFK"` - uses every ticket exactly once - is lexicographically smallest among all valid itineraries. This DFS solution tries destinations in sorted order. At each airport `src`, we choose one outgoing ticket, remove it (so it can't be reused), and continue DFS. If we reach a dead end before using all tickets, we backtrack: undo the choice and try the next destination. Sorting …
# 时间: O(E * V) 空间: O(E * V)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reconstruct-flight-path.md
class SolutionV3:
    def findItinerary(self, tickets: List[List[str]]) -> List[str]:
        adj = {src: [] for src, dst in tickets}
        # 直接重排 tickets 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        tickets.sort()
        for src, dst in tickets:
            adj[src].append(dst)

        res = ["JFK"]
        def dfs(src):
            if len(res) == len(tickets) + 1:
                return True
            if src not in adj:
                return False

            temp = list(adj[src])
            for i, v in enumerate(temp):
                adj[src].pop(i)
                res.append(v)
                if dfs(v): return True
                adj[src].insert(i, v)
                res.pop()
            return False

        dfs("JFK")
        return res
