# LeetCode 2973 · 树中每个节点放置的金币数目 / Find Number of Coins to Place in Tree Nodes · Hard
# 配套笔记  ../LT_2973_二叉树与多叉树_树中每个节点放置的金币数目.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2],[0,3],[0,4],[0,5]],[1,2,3,4,5,6]] → [120,1,1,1,1,1]
# 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
# 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1907
# https://leetcode.cn/problems/find-number-of-coins-to-place-in-tree-nodes/
# DFS + 排序、显式栈 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2973.Find%20Number%20of%20Coins%20to%20Place%20in%20Tree%20Nodes/README.md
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

# 解法 1 · DFS + 排序
# 子树不足三个节点则放 $1$；否则放三个 $cost$ 乘积的最大值（若为负则 $0$）。乘积最大只可能来自三个最大正数，或两个最小负数配一个最大正数。子树节点可达 $n$，不能把全部 $cost$ 上传。 DFS 返回排序后的值，只保留最小两个与最大三个。合并儿子后排序截断，再算当前节点的答案。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是节点的数目。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2973.Find%20Number%20of%20Coins%20to%20Place%20in%20Tree%20Nodes/README.md
class SolutionV1:
    def placedCoins(self, edges: list[list[int]], cost: list[int]) -> list[int]:
        def dfs(a: int, fa: int) -> list[int]:
            res = [cost[a]]
            for b in g[a]:
                if b != fa:
                    res.extend(dfs(b, a))
            # 1. 直接重排 res 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            res.sort()
            if len(res) >= 3:
                ans[a] = max(res[-3] * res[-2] * res[-1], res[0] * res[1] * res[-1], 0)
            if len(res) > 5:
                res = res[:2] + res[-3:]
            return res

        n = len(cost)
        g = [[] for _ in range(n)]
        for a, b in edges:
            # 2. 样例 1 中的一步  b=1, g[0]=[], a=0 → g[0]=[1]。
            g[a].append(b)
            g[b].append(a)
        ans = [1] * n
        dfs(0, -1)
        return ans

# 解法 2 · 显式栈 + 排序
# 子树不足三个节点则放 $1$ 枚金币，否则放置三个开销乘积的最大值，乘积为负时放 $0$。最大乘积只可能是三个最大开销，或两个最小开销配上最大开销。子树节点数可达 $n$，不能把全部开销向上传递，因此每个子树只保留最小的两个和最大的三个。沿一条链递归合并这些值时，调用深度等于节点数， $n$ 达到 $1000$ 就会超出 Python 的递归上限，而 $n$ 最大为 $2 × 10^4$。栈中保存 $(\text{节点}, \text{父节点}, \text{状态})$：状态 $0$ 先压入退出标记再压入子节点，状态 $1$ 在子列表就绪后合并、排序并截断，同时写下当前答案。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是节点的数目。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2973.Find%20Number%20of%20Coins%20to%20Place%20in%20Tree%20Nodes/README.md
class SolutionV2:
    def placedCoins(self, edges: list[list[int]], cost: list[int]) -> list[int]:
        n = len(cost)
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        ans = [1] * n
        sub = [None] * n
        stk = [(0, -1, 0)]
        while stk:
            a, fa, state = stk.pop()
            if state == 0:
                stk.append((a, fa, 1))
                for b in g[a]:
                    if b != fa:
                        stk.append((b, a, 0))
            else:
                res = [cost[a]]
                for b in g[a]:
                    if b != fa:
                        res.extend(sub[b])
                # 直接重排 res 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                res.sort()
                if len(res) >= 3:
                    ans[a] = max(
                        res[-3] * res[-2] * res[-1], res[0] * res[1] * res[-1], 0
                    )
                if len(res) > 5:
                    res = res[:2] + res[-3:]
                sub[a] = res
        return ans

Solution = SolutionV1



# 解法 3 · 显式栈深搜
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-number-of-coins-to-place-in-tree-nodes.cpp
# Time:  O(n)
# Space: O(n)

# iterative dfs
class SolutionV3(object):
    def placedCoins(self, edges, cost):
        """
        :type edges: List[List[int]]
        :type cost: List[int]
        :rtype: List[int]
        """
        def iter_dfs():
            result = [0]*len(cost)
            stk = [(1, (0, -1, [cost[0]]))]
            while stk:
                step, args = stk.pop()
                if step == 1:
                    u, p, ret = args
                    stk.append((4, (u, ret)))
                    stk.append((2, (u, p, 0, ret)))
                elif step == 2:
                    u, p, i, ret = args
                    if i == len(adj[u]):
                        continue
                    v = adj[u][i]
                    stk.append((2, (u, p, i+1, ret)))
                    if v == p:
                        continue
                    new_ret = [cost[v]]
                    stk.append((3, (new_ret, ret)))
                    stk.append((1, (v, u, new_ret)))
                elif step == 3:
                    new_ret, ret = args
                    ret.extend(new_ret)
                    # 直接重排 ret 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                    ret.sort()
                    if len(ret) > 5:
                        ret = ret[:2]+ret[-3:]
                elif step == 4:
                    u, ret = args
                    result[u] = 1 if len(ret) < 3 else max(ret[0]*ret[1]*ret[-1], ret[-3]*ret[-2]*ret[-1], 0)
            return result
                
        adj = [[] for _ in range(len(cost))]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
        return iter_dfs()


