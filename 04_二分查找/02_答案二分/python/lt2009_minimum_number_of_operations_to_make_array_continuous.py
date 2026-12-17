# LeetCode 2009 · 使数组连续的最少操作数 / Minimum Number of Operations to Make Array Continuous · Hard
# 配套笔记  ../LT_2009_二分查找_使数组连续的最少操作数.md
# 手算样例 1（参数列表 → 参考结果）  [[4,2,5,3]] → 0
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1494
# https://leetcode.cn/problems/minimum-number-of-operations-to-make-array-continuous/
# 排序 + 去重 + 二分查找、排序 + 去重 + 双指针、滑动窗口 (优化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2009.Minimum%20Number%20of%20Operations%20to%20Make%20Array%20Continuous/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-make-array-continuous.md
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

# 解法 1 · 排序 + 去重 + 二分查找
# 连续数组的值域长度为 $n$，重复元素必须改掉。 $n ≤ 10^5$，不能枚举每个目标区间。去重排序后，合法窗口是「最大值与最小值之差 $≤ n-1$」的一段原有数。 枚举窗口左端 $nums[i]$，则右端不得超过 $nums[i]+n-1$。二分找到第一个越界位置 $j$， $j-i$ 即保留个数，操作为 $n-(j-i)$。 排序决定复杂度，查询为 $O(log n)$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2009.Minimum%20Number%20of%20Operations%20to%20Make%20Array%20Continuous/README.md
class SolutionV1:
    def minOperations(self, nums: list[int]) -> int:
        # 1. 样例 1 中的一步  nums=[4,2,5,3] → ans=4, n=4。
        ans = n = len(nums)
        nums = sorted(set(nums))
        for i, v in enumerate(nums):
            # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            j = bisect_right(nums, v + n - 1)
            # 2. ans 是滚动维护的历史最小值。新候选 n - (j - i) 不能改进时保留原值。
            ans = min(ans, n - (j - i))
        return ans

# 解法 2 · 排序 + 去重 + 双指针
# 方法一每次用二分定位右端，窗口随 $i$ 右移时右端也单调右移，不必重复折半。 为此用双指针推进 $j$，在同样 $O(n)$ 扫描内得到所有窗口，省去二分的对数因子。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2009.Minimum%20Number%20of%20Operations%20to%20Make%20Array%20Continuous/README.md
class SolutionV2:
    def minOperations(self, nums: list[int]) -> int:
        n = len(nums)
        nums = sorted(set(nums))
        ans, j = n, 0
        for i, v in enumerate(nums):
            while j < len(nums) and nums[j] - v <= n - 1:
                j += 1
            # ans 是滚动维护的历史最小值。新候选 n - (j - i) 不能改进时保留原值。
            ans = min(ans, n - (j - i))
        return ans

# 解法 3 · 滑动窗口 (优化)
# We can optimize space by removing duplicates in-place after sorting. Instead of creating a new array, we overwrite the original array with unique elements. The sliding window logic remains the same, but we avoid allocating extra space for the deduplicated array.
# 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-operations-to-make-array-continuous.md
class SolutionV3:
    def minOperations(self, nums: List[int]) -> int:
        length = len(nums)
        # 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
        nums.sort()
        res = length
        n = 1

        for i in range(1, length):
            if nums[i] != nums[i - 1]:
                nums[n] = nums[i]
                n += 1

        l = 0
        for r in range(n):
            l += (nums[r] - nums[l] > length - 1)

        return length - (n - l)

Solution = SolutionV1
