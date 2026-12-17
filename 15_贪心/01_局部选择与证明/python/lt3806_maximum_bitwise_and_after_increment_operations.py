# LeetCode 3806 · 增加操作后最大按位与的结果 / Maximum Bitwise AND After Increment Operations · Hard
# 配套笔记  ../LT_3806_贪心_增加操作后最大按位与的结果.md
# 手算样例 1（参数列表 → 参考结果）  [[3,1,2],8,2] → 6
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1893
# https://leetcode.cn/problems/maximum-bitwise-and-after-increment-operations/
# 试填法 + 位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3806.Maximum%20Bitwise%20AND%20After%20Increment%20Operations/README.md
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

# 解法 1 · 试填法 + 位运算
# 至多 $k$ 次加一后，任选 $m$ 个数使其按位与最大。 $n ≤ 5 × 10^4$，不能枚举子集。 按位与越大，通常要求更高位为 $1$。从高位到低位试填：假设答案已含更高位，再问当前位能否也取 $1$。 将一个数抬到不低于目标值 $target$，只需修到 $target$ 中第一个冲突位及以下，代价由低位掩码差给出。 对每个试填目标算出全体代价，取最小的 $m$ 个之和与 $k$ 比较，能放下则保留该位。试填法保证高位优先。
# 时间复杂度 O(n log n log M)，空间复杂度 O(n)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3806.Maximum%20Bitwise%20AND%20After%20Increment%20Operations/README.md
class SolutionV1:
    def maximumAND(self, nums: list[int], k: int, m: int) -> int:
        # 1. 样例 1 中的一步  nums=[3,1,2], k=8 → mx=4。
        mx = (max(nums) + k).bit_length()
        ans = 0
        cost = [0] * len(nums)
        for bit in range(mx - 1, -1, -1):
            target = ans | (1 << bit)
            for i, x in enumerate(nums):
                j = (target & ~x).bit_length()
                mask = (1 << j) - 1
                cost[i] = (target & mask) - (x & mask)
            # 2. 直接重排 cost 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            cost.sort()
            if sum(cost[:m]) <= k:
                ans = target
        return ans

Solution = SolutionV1



# 解法 2 · 状态压缩, 贪心, 快速选择
# 时间 O(nlogr)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-bitwise-and-after-increment-operations.cpp
# Time:  O(nlogr)
# Space: O(n)

import random


# bitmasks, greedy, quick select
class SolutionV2(object):
    def maximumAND(self, nums, k, m):
        """
        :type nums: List[int]
        :type k: int
        :type m: int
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

        result = 0
        for i in reversed(range((max(nums)+k).bit_length())):
            target = result|(1<<i)
            costs = []
            for x in nums:
                l = (target&~x).bit_length()
                mask = (1<<l)-1
                costs.append((target&mask)-(x&mask))
            nth_element(costs, m-1)
            if sum(costs[i] for i in range(m)) <= k:
                result |= 1<<i
        return result


