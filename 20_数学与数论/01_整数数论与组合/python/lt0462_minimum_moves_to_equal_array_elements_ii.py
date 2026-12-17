# LeetCode 462 · 最小操作次数使数组元素相等 II / Minimum Moves to Equal Array Elements II · Medium
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1557
# https://leetcode.cn/problems/minimum-moves-to-equal-array-elements-ii/
# 排序 + 中位数、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0462.Minimum%20Moves%20to%20Equal%20Array%20Elements%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/462.%20Minimum%20Moves%20to%20Equal%20Array%20Elements%20II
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

# 解法 1 · 排序 + 中位数
# 每次把一个数加一或减一，求变成相等的最少次数。目标值若选两端，距离之和会变大。 一维点到汇合点的距离之和在中位数处最小：两端点到汇合点的贡献是常数，问题缩小到内部点。排序后取中位数，累加绝对差。 不必关心最终值是奇数长度的正中还是偶数长度的两个中位之一，二者距离和相同。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0462.Minimum%20Moves%20to%20Equal%20Array%20Elements%20II/README.md
class SolutionV1:
    def minMoves2(self, nums: list[int]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        k = nums[len(nums) >> 1]
        return sum(abs(v - k) for v in nums)

# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return sum(abs(num - median) for num in nums)` 给出了这一版最终取值的位置。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/462.%20Minimum%20Moves%20to%20Equal%20Array%20Elements%20II
import statistics


class SolutionV2:
  def minMoves2(self, nums: list[int]) -> int:
    median = int(statistics.median(nums))
    return sum(abs(num - median) for num in nums)

Solution = SolutionV1



# 解法 3 · 排序
# 代码使用递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(n) on average，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-moves-to-equal-array-elements-ii.cpp
# Time:  O(n) on average
# Space: O(1)

from random import randint

# Quick select solution.
class SolutionV3(object):
    def minMoves2(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def kthElement(nums, k):
            def PartitionAroundPivot(left, right, pivot_idx, nums):
                pivot_value = nums[pivot_idx]
                new_pivot_idx = left
                nums[pivot_idx], nums[right] = nums[right], nums[pivot_idx]
                for i in range(left, right):
                    if nums[i] > pivot_value:
                        nums[i], nums[new_pivot_idx] = nums[new_pivot_idx], nums[i]
                        new_pivot_idx += 1

                nums[right], nums[new_pivot_idx] = nums[new_pivot_idx], nums[right]
                return new_pivot_idx

            left, right = 0, len(nums) - 1
            while left <= right:
                pivot_idx = randint(left, right)
                new_pivot_idx = PartitionAroundPivot(left, right, pivot_idx, nums)
                if new_pivot_idx == k:
                    return nums[new_pivot_idx]
                elif new_pivot_idx > k:
                    right = new_pivot_idx - 1
                else:  # new_pivot_idx < k.
                    left = new_pivot_idx + 1

        median = kthElement(nums, len(nums)//2)
        return sum(abs(num - median) for num in nums)

    def minMoves22(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        median = sorted(nums)[len(nums) / 2]
        return sum(abs(num - median) for num in nums)

