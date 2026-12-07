# LeetCode 416 · 分割等和子集 / Partition Equal Subset Sum · Medium
# 11_动态规划 / 04_背包与计数 · 全局 #50
# https://leetcode.cn/problems/partition-equal-subset-sum/
# 动态规划、动态规划（空间优化）、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0416.Partition%20Equal%20Subset%20Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-equal-subset-sum.md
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
# 等和划分即能否选出一个子集，其和为总和的一半。总和为奇数则不可能。子集枚举在 $n≤ 200$ 时不可行。 这是容量为 $m=s/2$ 的 $0$-$1$ 背包：令 $f[i][j]$ 表示前 $i$ 个数能否凑出 $j$，转移为选或不选 $x$。 $n$ 与 $m$ 的乘积可接受。 先判奇偶再填表，空集对应 $f[0][0]=true$，保证转移有起点。 我们先计算出数组的总和 $s$，如果总和是奇数，那么一定不能分割成两个和相等的子集，直接返回 $false$。如果总和是偶数，我们记目标子集的和为 $m = \frac{s}{2}$，那么问题就转化成了：是否存在一个子集，使得其元素的和为 $m$。 我们定义 $f[i][j]$ 表示前 $i$ 个数中选取若干个数，使得其元素的和恰好为 $j$。初始时 $f[0][0] = true$，其余 $f[i][j] = false$。答案为 $f[n][m]$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为数组的总和的一半和数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0416.Partition%20Equal%20Subset%20Sum/README.md
class SolutionV1:
    def canPartition(self, nums: list[int]) -> bool:
        m, mod = divmod(sum(nums), 2)
        if mod:
            return False
        n = len(nums)
        f = [[False] * (m + 1) for _ in range(n + 1)]
        f[0][0] = True
        for i, x in enumerate(nums, 1):
            for j in range(m + 1):
                f[i][j] = f[i - 1][j] or (j >= x and f[i - 1][j - x])
        return f[n][m]

# 解法 2 · 动态规划（空间优化）
# $f[i][j]$ 只依赖上一行，且同一物品不能用两次，因此将 $j$ 倒序更新并压成一维数组，空间从 $O(nm)$ 降到 $O(m)$。 我们注意到，方法一中 $f[i][j]$ 只与 $f[i - 1][·]$ 有关，因此我们可以将二维数组压缩成一维数组。
# 时间复杂度 O(nm)，空间复杂度 O(m)。其中 n 是数组的长度，而 m 是数组的总和的一半。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0416.Partition%20Equal%20Subset%20Sum/README.md
class SolutionV2:
    def canPartition(self, nums: list[int]) -> bool:
        m, mod = divmod(sum(nums), 2)
        if mod:
            return False
        f = [True] + [False] * m
        for x in nums:
            for j in range(m, x - 1, -1):
                f[j] = f[j] or f[j - x]
        return f[m]

# 解法 3 · 递归
# The problem asks whether we can split the array into two subsets with equal sum. Key observation: - If the total sum is odd, it’s impossible → return `False`. - Otherwise, the problem becomes: > Can we pick a subset whose sum is `totalSum / 2`? This is a classic subset sum decision problem. Using recursion: - At each index, we have two choices: 1. Take the current number into the subset 2. Skip the current number - We keep …
# 时间: O(2 ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-equal-subset-sum.md
class SolutionV3:
    def canPartition(self, nums: List[int]) -> bool:
        if sum(nums) % 2:
            return False

        def dfs(i, target):
            if i >= len(nums):
                return target == 0
            if target < 0:
                return False

            return dfs(i + 1, target) or dfs(i + 1, target - nums[i])

        return dfs(0, sum(nums) // 2)

Solution = SolutionV1
