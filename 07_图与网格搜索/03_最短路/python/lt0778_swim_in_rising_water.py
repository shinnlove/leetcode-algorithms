# LeetCode 778 · 水位上升的泳池中游泳 / Swim in Rising Water · Hard
# 配套笔记  ../LT_0778_图与网格搜索_水位上升的泳池中游泳.md
# 给定水位后判断起终点连通。
# 手算样例 1（参数列表 → 参考结果）  [[[0,2],[1,3]]] → 3
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #466
# https://leetcode.cn/problems/swim-in-rising-water/
# 并查集、深度优先搜索、二分查找 + DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0778.Swim%20in%20Rising%20Water/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swim-in-rising-water.md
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

# 解法 1 · 并查集
# 水位随时间上涨，时刻 $t$ 只能走高度 $≤ t$ 的格子，求从左上到右下的最早时刻。高度是 $0..n^2-1$ 的排列，可按高度从低到高加入格子。 加入高度为 $t$ 的格并与已加入的四邻连通后，若起点与终点连通，则 $t$ 就是答案。并查集维护连通。 先把高度映射到坐标，再按 $t$ 递增合并。时间 $O(n^2 \alpha)$。 我们可以将每个位置 $(i, j)$ 映射为一个编号 $id = i × n + j$，并使用并查集维护连通分量。 我们首先用一个一维数组 $hi$ 记录每个高度对应的位置编号，即 $hi[h]$ 表示高度为 $h$ 的位置编号。 然后我们从高度 $0$ 开始遍历到高度 $n^2 - 1$，对于每个高度 $t$，我们将位置 $hi[t]$ 与其四个相邻且高度不超过 $t$ 的位置进行合并。如果合并后，位置 $0$ 和位置 $n^2 - 1$ 连通了，那么我们就找到了最小的时间 $t$，返回 $t$ 即可。
# 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)。其中 n 是矩阵的边长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0778.Swim%20in%20Rising%20Water/README.md
class SolutionV1:
    def swimInWater(self, grid: list[list[int]]) -> int:
        def find(x: int) -> int:
            if p[x] != x:
                # 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x])
            return p[x]

        n = len(grid)
        m = n * n
        p = list(range(m))
        # 2. 样例 1 中的一步  m=4 → hi=[0,0,0,0]。
        hi = [0] * m
        for i, row in enumerate(grid):
            for j, h in enumerate(row):
                hi[h] = i * n + j
        # 3. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        for t in range(m):
            x, y = divmod(hi[t], n)
            for dx, dy in pairwise(dirs):
                nx, ny = x + dx, y + dy
                if 0 <= nx < n and 0 <= ny < n and grid[nx][ny] <= t:
                    p[find(x * n + y)] = find(nx * n + ny)
            if find(0) == find(m - 1):
                return t
        return 0

# 解法 2 · 深度优先搜索
# 以 dfs(node, t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Here we turn the problem into a yes/no question: > “If the water level is `t`, can I reach the bottom-right?” At water level `t`, you are only allowed to step on cells with `grid[r][c] <= t`. So we try a DFS that only walks through “allowed” cells. Then we increase `t` gradually from the smallest possible height to the largest, and return the first `t` where reaching the end becomes possible.
# 时间: O(n ^ 4) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swim-in-rising-water.md
class SolutionV2:
    def swimInWater(self, grid: List[List[int]]) -> int:
        n = len(grid)
        visit = [[False] * n for _ in range(n)]
        minH = maxH = grid[0][0]
        for row in range(n):
            # maxH 是滚动维护的历史最大值。新候选 max(grid[row]) 不能改进时保留原值。
            maxH = max(maxH, max(grid[row]))
            minH = min(minH, min(grid[row]))

        def dfs(node, t):
            r, c = node
            if (min(r, c) < 0 or max(r, c) >= n or
                visit[r][c] or grid[r][c] > t):
                return False
            if r == (n - 1) and c == (n - 1):
                return True
            visit[r][c] = True
            return (dfs((r + 1, c), t) or
                    dfs((r - 1, c), t) or
                    dfs((r, c + 1), t) or
                    dfs((r, c - 1), t))

        for t in range(minH, maxH):
            if dfs((0, 0), t):
                return t
            for r in range(n):
                for c in range(n):
                    visit[r][c] = False

        return maxH

# 解法 3 · 二分查找 + DFS
# 以 dfs(node, t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Instead of trying every water level `t` one by one, we binary search the answer. Key idea: - If you can reach the bottom-right at water level `t`, then you can also reach it at any higher level (`t+1, t+2, ...`). - If you cannot reach at `t`, you also cannot reach at any lower level. So the condition “reachable at `t`” is monotonic → perfect for binary search. To test a fixed `t`, run a DFS from `(0,0)` and only move throug…
# 时间: O(n ^ 2 log n) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/swim-in-rising-water.md
class SolutionV3:
    def swimInWater(self, grid: List[List[int]]) -> int:
        n = len(grid)
        visit = [[False] * n for _ in range(n)]
        minH = maxH = grid[0][0]
        for row in range(n):
            # maxH 是滚动维护的历史最大值。新候选 max(grid[row]) 不能改进时保留原值。
            maxH = max(maxH, max(grid[row]))
            minH = min(minH, min(grid[row]))

        def dfs(node, t):
            r, c = node
            if (min(r, c) < 0 or max(r, c) >= n or
                visit[r][c] or grid[r][c] > t):
                return False
            if r == (n - 1) and c == (n - 1):
                return True
            visit[r][c] = True
            return (dfs((r + 1, c), t) or
                    dfs((r - 1, c), t) or
                    dfs((r, c + 1), t) or
                    dfs((r, c - 1), t))

        l, r = minH, maxH
        while l < r:
            m = (l + r) >> 1
            if dfs((0, 0), m):
                r = m
            else:
                l = m + 1
            for row in range(n):
                for col in range(n):
                    visit[row][col] = False

        return r

Solution = SolutionV1
