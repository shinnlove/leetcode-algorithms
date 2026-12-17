# LeetCode 1043 · 分隔数组以得到最大和 / Partition Array for Maximum Sum · Medium
# 配套笔记  ../LT_1043_动态规划_分隔数组以得到最大和.md
# 枚举最后一个分段及该段最大值。
# 手算样例 1（参数列表 → 参考结果）  [[1,15,7,9,2,5,10],3] → 84
# 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
# 11_动态规划 / 08_区间选择与分段 · 全局 #427
# https://leetcode.cn/problems/partition-array-for-maximum-sum/
# 动态规划、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1043.Partition%20Array%20for%20Maximum%20Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-array-for-maximum-sum.md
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
# 划分方案数为指数， $n≤ 500$、 $k≤ n$ 不能枚举全部切法。最后一段长度至多为 $k$，其贡献等于该段最大值乘长度，之前的部分是规模更小的同类问题。 令 $f[i]$ 为前 $i$ 个元素的最大和。从 $i$ 往左枚举最后一段起点 $j$，同时维护段内最大值 $mx$，用 $f[j-1]+mx·(i-j+1)$ 更新。 按 $i$ 递增填表，答案为 $f[n]$。 我们定义 $f[i]$ 表示将数组的前 $i$ 个元素分隔成若干个子数组，最终的最大元素和。初始时 $f[i]=0$，答案为 $f[n]$。 我们考虑如何计算 $f[i]$，其中 $i ≥ 1$。 对于 $f[i]$，它的最后一个元素是 $arr[i-1]$。
# 时间复杂度 O(nk)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1043.Partition%20Array%20for%20Maximum%20Sum/README.md
class SolutionV1:
    def maxSumAfterPartitioning(self, arr: list[int], k: int) -> int:
        n = len(arr)
        # 1. 样例 1 中的一步  n=7 → f=[0,0,0,0,0,0,0,0]。
        f = [0] * (n + 1)
        for i in range(1, n + 1):
            mx = 0
            for j in range(i, max(0, i - k), -1):
                # 2. mx 是滚动维护的历史最大值。新候选 arr[j - 1] 不能改进时保留原值。
                mx = max(mx, arr[j - 1])
                f[i] = max(f[i], f[j - 1] + mx * (i - j + 1))
        # 3. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n]

# 解法 2 · 递归
# We need to partition the array into subarrays of length at most k, where each element in a subarray becomes the maximum value of that subarray. The goal is to maximize the total sum after this transformation. At each position, we have a choice: end the current subarray at any of the next k positions. For each choice, we calculate the contribution (maximum element times subarray length) and recursively solve the remaining ar…
# 时间: O(k ^ n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-array-for-maximum-sum.md
class SolutionV2:
    def maxSumAfterPartitioning(self, arr: List[int], k: int) -> int:
        def dfs(i):
            if i >= len(arr):
                return 0

            cur_max = 0
            res = 0
            for j in range(i, min(len(arr), i + k)):
                # 1. cur_max 是滚动维护的历史最大值。新候选 arr[j] 不能改进时保留原值。
                cur_max = max(cur_max, arr[j])
                window_size = j - i + 1
                # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = max(res, dfs(j + 1) + cur_max * window_size)

            return res

        return dfs(0)

# 解法 3 · 动态规划 (自顶向下)
# The recursive solution has overlapping subproblems. When we compute the maximum sum starting from index `i`, we might need this value multiple times from different partition choices. By caching results, we avoid redundant calculations. This is the memoized version of the recursive approach. We store computed results in a cache and return them directly when we encounter the same subproblem again.
# 时间: O(n * k) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-array-for-maximum-sum.md
class SolutionV3:
    def maxSumAfterPartitioning(self, arr: List[int], k: int) -> int:
        cache = { len(arr) : 0 }

        def dfs(i):
            if i in cache:
                # 1. 需要交出的状态是 cache[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return cache[i]

            cur_max = 0
            res = 0
            for j in range(i, min(len(arr), i + k)):
                # 2. cur_max 是滚动维护的历史最大值。新候选 arr[j] 不能改进时保留原值。
                cur_max = max(cur_max, arr[j])
                window_size = j - i + 1
                # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = max(res, dfs(j + 1) + cur_max * window_size)

            cache[i] = res
            return res

        return dfs(0)

Solution = SolutionV1
