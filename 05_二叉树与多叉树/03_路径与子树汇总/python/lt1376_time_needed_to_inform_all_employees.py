# LeetCode 1376 · 通知所有员工所需的时间 / Time Needed to Inform All Employees · Medium
# 配套笔记  ../LT_1376_二叉树与多叉树_通知所有员工所需的时间.md
# DFS：树形汇报关系下，从负责人把消息传到全员的时间，边权为该员工的通知耗时。 n \le 10^5，不能对每个叶子单独累加路径。
# 手算样例 1（参数列表 → 参考结果）  [1,0,[-1],[0]] → 0
# 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
# 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1057
# https://leetcode.cn/problems/time-needed-to-inform-all-employees/
# DFS、显式栈、广度优先搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1376.Time%20Needed%20to%20Inform%20All%20Employees/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-needed-to-inform-all-employees.md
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
# 树形汇报关系下，从负责人把消息传到全员的时间，边权为该员工的通知耗时。 $n ≤ 10^5$，不能对每个叶子单独累加路径。建出下属邻接表后， $dfs(i)$ 为 $i$ 通知完其整棵下属树的时间，等于 $informTime[i]$ 加上各直接下属 $dfs(j)$ 的最大者。答案为 $dfs(headID)$。 我们先根据 $manager$ 数组构建邻接表 $g$，其中 $g[i]$ 表示员工 $i$ 的所有直接下属。 接下来，我们设计一个函数 $dfs(i)$，表示从员工 $i$ 开始，将消息通知给他的所有下属（包括直接下属、间接下属）所需要的时间，那么答案就是 $dfs(headID)$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为员工数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1376.Time%20Needed%20to%20Inform%20All%20Employees/README.md
class SolutionV1:
    def numOfMinutes(
        self, n: int, headID: int, manager: list[int], informTime: list[int]
    ) -> int:
        def dfs(i: int) -> int:
            ans = 0
            for j in g[i]:
                # 1. ans 是滚动维护的历史最大值。新候选 dfs(j) + informTime[i] 不能改进时保留原值。
                ans = max(ans, dfs(j) + informTime[i])
            return ans

        g = defaultdict(list)
        for i, x in enumerate(manager):
            # 2. 样例 1 中的一步  i=0, g={}, x=-1 → g[-1]=[0]。
            g[x].append(i)
        return dfs(headID)

# 解法 2 · 显式栈
# 公司的汇报关系是一棵以负责人为根的树，一条边的耗时是该员工的通知时间。 $n ≤ 10^5$，从负责人递归统计每棵下属树的耗时，链上的调用深度就是 $n$，会超出递归栈。 员工 $i$ 通知完整棵下属树的时间，等于他自己的通知耗时加上直接下属中最慢的那一棵。叶子没有下属，时间是 $0$。这个值只依赖子节点已经算完的结果。 显式栈从 $headID$ 出发，按 $(\text{员工}, \text{状态})$ 做后序。进入时先压出栈标记再压下属，离开时取 $informTime[i] + time[j]$ 的最大值。负责人的时间就是答案。 我们先根据 $manager$ 数组构建邻接表 $g$，其中 $g[i]$ 表示员工 $i$ 的所有直接下属。 员工 $i$ 通知完整棵下属树所需的时间，等于 $informTime[i]$ 加上各直接下属对应时间的最大值；没有下属时这个时间是 $0$。用显式栈从 $headID$ 做后序，离开节点时写入该时间。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为员工数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1376.Time%20Needed%20to%20Inform%20All%20Employees/README.md
class SolutionV2:
    def numOfMinutes(
        self, n: int, headID: int, manager: list[int], informTime: list[int]
    ) -> int:
        g = [[] for _ in range(n)]
        for i, x in enumerate(manager):
            if x != -1:
                g[x].append(i)
        time = [0] * n
        stk = [(headID, 0)]
        while stk:
            i, state = stk.pop()
            if state == 0:
                stk.append((i, 1))
                for j in g[i]:
                    stk.append((j, 0))
            else:
                ans = 0
                for j in g[i]:
                    # ans 是滚动维护的历史最大值。新候选 time[j] + informTime[i] 不能改进时保留原值。
                    ans = max(ans, time[j] + informTime[i])
                time[i] = ans
        return time[headID]

# 解法 3 · 广度优先搜索
# Instead of using recursion, we can traverse the tree level by level using `bfs`. We process nodes in waves, tracking the time at which each employee receives the news. The maximum time across all employees gives us the answer. Each node in the queue stores both the employee ID and the time at which they were informed. When we process a node, we inform all their direct reports, adding the manager's inform time to compute whe…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-needed-to-inform-all-employees.md
class SolutionV3:
    def numOfMinutes(self, n: int, headID: int, manager: List[int], informTime: List[int]) -> int:
        adj = defaultdict(list)
        for i in range(n):
            adj[manager[i]].append(i)

        q = deque([(headID, 0)])  # (id, time)
        res = 0

        while q:
            node, time = q.popleft()
            # res 是滚动维护的历史最大值。新候选 time 不能改进时保留原值。
            res = max(res, time)
            for emp in adj[node]:
                q.append((emp, time + informTime[node]))

        return res

Solution = SolutionV1
