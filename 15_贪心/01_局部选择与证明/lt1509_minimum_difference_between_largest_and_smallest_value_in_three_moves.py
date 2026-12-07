# LeetCode 1509 · 三次操作后最大值与最小值的最小差 / Minimum Difference Between Largest and Smallest Value in Three Moves · Medium
# 15_贪心 / 01_局部选择与证明 · 全局 #1408
# https://leetcode.cn/problems/minimum-difference-between-largest-and-smallest-value-in-three-moves/
# 排序 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1509.Minimum%20Difference%20Between%20Largest%20and%20Smallest%20Value%20in%20Three%20Moves/README.md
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

# 解法 1 · 排序 + 贪心
# 最多改三个数，使最大值与最小值之差尽量小。 $n≤ 10^5$，不能枚举被改的三元组。长度不足 $5$ 时改三个数后只剩至多一个有效值，差为 $0$。 排序之后，未改动的值构成一段连续区间，三次修改等价于从两端一共丢掉三个极端值。枚举左边丢掉 $l\in\{0,1,2,3\}$ 个、右边丢掉 $3-l$ 个，取 $nums[n-1-r]-nums[l]$ 的最小值即可。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1509.Minimum%20Difference%20Between%20Largest%20and%20Smallest%20Value%20in%20Three%20Moves/README.md
class SolutionV1:
    def minDifference(self, nums: list[int]) -> int:
        n = len(nums)
        if n < 5:
            return 0
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        ans = inf
        for l in range(4):
            r = 3 - l
            ans = min(ans, nums[n - 1 - r] - nums[l])
        return ans

Solution = SolutionV1



# 解法 2 · 排序
# 代码使用选择算法、递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(n + klogk)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-difference-between-largest-and-smallest-value-in-three-moves.cpp
# Time:  O(n + klogk)
# Space: O(k)

import random


class SolutionV2(object):
    def minDifference(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def nth_element(nums, left, n, right, compare=lambda a, b: a < b):
            def partition_around_pivot(left, right, pivot_idx, nums, compare):
                new_pivot_idx = left
                nums[pivot_idx], nums[right] = nums[right], nums[pivot_idx]
                for i in range(left, right):
                    if compare(nums[i], nums[right]):
                        nums[i], nums[new_pivot_idx] = nums[new_pivot_idx], nums[i]
                        new_pivot_idx += 1

                nums[right], nums[new_pivot_idx] = nums[new_pivot_idx], nums[right]
                return new_pivot_idx

            while left <= right:
                pivot_idx = random.randint(left, right)
                new_pivot_idx = partition_around_pivot(left, right, pivot_idx, nums, compare)
                if new_pivot_idx == n:
                    return
                elif new_pivot_idx > n:
                    right = new_pivot_idx - 1
                else:  # new_pivot_idx < n
                    left = new_pivot_idx + 1

        k = 4
        if len(nums) <= k:
            return 0
        nth_element(nums, 0, k, len(nums)-1)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums[:k] = sorted(nums[:k])
        nth_element(nums, k, max(k, len(nums)-k), len(nums)-1)
        nums[-k:] = sorted(nums[-k:])
        return min(nums[-k+i]-nums[i] for i in range(k))
