# LeetCode 410 · 分割数组的最大值 / Split Array Largest Sum · Hard
# 配套笔记  ../LT_0410_二分查找_分割数组的最大值.md
# 固定分段数，最小化最大段和。
# 手算样例 1（参数列表 → 参考结果）  [[7,2,5,10,8],2] → 18
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #277
# https://leetcode.cn/problems/split-array-largest-sum/
# 二分查找、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0410.Split%20Array%20Largest%20Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-largest-sum.md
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

# 解法 1 · 二分查找
# 枚举全部分割点组合，段数与长度都会爆炸。观察到：子数组和的上限越大，所需段数越少，可行性关于上限单调。 对上限 $mid$ 二分，贪心从左累加，超过 $mid$ 就新开一段，判断段数是否不超过 $k$。左界为 $max(nums)$，右界为总和。 二分找最小可行上限，把组合搜索换成线性校验。 我们注意到，当子数组的和的最大值越大，子数组的个数越少，当存在一个满足条件的子数组和的最大值时，那么比这个最大值更大的子数组和的最大值一定也满足条件。也就是说，我们可以对子数组和的最大值进行二分查找，找到满足条件的最小值。
# 时间复杂度 O(n log m)，空间复杂度 O(1)。其中 n 和 m 分别是数组的长度和数组所有元素的和。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0410.Split%20Array%20Largest%20Sum/README.md
class SolutionV1:
    def splitArray(self, nums: list[int], k: int) -> int:
        def check(mx):
            s, cnt = inf, 0
            for x in nums:
                # 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                s += x
                if s > mx:
                    s = x
                    # 2. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
            return cnt <= k

        left, right = max(nums), sum(nums)
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return left + bisect_left(range(left, right + 1), True, key=check)

# 解法 2 · 递归
# 以 dfs(i, m) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# We want to split the array into k subarrays and minimize the maximum sum among them. Using recursion, we try every possible way to form the first subarray, then recursively solve for the remaining elements with k-1 subarrays. For each split point, we track the maximum sum between the current subarray and the best result from the recursive call, then take the minimum across all choices.
# 时间: O(n * 2 ^ n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-largest-sum.md
class SolutionV2:
    def splitArray(self, nums: List[int], k: int) -> int:
        n = len(nums)

        def dfs(i, m):
            if i == n:
                return 0 if m == 0 else float("inf")
            if m == 0:
                return float("inf")

            res = float("inf")
            curSum = 0
            for j in range(i, n - m + 1):
                curSum += nums[j]
                # res 是滚动维护的历史最小值。新候选 max(curSum, dfs(j + 1, m - 1)) 不能改进时保留原值。
                res = min(res, max(curSum, dfs(j + 1, m - 1)))

            return res

        return dfs(0, k)

# 解法 3 · 动态规划 (自顶向下)
# 以 dfs(i, m) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# The recursive solution has overlapping subproblems since we may compute `dfs(i, m)` multiple times with the same parameters. By caching results in a memoization table, we avoid redundant computation. The state is defined by the current index and remaining subarrays to form.
# 时间: O(k * n ^ 2) 空间: O(k * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/split-array-largest-sum.md
class SolutionV3:
    def splitArray(self, nums: List[int], k: int) -> int:
        n = len(nums)
        dp = [[-1] * (k + 1) for _ in range(n)]

        def dfs(i, m):
            if i == n:
                return 0 if m == 0 else float("inf")
            if m == 0:
                return float("inf")
            if dp[i][m] != -1:
                return dp[i][m]

            res = float("inf")
            curSum = 0
            for j in range(i, n - m + 1):
                curSum += nums[j]
                # res 是滚动维护的历史最小值。新候选 max(curSum, dfs(j + 1, m - 1)) 不能改进时保留原值。
                res = min(res, max(curSum, dfs(j + 1, m - 1)))

            dp[i][m] = res
            return res

        return dfs(0, k)

Solution = SolutionV1
