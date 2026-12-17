# LeetCode 213 · 打家劫舍 II / House Robber II · Medium
# 配套笔记  ../LT_0213_动态规划_打家劫舍_II.md
# 环使首尾冲突，拆成两个线性区间。
# 手算样例 1（参数列表 → 参考结果）  [[2,3,2]] → 3
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #233
# https://leetcode.cn/problems/house-robber-ii/
# 动态规划、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0213.House%20Robber%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/house-robber-ii.md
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
# 房屋围成环，第一间与最后一间相邻，不能同时偷，线性打家劫舍不能直接套用。 为此拆成两段：不偷第一间、或不偷最后一间，分别做线性 DP，再取较大者；仅一间时直接返回该值。 环状排列意味着第一个房屋和最后一个房屋中最多只能选择一个偷窃，因此可以把此环状排列房间问题约化为两个单排排列房屋子问题。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0213.House%20Robber%20II/README.md
class SolutionV1:
    def rob(self, nums: list[int]) -> int:
        def _rob(nums):
            f = g = 0
            for x in nums:
                f, g = max(f, g), f + x
            return max(f, g)

        if len(nums) == 1:
            # 需要交出的状态是 nums[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return nums[0]
        return max(_rob(nums[1:]), _rob(nums[:-1]))

# 解法 2 · 递归
# 以 dfs(i, flag) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# This is House Robber II, where houses are in a circle. So the first and last house cannot both be robbed. To handle the circular constraint, we split the problem into two linear cases: 1. Rob from house `0` to `n-2` (exclude last house) 2. Rob from house `1` to `n-1` (exclude first house) The recursive function explores: - Skip the current house - Rob the current house and jump two steps ahead A flag is used to ensure that …
# 时间: O(2 ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/house-robber-ii.md
class SolutionV2:
    def rob(self, nums: List[int]) -> int:
        if len(nums) == 1:
            # 需要交出的状态是 nums[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return nums[0]
        def dfs(i, flag):
            if i >= len(nums) or (flag and i == len(nums) - 1):
                return 0

            return max(dfs(i + 1, flag),
                       nums[i] + dfs(i + 2, flag or i == 0))
        return max(dfs(0, True), dfs(1, False))

# 解法 3 · 动态规划 (自顶向下)
# This is House Robber II (circular houses) with Top-Down DP. Because houses form a circle, the first and last houses cannot both be robbed. We handle this by tracking a flag that tells us whether the first house was robbed. At each house, we have two choices: - Skip the house - Rob the house (then skip the next one) Memoization is used so each state `(index, flag)` is solved only once.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/house-robber-ii.md
class SolutionV3:
    def rob(self, nums: List[int]) -> int:
        if len(nums) == 1:
            # 1. 需要交出的状态是 nums[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
            return nums[0]

        memo = [[-1] * 2 for _ in range(len(nums))]

        def dfs(i, flag):
            if i >= len(nums) or (flag and i == len(nums) - 1):
                return 0
            if memo[i][flag] != -1:
                # 2. 需要交出的状态是 memo[i][flag]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return memo[i][flag]
            memo[i][flag] = max(dfs(i + 1, flag),
                            nums[i] + dfs(i + 2, flag or (i == 0)))
            return memo[i][flag]

        return max(dfs(0, True), dfs(1, False))

Solution = SolutionV1
