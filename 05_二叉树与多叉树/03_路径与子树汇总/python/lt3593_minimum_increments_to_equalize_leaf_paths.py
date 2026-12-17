# LeetCode 3593 · 使叶子路径成本相等的最小增量 / Minimum Increments to Equalize Leaf Paths · Medium
# 配套笔记  ../LT_3593_二叉树与多叉树_使叶子路径成本相等的最小增量.md
# 手算样例 1（参数列表 → 参考结果）  [3,[[0,1],[0,2]],[2,1,3]] → 1
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1804
# https://leetcode.cn/problems/minimum-increments-to-equalize-leaf-paths/
# 后序汇总子树最大路径和、DFS
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-increments-to-equalize-leaf-paths.cpp
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/455/c/README.md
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

# 解法 1 · 后序汇总子树最大路径和
# 先确定父子关系，再逆序计算子树内最长根叶路径。每个低于兄弟最大值的分支都需要提升一个节点。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-increments-to-equalize-leaf-paths.cpp
# Time:  O(n)
# Space: O(n)

# iterative dfs
class SolutionV1(object):
    def minIncrease(self, n, edges, cost):
        """
        :type n: int
        :type edges: List[List[int]]
        :type cost: List[int]
        :rtype: int
        """
        def iter_dfs():
            result = n-1
            mx = [0]*len(adj)
            stk = [(1, (0, -1))]
            while stk:
                step, (u, p) = stk.pop()
                if step == 1:
                    stk.append((2, (u, p)))
                    for v in reversed(adj[u]):
                        if v != p:
                            stk.append((1, (v, u)))
                elif step == 2:
                    cnt = 0
                    for v in adj[u]:
                        if v == p or mx[v] < mx[u]:
                            continue
                        if mx[v] > mx[u]:
                            mx[u] = mx[v]
                            cnt = 0
                        # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        cnt += 1
                    result -= cnt
                    mx[u] += cost[u]
            return result

        adj = [[] for _ in range(n)]
        for u, v in edges:
            # 2. 样例 1 中的一步  v=1, adj[0]=[], u=0 → adj[0]=[1]。
            adj[u].append(v)
            adj[v].append(u)
        return iter_dfs()

# 解法 2 · DFS
# 以 dfs(y, x, path_sum) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 注意点权 $cost[i]$ 只能增大，不能减小。 比如一个子树 $x$ 有 $3$ 个叶子，根到叶子的路径和分别为 $2,3,4$。 那么其中的 $2$ 和 $3$ 都要（通过修改叶子的点权）改成 $4$。 修改次数就是不等于最大值的路径和的个数。 现在，从根经过 $x$ 到叶子的路径和都是 $4$。 如果后面要增大这些路径和，只需增大 $cost[x]$，就可以统一增大这些条路径和。这样我们可以视作子树 $x$ 只有一个叶子，且路径和为 $4$。 $\text{DFS}(x)$ 返回从根经过 $x$ 到叶子的最大路径和，对于 $x$ 的儿子 $y$ 返回的最大路径和，统计其中的最大值，以及等于最大值的个数 $cnt$，那么需要修改的节点个数就是 $x$ 的儿子个数减去 $cnt$。 如果 $x$ 是叶子（只有一个邻居），只需返回路径和。
# 时间复杂度：O(n)。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/455/c/README.md
class SolutionV2:
    def minIncrease(self, n: int, edges: List[List[int]], cost: List[int]) -> int:
        g = [[] for _ in range(n)]
        for x, y in edges:
            g[x].append(y)
            g[y].append(x)
        g[0].append(-1)  # 避免误把根节点当作叶子

        def dfs(x: int, fa: int, path_sum: int) -> int:
            path_sum += cost[x]
            if len(g[x]) == 1:
                return path_sum

            # 在根到叶子的 path_sum 中，有 cnt 个 path_sum 等于 max_s
            max_s = cnt = 0
            for y in g[x]:
                if y == fa:
                    continue
                mx = dfs(y, x, path_sum)
                if mx > max_s:
                    max_s = mx
                    cnt = 1
                elif mx == max_s:
                    # 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1

            # 其余小于 max_s 的 path_sum，可以通过增大 cost[y] 的值，改成 max_s
            nonlocal ans
            ans += len(g[x]) - 1 - cnt  # -1 表示减去父节点，len(g[x])-1 是儿子个数
            return max_s

        ans = 0
        dfs(0, -1, 0)
        return ans

Solution = SolutionV1
