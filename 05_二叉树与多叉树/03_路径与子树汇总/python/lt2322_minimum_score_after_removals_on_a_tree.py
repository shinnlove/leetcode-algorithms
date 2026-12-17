# LeetCode 2322 · 从树中删除边的最小分数 / Minimum Score After Removals on a Tree · Hard
# 配套笔记  ../LT_2322_二叉树与多叉树_从树中删除边的最小分数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,5,5,4,11],[[0,1],[1,2],[1,3],[3,4]]] → 9
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1266
# https://leetcode.cn/problems/minimum-score-after-removals-on-a-tree/
# DFS + 子树异或和、显式栈 + 子树异或和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2322.Minimum%20Score%20After%20Removals%20on%20a%20Tree/README.md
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

# 解法 1 · DFS + 子树异或和
# 删两条边得到三块，分数为三块异或和的极差。 $n ≤ 1000$，枚举边对再各算一遍异或过于笨重。整树异或 $s$ 固定，一块的异或等于其子树异或。 先指定一条被删边，得到含根块异或 $s_1$。再在该块内 DFS，每个子树异或 $s_2$ 对应第二条删除。三块即为 $s\oplus s_1$、 $s_2$、 $s_1\oplus s_2$。枚举根与邻边覆盖所有无序边对。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2322.Minimum%20Score%20After%20Removals%20on%20a%20Tree/README.md
class SolutionV1:
    def minimumScore(self, nums: list[int], edges: list[list[int]]) -> int:
        def dfs(i: int, fa: int) -> int:
            res = nums[i]
            for j in g[i]:
                if j != fa:
                    res ^= dfs(j, i)
            return res

        def dfs2(i: int, fa: int) -> int:
            nonlocal s, s1, ans
            res = nums[i]
            for j in g[i]:
                if j != fa:
                    s2 = dfs2(j, i)
                    res ^= s2
                    mx = max(s ^ s1, s2, s1 ^ s2)
                    mn = min(s ^ s1, s2, s1 ^ s2)
                    # 1. ans 是滚动维护的历史最小值。新候选 mx - mn 不能改进时保留原值。
                    ans = min(ans, mx - mn)
            return res

        g = defaultdict(list)
        for a, b in edges:
            # 2. 样例 1 中的一步  b=1, g={}, a=0 → g[0]=[1]。
            g[a].append(b)
            g[b].append(a)
        s = reduce(lambda x, y: x ^ y, nums)
        n = len(nums)
        ans = inf
        for i in range(n):
            for j in g[i]:
                s1 = dfs(i, j)
                dfs2(i, j)
        return ans

# 解法 2 · 显式栈 + 子树异或和
# 删去两条边会得到三个连通块，分数是这三块异或和的极差。 $n ≤ 1000$，若对每对边都重新遍历整棵树，常数会偏大。整树异或 $s$ 是定值，删去一条边后，一侧连通块的异或等于按该边定向后的子树异或。先枚举第一条被删边，求出含当前根的那一块异或 $s_1$，再把该块里每个子树异或 $s_2$ 当作第二条删除，三块就是 $s \oplus s_1$、 $s_2$ 和 $s_1 \oplus s_2$。沿一条链递归计算这些子树异或时，调用深度等于节点数，在 $n = 1000$ 时会超出 Python 的递归上限。因此栈中保存 $(\text{节点}, \text{父节点}, \text{状态})$：状态 $0$ 先压入退出标记再压入子节点，状态 $1$ 在子树异或就绪后写回当前节点。第一次栈求出 $s_1$，第二次栈对每个子树 $s_2$ 更新极差。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是树的节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2322.Minimum%20Score%20After%20Removals%20on%20a%20Tree/README.md
class SolutionV2:
    def minimumScore(self, nums: list[int], edges: list[list[int]]) -> int:
        n = len(nums)
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        s = 0
        for x in nums:
            s ^= x

        def component_xor(root: int, ban: int) -> int:
            sub = [0] * n
            stk = [(root, ban, 0)]
            while stk:
                i, fa, state = stk.pop()
                if state == 0:
                    stk.append((i, fa, 1))
                    for j in g[i]:
                        if j != fa:
                            stk.append((j, i, 0))
                else:
                    res = nums[i]
                    for j in g[i]:
                        if j != fa:
                            res ^= sub[j]
                    sub[i] = res
            return sub[root]

        def collect(root: int, ban: int, s1: int) -> None:
            nonlocal ans
            sub = [0] * n
            stk = [(root, ban, 0)]
            while stk:
                i, fa, state = stk.pop()
                if state == 0:
                    stk.append((i, fa, 1))
                    for j in g[i]:
                        if j != fa:
                            stk.append((j, i, 0))
                else:
                    res = nums[i]
                    for j in g[i]:
                        if j != fa:
                            s2 = sub[j]
                            res ^= s2
                            mx = max(s ^ s1, s2, s1 ^ s2)
                            mn = min(s ^ s1, s2, s1 ^ s2)
                            # ans 是滚动维护的历史最小值。新候选 mx - mn 不能改进时保留原值。
                            ans = min(ans, mx - mn)
                    sub[i] = res

        ans = inf
        for i in range(n):
            for j in g[i]:
                s1 = component_xor(i, j)
                collect(i, j, s1)
        return ans

Solution = SolutionV1



# 解法 3 · 深度优先搜索 with 递归
# 以 dfs(u, p) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-score-after-removals-on-a-tree.cpp

class SolutionV3(object):
    def minimumScore(self, nums, edges):
        """
        :type nums: List[int]
        :type edges: List[List[int]]
        :rtype: int
        """
        def is_ancestor(a, b):
            return left[a] <= left[b] and right[b] <= right[a]

        def dfs(u, p):
            left[u] = cnt[0]
            cnt[0] += 1
            for v in adj[u]:
                if v == p:
                    continue
                dfs(v, u)
                nums[u] ^= nums[v]
            right[u] = cnt[0]
                
        adj = [[] for _ in range(len(nums))]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
        cnt = [0]
        left = [0]*len(nums)
        right = [0]*len(nums)
        dfs(0, -1)
        result = float("inf")
        for i in range(1, len(nums)):
            for j in range(i+1, len(nums)):
                if is_ancestor(i, j):
                    a, b, c = nums[0]^nums[i], nums[i]^nums[j], nums[j]
                elif is_ancestor(j, i):
                    a, b, c = nums[0]^nums[j], nums[j]^nums[i], nums[i]
                else:
                    a, b, c = nums[0]^nums[i]^nums[j], nums[i], nums[j]
                # result 是滚动维护的历史最小值。新候选 max(a, b, c)-min(a, b, c) 不能改进时保留原值。
                result = min(result, max(a, b, c)-min(a, b, c))
        return result
            

