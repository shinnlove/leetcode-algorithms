# LeetCode 3738 · 替换至多一个元素后最长非递减子数组 / Longest Non-Decreasing Subarray After Replacing at Most One Element · Medium
# 配套笔记  ../LT_3738_前后缀与差分_替换至多一个元素后最长非递减子数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1,2]] → 4
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1606
# https://leetcode.cn/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/
# 前后缀分解 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3738.Longest%20Non-Decreasing%20Subarray%20After%20Replacing%20at%20Most%20One%20Element/README.md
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

# 解法 1 · 前后缀分解 + 枚举
# 至多改一个位置，最长非递减段可能跨过该点。先预处理以 $i$ 结尾、以 $i$ 开头的非递减长度；枚举被替换的下标 $i$，若 $nums[i-1]≤ nums[i+1]$ 则可把左右两段接起来，否则只能接其中一段再加 $1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3738.Longest%20Non-Decreasing%20Subarray%20After%20Replacing%20at%20Most%20One%20Element/README.md
class SolutionV1:
    def longestSubarray(self, nums: list[int]) -> int:
        n = len(nums)
        # 1. 样例 1 中的一步  n=5 → left=[1,1,1,1,1]。
        left = [1] * n
        right = [1] * n
        for i in range(1, n):
            if nums[i] >= nums[i - 1]:
                left[i] = left[i - 1] + 1
        for i in range(n - 2, -1, -1):
            if nums[i] <= nums[i + 1]:
                right[i] = right[i + 1] + 1
        ans = max(left)
        for i in range(n):
            a = 0 if i - 1 < 0 else left[i - 1]
            b = 0 if i + 1 >= n else right[i + 1]
            if i - 1 >= 0 and i + 1 < n and nums[i - 1] > nums[i + 1]:
                # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, a + 1, b + 1)
            else:
                ans = max(ans, a + b + 1)
        return ans

Solution = SolutionV1
