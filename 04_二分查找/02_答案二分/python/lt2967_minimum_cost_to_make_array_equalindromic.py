# LeetCode 2967 · 使数组成为等数数组的最小代价 / Minimum Cost to Make Array Equalindromic · Medium
# 配套笔记  ../LT_2967_二分查找_使数组成为等数数组的最小代价.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → 6
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1803
# https://leetcode.cn/problems/minimum-cost-to-make-array-equalindromic/
# 预处理 + 排序 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2967.Minimum%20Cost%20to%20Make%20Array%20Equalindromic/README.md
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

# 解法 1 · 预处理 + 排序 + 二分查找
# 把所有数改成同一个回文数，代价为绝对差之和，最优目标接近中位数。回文数可在 $[1,10^5]$ 枚举半边并镜像，预处理排序后的 $ps$。 对 $nums$ 排序取中位数，在 $ps$ 中二分出邻近的两三个回文，计算代价取最小。 $n ≤ 10^5$，避免枚举全部目标。
# 时间复杂度 O(n log n)，空间复杂度 O(M)。其中 n 是数组 nums 的长度，而 M 是回文数组 ps 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2967.Minimum%20Cost%20to%20Make%20Array%20Equalindromic/README.md
psV1 = []
for i in range(1, 10**5 + 1):
    s = str(i)
    t1 = s[::-1]
    t2 = s[:-1][::-1]
    psV1.append(int(s + t1))
    psV1.append(int(s + t2))
# 1. 先使 psV1 有序，后面的二分才能根据中点判断整侧元素。
psV1.sort()


class SolutionV1:
    def minimumCost(self, nums: list[int]) -> int:
        def f(x: int) -> int:
            return sum(abs(v - x) for v in nums)

        # 2. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        nums.sort()
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        # 3. 样例 1 中的一步  nums=[1,2,3,4,5] → i=2。
        i = bisect_left(psV1, nums[len(nums) // 2])
        return min(f(psV1[j]) for j in range(i - 1, i + 2) if 0 <= j < len(psV1))

Solution = SolutionV1



# 解法 2 · 排序
# 时间 O(sort)，空间 O(sort)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2967.%20Minimum%20Cost%20to%20Make%20Array%20Equalindromic
class SolutionV2:
  def minimumCost(self, nums: list[int]) -> int:
    # 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
    nums.sort()
    median = nums[len(nums) // 2]
    nextPalindrome = self._getPalindrome(median, delta=1)
    prevPalindrome = self._getPalindrome(median, delta=-1)
    return min(self._cost(nums, nextPalindrome),
               self._cost(nums, prevPalindrome))

  def _cost(self, nums: list[int], palindrome: int) -> int:
    """Returns the cost to change all the numbers to `palindrome`."""
    return sum(abs(palindrome - num) for num in nums)

  def _getPalindrome(self, num: int, delta: int) -> int:
    """Returns the palindrome `p`, where p = num + a * delta and a > 0."""
    while not self._isPalindrome(num):
      num += delta
    return num

  def _isPalindrome(self, num: int) -> int:
    original = str(num)
    return original == original[::-1]

# 解法 3 · 快速选择, 数学, string
# 时间 O(n + logr)，空间 O(logr)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-cost-to-make-array-equalindromic.cpp
# Time:  O(n + logr)
# Space: O(logr)

import random


# lc0564
# quick select, math, string
class SolutionV3(object):
    def minimumCost(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def nth_element(nums, n, compare=lambda a, b: a < b):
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

            left, right = 0, len(nums)-1
            while left <= right:
                pivot_idx = random.randint(left, right)
                pivot_left, pivot_right = tri_partition(nums, left, right, nums[pivot_idx], compare)
                if pivot_left <= n <= pivot_right:
                    return
                elif pivot_left > n:
                    right = pivot_left-1
                else:  # pivot_right < n.
                    left = pivot_right+1
    
        def nearest_palindromic(x):
            n = str(x)
            l = len(n)
            result = {10**l+1, 10**(l-1)-1}
            prefix = int(n[:(l+1)//2])
            for i in map(str, (prefix-1, prefix, prefix+1)):
                result.add(int(i+[i, i[:-1]][l%2][::-1]))
            return result

        nth_element(nums, len(nums)//2)
        median = nums[len(nums)//2]
        if len(nums)%2 == 0:
            nth_element(nums, len(nums)//2-1)
            median = (median+nums[len(nums)//2-1])//2
        return min(sum(abs(x-p) for x in nums) for p in nearest_palindromic(median))


