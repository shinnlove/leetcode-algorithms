# LeetCode 3578 · 统计极差最大为 K 的分割方式数 / Count Partitions With Max-Min Difference at Most K · Medium
# 配套笔记  ../LT_3578_动态规划_统计极差最大为_K_的分割方式数.md
# 手算样例 1（参数列表 → 参考结果）  [[9,4,1,3,7],4] → 6
# 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
# 11_动态规划 / 08_区间选择与分段 · 全局 #756
# https://leetcode.cn/problems/count-partitions-with-max-min-difference-at-most-k/
# 动态规划 + 双指针 + 有序集合、单调队列, 双指针, 滑动窗口, 动态规划, 前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3578.Count%20Partitions%20With%20Max-Min%20Difference%20at%20Most%20K/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-partitions-with-max-min-difference-at-most-k.cpp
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 动态规划 + 双指针 + 有序集合
# 划分的每段最大最小差 $≤ k$，方案数对模取余。 $f[r]$ 为前 $r$ 个元素的划分数，最后一段是某个 $[l,r]$，故 $f[r]=\sum f[j]$（ $j$ 使 $[j+1,r]$ 合法）。 合法左端随 $r$ 单调右移：用有序集合维护窗口最值，差值超过 $k$ 就右移 $l$。前缀和 $g$ 把上述求和降到 $O(1)$。 我们定义 $f[i]$ 表示将前 $i$ 个元素分割的方案数。如果一个数组满足最大值与最小值之差不超过 $k$，那么它的子数组也满足这个条件。因此，我们可以使用双指针来维护一个滑动窗口，表示当前的子数组。 当我们遍历到第 $r$ 个元素时，我们需要找到左指针 $l$，使得从 $l$ 到 $r$ 的子数组满足最大值与最小值之差不超过 $k$。我们可以使用有序集合来维护当前窗口内的元素，以便快速获取最大值和最小值。 每次添加一个新元素时，我们将其添加到有序集合中，并检查当前窗口的最大值和最小值之差。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3578.Count%20Partitions%20With%20Max-Min%20Difference%20at%20Most%20K/README.md
class SolutionV1:
    def countPartitions(self, nums: list[int], k: int) -> int:
        mod = 10**9 + 7
        sl = SortedList()
        n = len(nums)
        # 1. 样例 1 中的一步  n=5 → f=[1,0,0,0,0,0]。
        f = [1] + [0] * n
        g = [1] + [0] * n
        l = 1
        for r, x in enumerate(nums, 1):
            sl.add(x)
            while sl[-1] - sl[0] > k:
                sl.remove(nums[l - 1])
                l += 1
            f[r] = (g[r - 1] - (g[l - 2] if l >= 2 else 0) + mod) % mod
            g[r] = (g[r - 1] + f[r]) % mod
        # 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n]

# 解法 2 · 单调队列, 双指针, 滑动窗口, 动态规划, 前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-partitions-with-max-min-difference-at-most-k.cpp
# Time:  O(n)
# Space: O(n)

import collections


# mono deque, two pointers, sliding window, dp, prefix sum
class SolutionV2(object):
    def countPartitions(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        MOD = 10**9+7
        max_dq, min_dq = collections.deque(), collections.deque()
        dp = [0]*(len(nums)+1)
        dp[0] = 1
        left = suffix = 0
        for right in range(len(nums)):
            suffix = (suffix+dp[right])%MOD
            while max_dq and nums[max_dq[-1]] <= nums[right]:
                max_dq.pop()
            max_dq.append(right)
            while min_dq and nums[min_dq[-1]] >= nums[right]:
                min_dq.pop()
            min_dq.append(right)
            while nums[max_dq[0]]-nums[min_dq[0]] > k:
                if min_dq[0] == left:
                    min_dq.popleft()
                if max_dq[0] == left:
                    max_dq.popleft()
                suffix = (suffix-dp[left])%MOD
                left += 1
            dp[right+1] = suffix
        # 需要交出的状态是 dp[-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[-1]

Solution = SolutionV1
