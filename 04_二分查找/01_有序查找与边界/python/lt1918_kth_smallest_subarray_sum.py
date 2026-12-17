# LeetCode 1918 · 第 K 小的子数组和 / Kth Smallest Subarray Sum · Medium
# 配套笔记  ../LT_1918_二分查找_第_K_小的子数组和.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,3],4] → 3
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1687
# https://leetcode.cn/problems/kth-smallest-subarray-sum/
# 二分查找 + 双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1918.Kth%20Smallest%20Subarray%20Sum/README.md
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

# 解法 1 · 二分查找 + 双指针
# 子数组有 $O(n^2)$ 个，全部求出再选第 $k$ 小在 $n≤ 2× 10^4$ 时空间与时间都紧张。元素均为正，子数组和具有单调性。 和不超过 $s$ 的子数组个数随 $s$ 不减。二分 $s$，用双指针在线性时间内统计个数，与 $k$ 比较以收缩区间。 左端取数组最小值、右端取总和，二分结束后左界即为第 $k$ 小和。
# 时间复杂度 O(n log S)，空间复杂度 O(1)。其中 n 为数组 nums 的长度，而 S 为数组 nums 中所有元素之和。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1918.Kth%20Smallest%20Subarray%20Sum/README.md
class SolutionV1:
    def kthSmallestSubarraySum(self, nums: list[int], k: int) -> int:
        def f(s):
            t = j = 0
            cnt = 0
            for i, x in enumerate(nums):
                # 1. 样例 1 中的一步  t=0, x=2 → t=2。
                t += x
                while t > s:
                    t -= nums[j]
                    j += 1
                # 2. 本轮对 cnt 的贡献是 i - j + 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += i - j + 1
            return cnt >= k

        l, r = min(nums), sum(nums)
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return l + bisect_left(range(l, r + 1), True, key=f)

Solution = SolutionV1



# 解法 2 · 二分查找
# 时间 O(nlogr)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/kth-smallest-subarray-sum.cpp
# Time:  O(nlogr)
# Space: O(1)

class SolutionV2(object):
    def kthSmallestSubarraySum(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        def check(nums, k, x):
            cnt = curr = left = 0
            for right in range(len(nums)):
                curr += nums[right]
                while curr > x:
                    curr -= nums[left]
                    left += 1
                # 1. 本轮对 cnt 的贡献是 right-left+1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += right-left+1
            return cnt >= k

        left, right = min(nums), sum(nums)
        while left <= right:
            # 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = left + (right-left)//2
            if check(nums, k, mid):
                right = mid-1
            else:
                # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid+1
        return left
