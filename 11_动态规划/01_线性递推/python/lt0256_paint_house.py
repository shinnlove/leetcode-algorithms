# LeetCode 256 · 粉刷房子 / Paint House · Medium
# 配套笔记  ../LT_0256_动态规划_粉刷房子.md
# 手算样例 1（参数列表 → 参考结果）  [[[17,2,17],[16,16,5],[14,3,19]]] → 10
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1694
# https://leetcode.cn/problems/paint-house/
# 动态规划、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0256.Paint%20House/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-house.md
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

# 解法 1 · 动态规划
# 相邻房屋颜色不能相同，枚举着色方案过多。第 $i$ 间选某色的最小花费，只依赖上一间另外两色的最小花费。 用三个变量滚动记录刷成三种颜色的累计最小代价，最后取最小者。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 表示房子的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0256.Paint%20House/README.md
class SolutionV1:
    def minCost(self, costs: list[list[int]]) -> int:
        a = b = c = 0
        for ca, cb, cc in costs:
            a, b, c = min(b, c) + ca, min(a, c) + cb, min(a, b) + cc
        return min(a, b, c)

# 解法 2 · 递归
# 以 dfs(i, prevColor) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# We need to paint each house with one of three colors such that no two adjacent houses have the same color. The most natural way to approach this is to consider each house in order and try all valid color choices. For each house, we pick a color different from the previous house, add its cost, and recurse to the next house. By exploring all possible valid combinations, we can find the minimum total cost. This brute force app…
# 时间: O(2 ^ n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-house.md
class SolutionV2:
    def minCost(self, costs: List[List[int]]) -> int:
        n = len(costs)

        def dfs(i, prevColor):
            if i == n:
                return 0

            res = float("inf")
            for c in range(3):
                if c == prevColor:
                    continue
                # res 是滚动维护的历史最小值。新候选 costs[i][c] + dfs(i + 1, c) 不能改进时保留原值。
                res = min(res, costs[i][c] + dfs(i + 1, c))
            return res

        return dfs(0, -1)

# 解法 3 · 动态规划 (自顶向下)
# The recursive solution recomputes the same subproblems many times. For example, computing the minimum cost to paint houses 2 through n starting with color 0 might be calculated multiple times from different paths. We can use memoization to store results for each unique state `(house index, previous color)`. When we encounter the same state again, we simply return the cached result instead of recomputing it.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-house.md
class SolutionV3:
    def minCost(self, costs: List[List[int]]) -> int:
        n = len(costs)
        dp = [[-1] * 4 for _ in range(n)]

        def dfs(i, prevColor):
            if i == n:
                return 0
            if dp[i][prevColor + 1] != -1:
                # 1. 需要交出的状态是 dp[i][prevColor + 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[i][prevColor + 1]

            res = float("inf")
            for c in range(3):
                if c == prevColor:
                    continue
                # 2. res 是滚动维护的历史最小值。新候选 costs[i][c] + dfs(i + 1, c) 不能改进时保留原值。
                res = min(res, costs[i][c] + dfs(i + 1, c))

            dp[i][prevColor + 1] = res
            return res

        return dfs(0, -1)

Solution = SolutionV1
