# LeetCode 300 · 最长递增子序列 / Longest Increasing Subsequence · Medium
# 配套笔记  ../LT_0300_动态规划_最长递增子序列.md
# 手算样例 1（参数列表 → 参考结果）  [[10,9,2,5,3,7,101,18]] → 4
# 自测  子序列可以跳过元素，但必须严格递增。[2,2,2] 的答案只有 1。
# 11_动态规划 / 03_子序列与字符串 · 全局 #33
# https://leetcode.cn/problems/longest-increasing-subsequence/
# 贪心维护最小末尾 + 二分、按结尾位置做二次动态规划、离散化 + 树状数组
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence.md
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0300.Longest%20Increasing%20Subsequence/README.md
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

# 解法 1 · 贪心维护最小末尾 + 二分
# We maintain an array `dp` where `dp[i]` is the smallest ending element of all increasing subsequences of length `i + 1`. This array stays sorted. For each new element, if it's larger than the last element in `dp`, it extends the longest subsequence. Otherwise, we use binary search to find the position where it can replace an element, keeping the array optimal for future extensions.
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence.md
from bisect import bisect_left
class SolutionV1:
    def lengthOfLIS(self, nums: List[int]) -> int:
        dp = []
        # 1. 样例 1 中的一步  nums[0]=10, dp=[] → dp=[10]。
        dp.append(nums[0])

        LIS = 1
        for i in range(1, len(nums)):
            if dp[-1] < nums[i]:
                dp.append(nums[i])
                LIS += 1
                continue

            # 2. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            idx = bisect_left(dp, nums[i])
            dp[idx] = nums[i]

        return LIS

# 解法 2 · 按结尾位置做二次动态规划
# 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 子序列须保持相对顺序且严格递增。若枚举全部子序列，长度为 $n$ 时状态过多； $n ≤ 2500$，故可接受按结尾位置转移。 以 $nums[i]$ 结尾的最长递增子序列，只依赖于左侧更小的元素。为此定义 $f[i]$ 为该长度，枚举 $j < i$ 且 $nums[j] < nums[i]$，取 $f[j]+1$ 的最大值。每个位置独立成段时长度为 $1$，最终答案为 $max f$。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0300.Longest%20Increasing%20Subsequence/README.md
class SolutionV2:
    def lengthOfLIS(self, nums: list[int]) -> int:
        n = len(nums)
        f = [1] * n
        for i in range(1, n):
            for j in range(i):
                if nums[j] < nums[i]:
                    # 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = max(f[i], f[j] + 1)
        return max(f)

# 解法 3 · 离散化 + 树状数组
# 方法一查询「左侧小于 $x$ 的最大 $f[j]$」需线性扫描，整体为 $O(n^2)$。将数值离散化后，该查询变为秩上的前缀最大值，树状数组可在 $O(log n)$ 内维护。 按原序遍历每个 $x$：先查询小于 $x$ 的前缀最大长度再写回 $x$ 处，保证只用到左侧信息。因此时间降至 $O(n log n)$，转移语义与方法一相同。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0300.Longest%20Increasing%20Subsequence/README.md
class BinaryIndexedTreeV3:
    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            self.c[x] = max(self.c[x], v)
            x += x & -x

    def query(self, x: int) -> int:
        mx = 0
        while x:
            # mx 是滚动维护的历史最大值。新候选 self.c[x] 不能改进时保留原值。
            mx = max(mx, self.c[x])
            x -= x & -x
        return mx


class SolutionV3:
    def lengthOfLIS(self, nums: list[int]) -> int:
        s = sorted(set(nums))
        m = len(s)
        tree = BinaryIndexedTreeV3(m)
        for x in nums:
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            x = bisect_left(s, x) + 1
            t = tree.query(x - 1) + 1
            tree.update(x, t)
        return tree.query(m)

Solution = SolutionV1
