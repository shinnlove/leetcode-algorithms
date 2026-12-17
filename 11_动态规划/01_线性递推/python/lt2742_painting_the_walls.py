# LeetCode 2742 · 给墙壁刷油漆 / Painting the Walls · Hard
# 11_动态规划 / 01_线性递推 · 全局 #1225
# https://leetcode.cn/problems/painting-the-walls/
# 记忆化搜索、动态规划 (自顶向下)、动态规划 (自底向上)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2742.Painting%20the%20Walls/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/painting-the-walls.md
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

# 解法 1 · 记忆化搜索
# 付费油漆匠刷第 $i$ 面墙花费 $cost[i]$ 并耗时 $time[i]$，其间免费匠可刷同样数量的墙。枚举付费集合后验证时间，子集数为 $2^n$、 $n≤ 500$，不可行。 从左到右决定当前墙给谁刷：付给费匠则剩余免费额度增加 $time[i]$，给免费匠则额度减 $1$。状态 $(i,j)$ 表示从第 $i$ 面起、当前免费时能为 $j$ 的最少花费；剩余墙数不超过 $j$ 时花费为 $0$。记忆化后复杂度与 $n^2$ 同阶。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2742.Painting%20the%20Walls/README.md
class SolutionV1:
    def paintWalls(self, cost: list[int], time: list[int]) -> int:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(i: int, j: int) -> int:
            if n - i <= j:
                return 0
            if i >= n:
                return inf
            return min(dfs(i + 1, j + time[i]) + cost[i], dfs(i + 1, j - 1))

        n = len(cost)
        return dfs(0, 0)

# 解法 2 · 动态规划 (自顶向下)
# The recursive solution has overlapping subproblems. The state `(i, remain)` can be reached through different paths, and we recompute the same results multiple times. By caching results in a memoization table, we ensure each unique state is computed only once. The table has dimensions `n x (n + 1)` since `remain` ranges from 0 to n.
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/painting-the-walls.md
class SolutionV2:
    def paintWalls(self, cost: List[int], time: List[int]) -> int:
        dp = {}

        def dfs(i, remain):
            if remain <= 0:
                return 0
            if i == len(cost):
                return float("inf")
            if (i, remain) in dp:
                return dp[(i, remain)]

            paint = cost[i] + dfs(i + 1, remain - 1 - time[i])
            skip = dfs(i + 1, remain)
            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[(i, remain)] = min(paint, skip)
            return dp[(i, remain)]

        return dfs(0, len(cost))

# 解法 3 · 动态规划 (自底向上)
# We can convert the top-down solution to bottom-up by filling the DP table iteratively. Starting from the last wall and working backward, we compute the minimum cost for each state. The recurrence relation remains the same: for each wall, we either pay to paint it or skip it, taking the minimum cost.
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/painting-the-walls.md
class SolutionV3:
    def paintWalls(self, cost: List[int], time: List[int]) -> int:
        n = len(cost)
        dp = [[0] * (n + 2) for _ in range(n + 1)]
        for remain in range(1, n + 1):
            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[n][remain] = float("inf")

        for i in range(n - 1, -1, -1):
            for remain in range(1, n + 1):
                paint = cost[i] + dp[i + 1][max(remain - 1 - time[i], 0)]
                skip = dp[i + 1][remain]
                dp[i][remain] = min(paint, skip)

        return dp[0][n]

Solution = SolutionV1
