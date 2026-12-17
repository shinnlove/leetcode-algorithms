# LeetCode 473 · 火柴拼正方形 / Matchsticks to Square · Medium
# 10_回溯 / 02_约束搜索与剪枝 · 全局 #441
# https://leetcode.cn/problems/matchsticks-to-square/
# 排序 + 回溯、动态规划 (Bit Mask)、回溯 (枚举所有候选)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0473.Matchsticks%20to%20Square/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matchsticks-to-square.md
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

# 解法 1 · 排序 + 回溯
# 四边等长即总和能被 $4$ 整除，且没有一根超过边长。把火柴分配到四条边， $n≤ 15$，朴素 $4^n$ 需剪枝。 从大到小放：当前棍尝试加入每条尚未超长的边，相同长度的边只试一次。边长或最大棍不合法则直接失败。 大棍先放更容易提前超限；相等边去重避免对称状态。 用 $edges[i]$ 记录正方形每条边当前的长度，对于第 $u$ 根火柴，尝试把它加到 $edges[i]$ 每条边，若加入后 $edges[i]$ 不超过正方形期望长度 $x$，则继续往下递归 $u+1$ 根火柴。若所有火柴都能被加入，说明满足拼成正方形的要求。 这里对 $matchsticks$ 从大到小排序，可以减少搜索次数。
# 时间复杂度 O(4^n)。其中 n 表示 matchsticks 的长度。每根火柴可以被放入正方形的 4 条边，共有 n 根火柴。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0473.Matchsticks%20to%20Square/README.md
class SolutionV1:
    def makesquare(self, matchsticks: list[int]) -> bool:
        def dfs(u):
            if u == len(matchsticks):
                return True
            for i in range(4):
                if i > 0 and edges[i - 1] == edges[i]:
                    continue
                edges[i] += matchsticks[u]
                if edges[i] <= x and dfs(u + 1):
                    return True
                edges[i] -= matchsticks[u]
            return False

        x, mod = divmod(sum(matchsticks), 4)
        if mod or x < max(matchsticks):
            return False
        edges = [0] * 4
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        matchsticks.sort(reverse=True)
        return dfs(0)

# 解法 2 · 动态规划 (Bit Mask)
# We can represent which matchsticks have been used with a bitmask. For each subset of matchsticks, we track the current "partial side" length (sum modulo target side length). If we can use all matchsticks such that each completed side reaches exactly the target length, we have a valid square. Memoization avoids recomputing results for the same subset.
# 时间: O(n * 2 ^ n) 空间: O(n + 2 ^ n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matchsticks-to-square.md
class SolutionV2:
    def makesquare(self, matchsticks: List[int]) -> bool:
        total_length = sum(matchsticks)
        if total_length % 4 != 0:
            return False

        length = total_length // 4
        if max(matchsticks) > length:
            return False

        n = len(matchsticks)
        dp = [float("-inf")] * (1 << n)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        matchsticks.sort(reverse=True)

        def dfs(mask):
            if mask == 0:
                return 0
            if dp[mask] != float("-inf"):
                return dp[mask]

            for i in range(n):
                if mask & (1 << i):
                    res = dfs(mask ^ (1 << i))
                    if res >= 0 and res + matchsticks[i] <= length:
                        # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                        dp[mask] = (res + matchsticks[i]) % length
                        return dp[mask]
                    if mask == (1 << n) - 1:
                        dp[mask] = -1
                        return -1

            dp[mask] = -1
            return -1

        return not dfs((1 << n) - 1)

# 解法 3 · 回溯 (枚举所有候选)
# To form a square, we need to partition matchsticks into `4` groups with equal sums. Each matchstick must be assigned to exactly one side. We try placing each matchstick on each of the `4` sides recursively. If we successfully place all matchsticks and all `4` sides have equal length, we found a valid square.
# 时间: O(4 ^ n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/matchsticks-to-square.md
class SolutionV3:
    def makesquare(self, matchsticks: List[int]) -> bool:
        if sum(matchsticks) % 4 != 0:
            return False

        sides = [0] * 4

        def dfs(i):
            if i == len(matchsticks):
                return sides[0] == sides[1] == sides[2] == sides[3]

            for side in range(4):
                sides[side] += matchsticks[i]
                if dfs(i + 1):
                    return True
                sides[side] -= matchsticks[i]

            return False

        return dfs(0)

Solution = SolutionV1
