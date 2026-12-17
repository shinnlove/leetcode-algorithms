# LeetCode 2925 · 在树上执行操作以后得到的最大分数 / Maximum Score After Applying Operations on a Tree · Medium
# 配套笔记  ../LT_2925_动态规划_在树上执行操作以后得到的最大分数.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2],[0,3],[2,4],[4,5]],[5,2,5,2,1,1]] → 11
# 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
# 11_动态规划 / 07_区间与树形DP · 全局 #1802
# https://leetcode.cn/problems/maximum-score-after-applying-operations-on-a-tree/
# 树形 DP、树形 DP + 显式栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2925.Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree/README.md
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

# 解法 1 · 树形 DP
# 以 dfs(j, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 树上每条根到叶的路径必须留下至少一个未选节点，其余节点值可计入得分。若直接枚举每个点选或不选，需保证所有路径约束，状态过多。树形 DP 把约束收束到子树：要么不选根，则子树可全选；要么选根，则每个子树内部仍须各自留下一个未选点。 $dfs$ 返回子树总和以及「满足路径约束的最大选取」。叶子只能不选自身才能留下未选点，故第二维为 $0$。非叶取 $max(values[i]+b, a)$，其中 $a$ 为子树全和、 $b$ 为子树均已合法。答案是根的第二维。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2925.Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree/README.md
class SolutionV1:
    def maximumScoreAfterOperations(
        self, edges: list[list[int]], values: list[int]
    ) -> int:
        def dfs(i: int, fa: int = -1) -> (int, int):
            a = b = 0
            leaf = True
            for j in g[i]:
                if j != fa:
                    leaf = False
                    aa, bb = dfs(j, i)
                    a += aa
                    b += bb
            if leaf:
                return values[i], 0
            return values[i] + a, max(values[i] + b, a)

        g = [[] for _ in range(len(values))]
        for a, b in edges:
            # 样例 1 中的一步  b=1, g[0]=[], a=0 → g[0]=[1]。
            g[a].append(b)
            g[b].append(a)
        return dfs(0)[1]

# 解法 2 · 树形 DP + 显式栈
# 每条从根到叶子的路径都必须留下至少一个未选节点，其余节点的值可以计入得分。若对每个节点分别枚举选或不选，还要同时满足全部路径约束，状态规模随路径数增长，在 $n ≤ 2 × 10^4$ 时无法承受。把决策收束到子树之后，当前节点不选则各子树可以整棵取走，当前节点选中则每个子树内部仍须各自合法；这两种选择只依赖子树全和与合法得分，与子节点的处理顺序无关。沿一条链递归填写这对数值时，调用深度等于节点数，会超出 Python 的递归上限。因此栈中保存 $(\text{节点}, \text{父节点}, \text{状态})$：状态 $0$ 先压入退出标记再压入子节点，状态 $1$ 在子结果就绪后写入当前节点。叶子的第二维为 $0$，非叶取 $max(values[i]+b, a)$，答案是根的第二维。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2925.Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree/README.md
class SolutionV2:
    def maximumScoreAfterOperations(
        self, edges: list[list[int]], values: list[int]
    ) -> int:
        n = len(values)
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        sub = [(0, 0)] * n
        stk = [(0, -1, 0)]
        while stk:
            i, fa, state = stk.pop()
            if state == 0:
                stk.append((i, fa, 1))
                for j in g[i]:
                    if j != fa:
                        stk.append((j, i, 0))
            else:
                a = b = 0
                leaf = True
                for j in g[i]:
                    if j != fa:
                        leaf = False
                        aa, bb = sub[j]
                        a += aa
                        b += bb
                if leaf:
                    sub[i] = (values[i], 0)
                else:
                    sub[i] = (values[i] + a, max(values[i] + b, a))
        # 需要交出的状态是 sub[0][1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return sub[0][1]

Solution = SolutionV1



# 解法 3 · 显式栈深搜, 树 动态规划
# 推演 dp[u] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-score-after-applying-operations-on-a-tree.cpp
# Time:  O(n)
# Space: O(n)

# iterative dfs, tree dp
class SolutionV3(object):
    def maximumScoreAfterOperations(self, edges, values):
        """
        :type edges: List[List[int]]
        :type values: List[int]
        :rtype: int
        """
        def iter_dfs():
            dp = [0]*len(values)
            stk = [(1, 0, -1)]
            while stk:
                step, u, p = stk.pop() 
                if step == 1:
                    if len(adj[u]) == (1 if u else 0):
                        dp[u] = values[u]
                        continue
                    stk.append((2, u, p))
                    for v in reversed(adj[u]):
                        if v != p:
                            stk.append((1, v, u))
                elif step == 2:
                    # 写入 dp[u] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[u] = min(sum(dp[v] for v in adj[u] if v != p), values[u])  # min(pick u, not pick u)
            return dp[0]

        adj = [[] for _ in range(len(values))]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
        return sum(values)-iter_dfs()


