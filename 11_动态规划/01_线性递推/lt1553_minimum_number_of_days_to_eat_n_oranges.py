# LeetCode 1553 · 吃掉 N 个橘子的最少天数 / Minimum Number of Days to Eat N Oranges · Hard
# 11_动态规划 / 01_线性递推 · 全局 #1701
# https://leetcode.cn/problems/minimum-number-of-days-to-eat-n-oranges/
# 记忆化搜索、动态规划 (自顶向下)、贪心 + 动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1553.Minimum%20Number%20of%20Days%20to%20Eat%20N%20Oranges/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-days-to-eat-n-oranges.md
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
# 每天可吃 $1$ 个，或在能整除时吃掉一半或三分之二。 $n$ 达 $2× 10^9$，按剩余量递推的数组放不下，一路减一更不可行。 最优策略总是先吃掉 $n\bmod 2$ 或 $n\bmod 3$ 个，以便立刻除以 $2$ 或 $3$。因此 $dfs(n)=1+min(n\bmod 2+dfs(⌊ n/2⌋), n\bmod 3+dfs(⌊ n/3⌋))$。除法使状态沿 $n$ 迅速下降，记忆化后规模约 $O(log^2 n)$。
# 时间复杂度 O(log^2 n)，空间复杂度 O(log^2 n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1553.Minimum%20Number%20of%20Days%20to%20Eat%20N%20Oranges/README.md
class SolutionV1:
    def minDays(self, n: int) -> int:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(n: int) -> int:
            if n < 2:
                return n
            return 1 + min(n % 2 + dfs(n // 2), n % 3 + dfs(n // 3))

        return dfs(n)

# 解法 2 · 动态规划 (自顶向下)
# At each step, we can eat one orange, half the oranges (if divisible by `2`), or two-thirds of the oranges (if divisible by `3`). A naive recursion explores all three options at each state and picks the minimum. The challenge is that `n` can be very large, but memoization helps by caching results for previously computed values. However, this approach still explores too many states because eating one orange at a time creates …
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-days-to-eat-n-oranges.md
class SolutionV2:
    def minDays(self, n: int) -> int:
        dp = {}

        def dfs(n):
            if n == 0:
                return 0
            if n in dp:
                return dp[n]

            res = 1 + dfs(n - 1)
            if n % 3 == 0:
                res = min(res, 1 + dfs(n // 3))
            if n % 2 == 0:
                res = min(res, 1 + dfs(n // 2))

            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[n] = res
            return res

        return dfs(n)

# 解法 3 · 贪心 + 动态规划 (自顶向下)
# The key optimization is recognizing that we should always try to divide rather than subtract one repeatedly. Instead of exploring `n - 1` recursively (which creates exponentially many states), we can directly compute how many subtractions are needed to reach a divisible number. To reach a number divisible by `2`, we need `n % 2` subtractions. To reach a number divisible by `3`, we need `n % 3` subtractions. By adding these …
# 时间: O(log n) 空间: O(log n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-days-to-eat-n-oranges.md
class SolutionV3:
    def minDays(self, n: int) -> int:
        dp = {0: 0, 1: 1}

        def dfs(n):
            if n in dp:
                return dp[n]

            res = 1 + (n % 2) + dfs(n // 2)
            res = min(res, 1 + (n % 3) + dfs(n // 3))
            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[n] = res
            return res

        return dfs(n)

Solution = SolutionV1
