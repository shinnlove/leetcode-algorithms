# LeetCode 3010 · 将数组分成最小总代价的子数组 I / Divide an Array Into Subarrays With Minimum Cost I · Easy
# 配套笔记  ../LT_3010_排序与分治_将数组分成最小总代价的子数组_I.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,12]] → 6
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #816
# https://leetcode.cn/problems/divide-an-array-into-subarrays-with-minimum-cost-i/
# 遍历找最小值和次小值
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3010.Divide%20an%20Array%20Into%20Subarrays%20With%20Minimum%20Cost%20I/README.md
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

# 解法 1 · 遍历找最小值和次小值
# $n ≤ 50$，分成三段，代价为各段首元素之和。第一段的首元素固定为 $nums[0]$。 其余两个首元素来自下标 $[1,n)$，且互不相同。要使和最小，应取该区间的最小与次小值。 一遍扫描维护最小、次小即可，无需真正切分数组。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3010.Divide%20an%20Array%20Into%20Subarrays%20With%20Minimum%20Cost%20I/README.md
class SolutionV1:
    def minimumCost(self, nums: list[int]) -> int:
        a, b, c = nums[0], inf, inf
        for x in nums[1:]:
            # 1. 边界自测  令 x 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
            if x < b:
                c, b = b, x
            elif x < c:
                # 2. 样例 1 中的一步  x=3 → c=3。
                c = x
        return a + b + c

Solution = SolutionV1



# 解法 2 · array, 快速选择
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/divide-an-array-into-subarrays-with-minimum-cost-i.cpp
# Time:  O(n)
# Space: O(1)

import random


# array, quick select
class SolutionV2(object):
    def minimumCost(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def nth_element(nums, n, left=0, compare=lambda a, b: a < b):
            def tri_partition(nums, left, right, target, compare):
                mid = left
                # 边界自测  令 mid 恰好等于 right，仍会进入循环体。若改变比较符号，最小反例是什么？
                while mid <= right:
                    if nums[mid] == target:
                        mid += 1
                    elif compare(nums[mid], target):
                        nums[left], nums[mid] = nums[mid], nums[left]
                        left += 1
                        mid += 1
                    else:
                        nums[mid], nums[right] = nums[right], nums[mid]
                        right -= 1
                return left, right
            
            right = len(nums)-1
            while left <= right:
                pivot_idx = random.randint(left, right)
                pivot_left, pivot_right = tri_partition(nums, left, right, nums[pivot_idx], compare)
                if pivot_left <= n <= pivot_right:
                    return
                elif pivot_left > n:
                    right = pivot_left-1
                else:  # pivot_right < n.
                    left = pivot_right+1

        nth_element(nums, 1+(2-1), 1)
        return nums[0]+nums[1]+nums[2]





# 解法 3 · array
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/divide-an-array-into-subarrays-with-minimum-cost-i.cpp
import random
class SolutionV3(object):
    def minimumCost(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def topk(a, k):
            result = [float("inf")]*k
            for x in a:
                for i in range(len(result)):
                    # 边界自测  令 x 恰好等于 result[i]，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if x < result[i]:
                        result[i], x = x, result[i]
            return result

        return nums[0]+sum(topk((nums[i] for i in range(1, len(nums))), 2))
