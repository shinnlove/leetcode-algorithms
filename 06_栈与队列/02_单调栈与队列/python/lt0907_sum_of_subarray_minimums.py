# LeetCode 907 · 子数组的最小值之和 / Sum of Subarray Minimums · Medium
# 配套笔记  ../LT_0907_栈与队列_子数组的最小值之和.md
# 每个元素贡献由左右边界决定，重复值必须一严一宽。
# 手算样例 1（参数列表 → 参考结果）  [[3,1,2,4]] → 17
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #250
# https://leetcode.cn/problems/sum-of-subarray-minimums/
# 单调栈、动态规划 + 栈、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0907.Sum%20of%20Subarray%20Minimums/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-subarray-minimums.md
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

# 解法 1 · 单调栈
# 对每个子数组取最小值再求和，区间数为平方级，直接枚举不可行。改为贡献法：每个 $arr[i]$ 作为最小值出现的次数乘以自身。 用单调栈求左侧第一个更小、右侧第一个小于等于的边界，使相等元素只被一侧认领，避免重复。次数即为两侧跨度之积。 题目要求的是每个子数组的最小值之和，实际上相当于，对于每个元素 $arr[i]$，求以 $arr[i]$ 为最小值的子数组的个数，然后乘以 $arr[i]$，最后求和。 因此，题目的重点转换为：求以 $arr[i]$ 为最小值的子数组的个数。对于 $arr[i]$，我们找出其左边第一个小于 $arr[i]$ 的位置 $left[i]$，右侧第一个小于等于 $arr[i]$ 的位置 $right[i]$，则以 $arr[i]$ 为最小值的子数组的个数为 $(i - left[i]) × (right[i] - i)$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0907.Sum%20of%20Subarray%20Minimums/README.md
class SolutionV1:
    def sumSubarrayMins(self, arr: list[int]) -> int:
        n = len(arr)
        # 1. 样例 1 中的一步  n=4 → left=[-1,-1,-1,-1]。
        left = [-1] * n
        right = [n] * n
        stk = []
        for i, v in enumerate(arr):
            # 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and arr[stk[-1]] >= v:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)

        stk = []
        for i in range(n - 1, -1, -1):
            while stk and arr[stk[-1]] > arr[i]:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)
        mod = 10**9 + 7
        return sum((i - left[i]) * (right[i] - i) * v for i, v in enumerate(arr)) % mod

# 解法 2 · 动态规划 + 栈
# We can think of this problem dynamically. Let `dp[i]` represent the sum of minimums of all subarrays ending at index `i`. When we add element `arr[i]`, we need to consider: for subarrays where `arr[i]` is not the minimum, we can reuse previously computed values; for subarrays where `arr[i]` is the minimum, we count how many such subarrays exist. The stack helps us find where `arr[i]` stops being the minimum.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-subarray-minimums.md
class SolutionV2:
    def sumSubarrayMins(self, arr: List[int]) -> int:
        MOD = 10**9 + 7
        n = len(arr)
        dp = [0] * n
        stack, res = [], 0

        for i in range(n):
            while stack and arr[stack[-1]] > arr[i]:
                stack.pop()

            j = stack[-1] if stack else -1
            dp[i] = (dp[j] if j != -1 else 0) + arr[i] * (i - j)
            dp[i] %= MOD
            res = (res + dp[i]) % MOD
            stack.append(i)

        return res

# 解法 3 · 枚举所有候选
# For each subarray, we need to find its minimum element and add it to the total sum. The straightforward approach is to enumerate all possible subarrays by their start and end positions, tracking the running minimum as we extend each subarray.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-subarray-minimums.md
class SolutionV3:
    def sumSubarrayMins(self, arr: List[int]) -> int:
        n, res = len(arr), 0
        MOD = 1000000007

        for i in range(n):
            minVal = arr[i]
            for j in range(i, n):
                # minVal 是滚动维护的历史最小值。新候选 arr[j] 不能改进时保留原值。
                minVal = min(minVal, arr[j])
                res = (res + minVal) % MOD

        return res

Solution = SolutionV1
