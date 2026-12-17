# LeetCode 2863 · 最长半递减子数组的长度 / Maximum Length of Semi-Decreasing Subarrays · Medium
# 配套笔记  ../LT_2863_数组与哈希_最长半递减子数组的长度.md
# 手算样例 1（参数列表 → 参考结果）  [[7,6,5,4,3,2,1,6,10,11]] → 8
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1743
# https://leetcode.cn/problems/maximum-length-of-semi-decreasing-subarrays/
# 哈希表 + 排序、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2863.Maximum%20Length%20of%20Semi-Decreasing%20Subarrays/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2863.%20Maximum%20Length%20of%20Semi-Decreasing%20Subarrays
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

# 解法 1 · 哈希表 + 排序
# 半递减子数组要求左端大于右端，等价于最长的逆序端点对。按值从大到小扫描，维护此前出现过的最小下标 $k$，当前值的最右下标与 $k$ 即可构成候选长度。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2863.Maximum%20Length%20of%20Semi-Decreasing%20Subarrays/README.md
class SolutionV1:
    def maxSubarrayLength(self, nums: list[int]) -> int:
        d = defaultdict(list)
        for i, x in enumerate(nums):
            # 1. 样例 1 中的一步  i=0, d={}, x=7 → d[7]=[0]。
            d[x].append(i)
        ans, k = 0, inf
        for x in sorted(d, reverse=True):
            # 2. ans 是滚动维护的历史最大值。新候选 d[x][-1] - k + 1 不能改进时保留原值。
            ans = max(ans, d[x][-1] - k + 1)
            k = min(k, d[x][0])
        return ans

# 解法 2 · 栈
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2863.%20Maximum%20Length%20of%20Semi-Decreasing%20Subarrays
class SolutionV2:
  def maxSubarrayLength(self, nums: list[int]) -> int:
    ans = 0
    stack = []

    for i in range(len(nums) - 1, -1, -1):
      # If nums[stack[-1]] <= nums[i], stack[-1] is better than i.
      # So, no need to append it.
      if not stack or nums[stack[-1]] > nums[i]:
        stack.append(i)

    for i, num in enumerate(nums):
      while stack and num > nums[stack[-1]]:
        # ans 是滚动维护的历史最大值。新候选 stack.pop() - i + 1 不能改进时保留原值。
        ans = max(ans, stack.pop() - i + 1)

    return ans

Solution = SolutionV1



# 解法 3 · 排序
# 与首解相比，省去散列表。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-length-of-semi-decreasing-subarrays.cpp

class SolutionV3(object):
    def maxSubarrayLength(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        idxs = list(range(len(nums)))
        idxs.sort(key=lambda x: nums[x], reverse=True)
        result = 0
        for left in range(len(nums)):
            while idxs and nums[idxs[-1]] < nums[left]:
                # result 是滚动维护的历史最大值。新候选 idxs.pop()-left+1 不能改进时保留原值。
                result = max(result, idxs.pop()-left+1)
        return result
