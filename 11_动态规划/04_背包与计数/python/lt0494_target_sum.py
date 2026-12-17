# LeetCode 494 · 目标和 / Target Sum · Medium
# 配套笔记  ../LT_0494_动态规划_目标和.md
# 正负号和转为子集和计数，先检查和与奇偶可行性。
# 手算样例 1（参数列表 → 参考结果）  [[1,1,1,1,1],3] → 5
# 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
# 11_动态规划 / 04_背包与计数 · 全局 #321
# https://leetcode.cn/problems/target-sum/
# 动态规划、动态规划（空间优化）、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0494.Target%20Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/target-sum.md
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
# 给每个数加正号或负号使结果为 $target$。 $2^n$ 枚举在 $n≤ 20$ 时勉强，但可以化成子集和。 记负号部分之和为 $x$，则 $(s-x)-x=target$，即 $x=(s-target)/2$。 $s<target$ 或差为奇数则无解。 $f[i][j]$ 为前 $i$ 个数凑出 $j$ 的方案数。 空集对应 $f[0][0]=1$。选或不选 $x$ 的转移与 $0$-$1$ 背包计数相同。 我们记数组 $nums$ 所有元素的和为 $s$，添加负号的元素之和为 $x$，则添加正号的元素之和为 $s - x$，则有： $$ (s - x) - x = target \Rightarrow x = \frac{s - target}{2} $$ 由于 $x ≥ 0$，且 $x$ 为整数，所以 $s ≥ target$ 且 $s - target$ 为偶数。如果不满足这两个条件，则直接返回 $0$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0494.Target%20Sum/README.md
class SolutionV1:
    def findTargetSumWays(self, nums: list[int], target: int) -> int:
        s = sum(nums)
        if s < target or (s - target) % 2:
            return 0
        m, n = len(nums), (s - target) // 2
        # 1. 样例 1 中的一步  n=1, m=5 → f=[[0,0],[0,0],[0,0],[0,0],[0,0],[0,0]]。
        f = [[0] * (n + 1) for _ in range(m + 1)]
        f[0][0] = 1
        for i, x in enumerate(nums, 1):
            for j in range(n + 1):
                f[i][j] = f[i - 1][j]
                if j >= x:
                    f[i][j] += f[i - 1][j - x]
        # 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m][n]

# 解法 2 · 动态规划（空间优化）
# $f[i][j]$ 只依赖上一行，将 $j$ 倒序更新压成一维，空间降为容量大小，同一数字不会用两次。 我们可以发现，方法一中的状态转移方程中， $f[i][j]$ 的值只和 $f[i - 1][j]$ 以及 $f[i - 1][j - nums[i - 1]]$ 有关，因此我们去掉第一维空间，只使用一维数组即可。
# 时间复杂度 O(mn)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0494.Target%20Sum/README.md
class SolutionV2:
    def findTargetSumWays(self, nums: list[int], target: int) -> int:
        s = sum(nums)
        if s < target or (s - target) % 2:
            return 0
        n = (s - target) // 2
        f = [0] * (n + 1)
        f[0] = 1
        for x in nums:
            for j in range(n, x - 1, -1):
                f[j] += f[j - x]
        # 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n]

# 解法 3 · 递归
# This problem asks us to count how many different ways we can assign a `+` or `-` sign to each number so that the final sum equals the target. At every index, we have two independent choices: - add the current number to the total - subtract the current number from the total Using recursion, we try all possible sign assignments. The recursive function represents: "How many ways can we reach the target starting from index `i` …
# 时间: O(2 ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/target-sum.md
class SolutionV3:
    def findTargetSumWays(self, nums: List[int], target: int) -> int:

        def backtrack(i, total):
            if i ==len(nums):
                return  total == target

            return (backtrack(i + 1, total + nums[i]) +
                    backtrack(i + 1, total - nums[i]))

        return backtrack(0, 0)

Solution = SolutionV1
