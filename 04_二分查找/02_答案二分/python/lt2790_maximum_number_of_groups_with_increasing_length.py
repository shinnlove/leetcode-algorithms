# LeetCode 2790 · 长度递增组的最大数目 / Maximum Number of Groups With Increasing Length · Hard
# 配套笔记  ../LT_2790_二分查找_长度递增组的最大数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,5]] → 3
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1769
# https://leetcode.cn/problems/maximum-number-of-groups-with-increasing-length/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2790.Maximum%20Number%20of%20Groups%20With%20Increasing%20Length/README.md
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

# 解法 1 · 贪心
# 第 $k$ 组需要 $k$ 个两两不同的数，且每个数 $i$ 至多用 $usageLimits[i]$ 次，求最多组数。直接枚举组数再分配额度需要匹配。 限额升序后从左消耗：累计剩余额度一旦够开第 $k+1$ 组就开一组并扣掉 $k+1$，余量滚入下一个限额。贪心保证先用掉较小配额，组数尽量多。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2790.Maximum%20Number%20of%20Groups%20With%20Increasing%20Length/README.md
class SolutionV1:
    def maxIncreasingGroups(self, usageLimits: list[int]) -> int:
        # 1. 先使 usageLimits 有序，后面的二分才能根据中点判断整侧元素。
        usageLimits.sort()
        k, n = 0, len(usageLimits)
        for i in range(n):
            if usageLimits[i] > k:
                # 2. 样例 1 中的一步  k=0 → k=1。
                k += 1
                usageLimits[i] -= k
            if i + 1 < n:
                usageLimits[i + 1] += usageLimits[i]
        return k

Solution = SolutionV1



# 解法 2 · constructive algorithms, 计数排序, 贪心
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-groups-with-increasing-length.cpp
# Time:  O(n)
# Space: O(n)

# constructive algorithms, counting sort, greedy
class SolutionV2(object):
    def maxIncreasingGroups(self, usageLimits):
        """
        :type usageLimits: List[int]
        :rtype: int
        """
        def inplace_counting_sort(nums, reverse=False):  # Time: O(n)
            if not nums:
                return
            count = [0]*(max(nums)+1)
            for num in nums:
                count[num] += 1
            for i in range(1, len(count)):
                count[i] += count[i-1]
            for i in reversed(range(len(nums))):  # inplace but unstable sort
                while nums[i] >= 0:
                    count[nums[i]] -= 1
                    j = count[nums[i]]
                    nums[i], nums[j] = nums[j], ~nums[i]
            for i in range(len(nums)):
                nums[i] = ~nums[i]  # restore values
            if reverse:  # unstable sort
                nums.reverse()

        usageLimits = [min(x, len(usageLimits)) for x in usageLimits]
        inplace_counting_sort(usageLimits)
        result = curr = 0
        for x in usageLimits:
            curr += x
            if curr >= result+1:
                curr -= result+1
                result += 1
        return result



# 解法 3 · constructive algorithms, 排序, 二分查找, 贪心
# 时间 O(nlogn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-groups-with-increasing-length.cpp

class SolutionV3(object):
    def maxIncreasingGroups(self, usageLimits):
        """
        :type usageLimits: List[int]
        :rtype: int
        """
        def check(l):
            curr = 0
            for i in range(l):
                curr += usageLimits[~i]-(l-i)
                # 1. curr 是滚动维护的历史最小值。新候选 0 不能改进时保留原值。
                curr = min(curr, 0)
            for i in range(len(usageLimits)-l):
                curr += usageLimits[i]
            return curr >= 0

        # 2. 先使 usageLimits 有序，后面的二分才能根据中点判断整侧元素。
        usageLimits.sort()
        left, right = 1, len(usageLimits)
        while left <= right:
            # 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = left + (right-left)//2
            if not check(mid):
                right = mid-1
            else:
                left = mid+1
        return right


