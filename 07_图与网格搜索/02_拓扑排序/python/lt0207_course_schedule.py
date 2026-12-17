# LeetCode 207 · 课程表 / Course Schedule · Medium
# 配套笔记  ../LT_0207_图与网格搜索_课程表.md
# 手算样例 1（参数列表 → 参考结果）  [2,[[1,0]]] → true
# 自测  先修关系 [a,b] 表示先读 b 再读 a。没有依赖的课程也要计入总数。
# 07_图与网格搜索 / 02_拓扑排序 · 全局 #11
# https://leetcode.cn/problems/course-schedule/
# 拓扑排序、Cycle Detection (DFS)、Kosaraju 强连通分量判环
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0207.Course%20Schedule/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule.md
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 拓扑排序
# 先修关系构成有向图，能修完所有课当且仅当图中无环。枚举排列检查约束在课程数较大时不可行。 拓扑排序不断取出入度为 $0$ 的课并减少其后继入度；若全部结点都能入队则无环，否则存在环。 对于本题，我们可以将课程看作图中的节点，先修课程看作图中的边，那么我们可以将本题转化为判断有向图中是否存在环。 具体地，我们可以使用拓扑排序的思想，对于每个入度为 $0$ 的节点，我们将其出度的节点的入度减 $1$，直到所有节点都被遍历到。 如果所有节点都被遍历到，说明图中不存在环，那么我们就可以完成所有课程的学习；否则，我们就无法完成所有课程的学习。
# 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别为课程数和先修课程数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0207.Course%20Schedule/README.md
class SolutionV1:
    def canFinish(self, numCourses: int, prerequisites: list[list[int]]) -> bool:
        g = [[] for _ in range(numCourses)]
        indeg = [0] * numCourses
        for a, b in prerequisites:
            # 1. b 是先修课，完成它之后才能减少 a 尚需满足的条件数。
            g[b].append(a)
            indeg[a] += 1
        # 2. 此时所有前置条件已满足，可以加入待修课程。
        q = [i for i, x in enumerate(indeg) if x == 0]
        for i in q:
            numCourses -= 1
            for j in g[i]:
                indeg[j] -= 1
                if indeg[j] == 0:
                    q.append(j)
        # 3. 尚有未完成的课程说明依赖环使它们无法全部解锁。
        return numCourses == 0

# 解法 2 · 三色 DFS 判环
# 以 dfs(crs) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Each course is a node, and each prerequisite is a directed edge. You can finish all courses only if there is no cycle in this directed graph. A cycle means: - Course A needs B - B needs C - C needs A So you’re stuck forever. We use DFS with cycle detection: - While doing DFS, keep track of courses in the current recursion path. - If we visit a course already in the current path → cycle found. - If a course has no prerequisi…
# 时间: O(V + E) 空间: O(V + E)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule.md
class SolutionV2:
    def canFinish(self, numCourses: int, prerequisites: List[List[int]]) -> bool:
        # Map each course to its prerequisites
        preMap = {i: [] for i in range(numCourses)}
        for crs, pre in prerequisites:
            preMap[crs].append(pre)

        # Store all courses along the current DFS path
        visiting = set()

        def dfs(crs):
            if crs in visiting:
                # Cycle detected
                return False
            if preMap[crs] == []:
                return True

            visiting.add(crs)
            for pre in preMap[crs]:
                if not dfs(pre):
                    return False
            visiting.remove(crs)
            preMap[crs] = []
            return True

        for c in range(numCourses):
            if not dfs(c):
                return False
        return True

# 解法 3 · Kosaraju 强连通分量判环
# 先按完成时刻保存节点，再沿反图按完成时刻降序收集强连通分量。含至少两个节点的分量或自环都会让课程无法完成。两趟都使用显式栈。
# 时间 O(V+E)，辅助 O(V+E)。
# 本版依据题面独立实现
class SolutionV3:
    def canFinish(self,n,prerequisites):
        g=[[] for _ in range(n)]; rev=[[] for _ in range(n)]
        for v,u in prerequisites:
            if u==v: return False
            g[u].append(v); rev[v].append(u)
        seen=set(); order=[]
        for root in range(n):
            if root in seen: continue
            stack=[(root,False)]
            while stack:
                u,exit_node=stack.pop()
                if exit_node: order.append(u); continue
                if u in seen: continue
                seen.add(u);stack.append((u,True))
                stack.extend((v,False) for v in g[u] if v not in seen)
        seen.clear()
        for u in reversed(order):
            if u in seen: continue
            # 当前分量若还能沿反图到达未分配节点，就至少包含两个节点。
            seen.add(u)
            if any(v not in seen for v in rev[u]): return False
        return True

Solution = SolutionV1
