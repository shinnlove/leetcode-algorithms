# LeetCode 1197 · 进击的骑士 / Minimum Knight Moves · Medium
# 配套笔记  ../LT_1197_图与网格搜索_进击的骑士.md
# 无穷棋盘最短路，利用对称性限制搜索。
# 手算样例 1（参数列表 → 参考结果）  [2,1] → 1
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #497
# https://leetcode.cn/problems/minimum-knight-moves/
# BFS、双向 BFS、DFS (深度优先搜索) with 记忆化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1197.Minimum%20Knight%20Moves/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-knight-moves.md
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

# 解法 1 · BFS
# 骑士每步八向跳跃，最少步数即网格最短路。从 $(0,0)$ 做 BFS，首次到达 $(x,y)$ 的层数即答案。坐标范围有限，哈希记录访问避免重复入队。对称性虽可缩小象限，朴素 BFS 已能通过。 BFS 最短路模型。本题搜索空间不大，可以直接使用朴素 BFS，以下题解中还提供了双向 BFS 的题解代码，仅供参考。 双向 BFS 是 BFS 常见的一个优化方法，主要实现思路如下： 1. 创建两个队列 q1, q2 分别用于“起点 -> 终点”、“终点 -> 起点”两个方向的搜索； 2. 创建两个哈希表 m1, m2 分别记录访问过的节点以及对应的扩展次数（步数）； 3. 每次搜索时，优先选择元素数量较少的队列进行搜索扩展，如果在扩展过程中，搜索到另一个方向已经访问过的节点，说明找到了最短路径； 4. 只要其中一个队列为空，说明当前方向的搜索已经进行不下去了，说明起点到终点不连通，无需继续搜索。
# 按搜索区域内状态数 V 计，时间 O(V)，空间 O(V)，每格最多八条边。朴素版另分配 700×700 visited；固定坐标偏移只适用于本题给定范围。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1197.Minimum%20Knight%20Moves/README.md
class SolutionV1:
    def minKnightMoves(self, x: int, y: int) -> int:
        q = deque([(0, 0)])
        ans = 0
        vis = {(0, 0)}
        dirs = ((-2, 1), (-1, 2), (1, 2), (2, 1), (2, -1), (1, -2), (-1, -2), (-2, -1))
        while q:
            # 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                i, j = q.popleft()
                if (i, j) == (x, y):
                    return ans
                for a, b in dirs:
                    c, d = i + a, j + b
                    if (c, d) not in vis:
                        vis.add((c, d))
                        q.append((c, d))
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return -1

# 解法 2 · 双向 BFS
# 方法一从单侧扩展，距原点较远时队列更宽。双向 BFS 从起点与终点同时扩展，优先推进更短的一侧，两侧访问集合相交即为最短路，扩展结点数通常更少。 从起点和终点同时广搜骑士跳，两侧相遇即最少步数。
# 按搜索区域内状态数 V 计，时间 O(V)，空间 O(V)，每格最多八条边。朴素版另分配 700×700 visited；固定坐标偏移只适用于本题给定范围。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1197.Minimum%20Knight%20Moves/README.md
class SolutionV2:
    def minKnightMoves(self, x: int, y: int) -> int:
        def extend(m1, m2, q):
            # 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for _ in range(len(q)):
                i, j = q.popleft()
                step = m1[(i, j)]
                for a, b in (
                    (-2, 1),
                    (-1, 2),
                    (1, 2),
                    (2, 1),
                    (2, -1),
                    (1, -2),
                    (-1, -2),
                    (-2, -1),
                ):
                    x, y = i + a, j + b
                    if (x, y) in m1:
                        continue
                    if (x, y) in m2:
                        return step + 1 + m2[(x, y)]
                    q.append((x, y))
                    m1[(x, y)] = step + 1
            return -1

        if (x, y) == (0, 0):
            return 0
        q1, q2 = deque([(0, 0)]), deque([(x, y)])
        m1, m2 = {(0, 0): 0}, {(x, y): 0}
        while q1 and q2:
            t = extend(m1, m2, q1) if len(q1) <= len(q2) else extend(m2, m1, q2)
            if t != -1:
                return t
        return -1

# 解法 3 · DFS (深度优先搜索) with 记忆化
# 以 dfs(x, y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Due to the knight's movement symmetry, we only need to consider the first quadrant (positive `x` and `y`). The minimum moves to reach `(-x, y)`, `(x, -y)`, or `(-x, -y)` are the same as reaching `(x, y)`. We can define a recursive relation: the minimum moves to reach `(x, y)` equals `1` plus the minimum of reaching `(|x-1|, |y-2|)` or `(|x-2|, |y-1|)`. The absolute values keep us in the first quadrant, and memoization preve…
# 时间: O(／x · y／) 空间: O(／x · y／)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-knight-moves.md
class SolutionV3:
    def minKnightMoves(self, x: int, y: int) -> int:
        memo = {}

        def dfs(x, y):
            if (x, y) in memo:
                return memo[(x, y)]

            if x + y == 0:
                # base case: (0, 0)
                return 0
            elif x + y == 2:
                # base case: (1, 1), (0, 2), (2, 0)
                return 2
            else:
                # 写入 memo[(x, y)] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                memo[(x, y)] = min(dfs(abs(x - 1), abs(y - 2)), dfs(abs(x - 2), abs(y - 1))) + 1
                return memo[(x, y)]

        return dfs(abs(x), abs(y))

Solution = SolutionV1
