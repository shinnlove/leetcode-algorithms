# LeetCode 1508 · 子数组和排序后的区间和 / Range Sum of Sorted Subarray Sums · Medium
# 配套笔记  ../LT_1508_二分查找_子数组和排序后的区间和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],4,1,5] → 13
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1737
# https://leetcode.cn/problems/range-sum-of-sorted-subarray-sums/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1508.Range%20Sum%20of%20Sorted%20Subarray%20Sums/README.md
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

# 解法 1 · 模拟
# 需要把所有子数组和排序后，求第 $left$ 到第 $right$ 项之和。子数组有 $O(n^2)$ 个， $n≤ 10^3$，若再对每个询问区间重新求和会重复劳动，但本题只询问一次。 枚举左端点并维护向右延伸的前缀和，即可在 $O(n^2)$ 内列出全部子数组和；排序后对指定闭区间求和并对 $10^9+7$ 取模。 $n^2log n$ 的量级可以接受。
# 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)。其中 n 为题目给定的数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1508.Range%20Sum%20of%20Sorted%20Subarray%20Sums/README.md
class SolutionV1:
    def rangeSum(self, nums: list[int], n: int, left: int, right: int) -> int:
        arr = []
        for i in range(n):
            s = 0
            for j in range(i, n):
                # 1. 本轮对 s 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += nums[j]
                arr.append(s)
        # 2. 先使 arr 有序，后面的二分才能根据中点判断整侧元素。
        arr.sort()
        mod = 10**9 + 7
        return sum(arr[left - 1 : right]) % mod

Solution = SolutionV1



# 解法 2 · 堆、二分查找、前缀和
# 时间 O(nlog(sum(nums)))，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/range-sum-of-sorted-subarray-sums.cpp
# Time:  O(nlog(sum(nums)))
# Space: O(n)

# binary search + sliding window solution
class SolutionV2(object):
    def rangeSum(self, nums, n, left, right):
        """
        :type nums: List[int]
        :type n: int
        :type left: int
        :type right: int
        :rtype: int
        """
        def countUntil(nums, target):
            result, curr, left = 0, 0, 0
            for right in range(len(nums)):
                curr += nums[right]
                while curr > target:
                    curr -= nums[left]
                    left += 1
                result += right-left+1
            return result
        
        def sumUntil(nums, prefix, target):
            result, curr, total, left = 0, 0, 0, 0
            for right in range(len(nums)):
                curr += nums[right]
                total += nums[right]*(right-left+1)
                while curr > target:
                    curr -= nums[left]
                    total -= prefix[right+1]-prefix[(left-1)+1]
                    left += 1
                result += total
            return result
            
        def sumLessOrEqualTo(prefix, nums, left, right, count):
            while left <= right:
                # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                mid = left + (right-left)//2
                if countUntil(nums, mid)-count >= 0:
                    right = mid-1
                else:
                    # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    left = mid+1
            return sumUntil(nums, prefix, left)-left*(countUntil(nums, left)-count)
    
        MOD = 10**9+7
        prefix = [0]*(len(nums)+1)
        for i in range(len(nums)):
            prefix[i+1] = prefix[i]+nums[i]
        m, M = min(nums), sum(nums)
        return (sumLessOrEqualTo(prefix, nums, m, M, right) -
                sumLessOrEqualTo(prefix, nums, m, M, left-1))%MOD
    

    
# Time:  O(rlogr), worst: O(n^2 * logn)
# Space: O(n)
import heapq


# heap solution

# 解法 3 · 堆 solution
# 时间 O(rlogr), worst: O(n^2 * logn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/range-sum-of-sorted-subarray-sums.cpp

class SolutionV3(object):
    def rangeSum(self, nums, n, left, right):
        """
        :type nums: List[int]
        :type n: int
        :type left: int
        :type right: int
        :rtype: int
        """
        MOD = 10**9+7
        min_heap = []
        for i, num in enumerate(nums, 1):
            heapq.heappush(min_heap, (num, i))
        result = 0
        for i in range(1, right+1):
            total, j = heapq.heappop(min_heap)
            # 边界自测  令 i 恰好等于 left，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if i >= left:
                result = (result+total)%MOD
            if j+1 <= n:
                heapq.heappush(min_heap, (total+nums[j], j+1))
        return result
