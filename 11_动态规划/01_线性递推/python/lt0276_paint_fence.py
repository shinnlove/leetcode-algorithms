# LeetCode 276 · 栅栏涂色 / Paint Fence · Medium
# 配套笔记  ../LT_0276_动态规划_栅栏涂色.md
# 手算样例 1（参数列表 → 参考结果）  [3,2] → 6
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1436
# https://leetcode.cn/problems/paint-fence/
# 动态规划、动态规划（空间优化）、自顶向下 动态规划 (递归 + 记忆化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0276.Paint%20Fence/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-fence.md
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
# 至多连续两根同色，第 $i$ 根要么与前一根不同色，要么相同但前两根必须不同。 令 $f[i]$ 为末两根不同色的方案， $g[i]$ 为末两根同色： $f[i]=(f[i-1]+g[i-1])(k-1)$， $g[i]=f[i-1]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是栅栏的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0276.Paint%20Fence/README.md
class SolutionV1:
    def numWays(self, n: int, k: int) -> int:
        # 1. 样例 1 中的一步  n=3 → f=[0,0,0]。
        f = [0] * n
        g = [0] * n
        f[0] = k
        for i in range(1, n):
            f[i] = (f[i - 1] + g[i - 1]) * (k - 1)
            g[i] = f[i - 1]
        # 2. 需要交出的状态是 f[-1] + g[-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[-1] + g[-1]

# 解法 2 · 动态规划（空间优化）
# $f[i],g[i]$ 只依赖前一项，滚动两个变量即可把空间降为常数。
# 我们发现 f[i] 和 g[i] 只与 f[i - 1] 和 g[i - 1] 有关，因此我们可以使用两个变量 f 和 g 分别记录 f[i - 1] 和 g[i - 1] 的值，从而将空间复杂度优化到 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0276.Paint%20Fence/README.md
class SolutionV2:
    def numWays(self, n: int, k: int) -> int:
        f, g = k, 0
        for _ in range(n - 1):
            ff = (f + g) * (k - 1)
            g = f
            f = ff
        return f + g

# 解法 3 · 自顶向下 动态规划 (递归 + 记忆化)
# 推演 memo[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# The constraint is that no more than two consecutive posts can have the same color. For each post, we can either paint it a different color from the previous post, or paint it the same color (but only if the two previous posts are different). This leads to a recurrence: `totalWays(i) = (k - 1) * (totalWays(i - 1) + totalWays(i - 2))`. The first term handles painting post `i` differently from post `i - 1` (k - 1 choices). The…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/paint-fence.md
class SolutionV3:
    def numWays(self, n: int, k: int) -> int:
        def total_ways(i):
            if i == 1:
                return k
            if i == 2:
                return k * k

            # Check if we have already calculated totalWays(i)
            if i in memo:
                # 需要交出的状态是 memo[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return memo[i]

            # Use the recurrence relation to calculate total_ways(i)
            memo[i] = (k - 1) * (total_ways(i - 1) + total_ways(i - 2))
            return memo[i]

        memo = {}
        return total_ways(n)

Solution = SolutionV1
