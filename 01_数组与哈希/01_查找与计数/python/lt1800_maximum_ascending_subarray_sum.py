# LeetCode 1800 · 最大升序子数组和 / Maximum Ascending Subarray Sum · Easy
# 配套笔记  ../LT_1800_数组与哈希_最大升序子数组和.md
# 手算样例 1（参数列表 → 参考结果）  [[10,20,30,5,10,50]] → 65
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1131
# https://leetcode.cn/problems/maximum-ascending-subarray-sum/
# 直接模拟、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1800.Maximum%20Ascending%20Subarray%20Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-ascending-subarray-sum.md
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

# 解法 1 · 直接模拟
# 题目要求的是连续且严格递增的子数组之和的最大值。若枚举全部子数组再检验是否升序，时间复杂度为 $O(n^2)$。 $n ≤ 100$，该做法可以通过，但会把大量不满足升序的区间一并检查。 升序一旦在某对相邻元素处断开，则跨越该处的任何区间都不再合法。因此只需从左到右维护当前这一段升序的和 $t$：能接上则累加并更新答案，否则从当前元素重新起段。一次遍历即可得到全局最大值。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1800.Maximum%20Ascending%20Subarray%20Sum/README.md
class SolutionV1:
    def maxAscendingSum(self, nums: list[int]) -> int:
        ans = t = 0
        for i, v in enumerate(nums):
            if i == 0 or v > nums[i - 1]:
                t += v
                # 1. ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                ans = max(ans, t)
            else:
                # 2. 样例 1 中的一步  v=5 → t=5。
                t = v
        return ans

# 解法 2 · 枚举所有候选
# An ascending subarray is a contiguous sequence where each element is strictly greater than the previous. We want the maximum sum among all such subarrays. The brute force approach considers every possible starting position. From each start, we extend the subarray as long as elements keep increasing, accumulating the sum. We track the maximum sum seen across all starting positions.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-ascending-subarray-sum.md
class SolutionV2:
    def maxAscendingSum(self, nums: List[int]) -> int:
        res = 0
        for i in range(len(nums)):
            curSum = nums[i]
            # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, len(nums)):
                if nums[j] <= nums[j - 1]:
                    break
                curSum += nums[j]
            # 2. res 是滚动维护的历史最大值。新候选 curSum 不能改进时保留原值。
            res = max(res, curSum)
        return res

Solution = SolutionV1
