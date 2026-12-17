# LeetCode 2815 · 数组中的最大数对和 / Max Pair Sum in an Array · Easy
# 配套笔记  ../LT_2815_数组与哈希_数组中的最大数对和.md
# 手算样例 1（参数列表 → 参考结果）  [[51,71,17,24,42]] → 88
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1577
# https://leetcode.cn/problems/max-pair-sum-in-an-array/
# 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2815.Max%20Pair%20Sum%20in%20an%20Array/README.md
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

# 解法 1 · 枚举
# $n≤ 100$，枚举所有数对并比较十进制最大数位即可判断是否合法。无需先按最大数位分组再取最大的两个数。
# 时间复杂度 O(n^2 log M)。其中 n 是数组的长度，而 M 是数组中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2815.Max%20Pair%20Sum%20in%20an%20Array/README.md
class SolutionV1:
    def maxSum(self, nums: list[int]) -> int:
        ans = -1
        for i, x in enumerate(nums):
            for y in nums[i + 1 :]:
                v = x + y
                if ans < v and max(str(x)) == max(str(y)):
                    # 样例 1 中的一步  v=88 → ans=88。
                    ans = v
        return ans

Solution = SolutionV1



# 解法 2 · 哈希表
# 时间 O(nlogr)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/max-pair-sum-in-an-array.cpp
# Time:  O(nlogr)
# Space: O(1)

# hash table
class SolutionV2(object):
    def maxSum(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def max_digit(x):
            result = 0
            while x:
                x, r = divmod(x, 10)
                # 1. result 是滚动维护的历史最大值。新候选 r 不能改进时保留原值。
                result = max(result, r)
            return result
    
        result = -1
        lookup = {}
        for x in nums:
            mx = max_digit(x)
            if mx not in lookup:
                lookup[mx] = x
                continue
            # 2. result 是滚动维护的历史最大值。新候选 lookup[mx]+x 不能改进时保留原值。
            result = max(result, lookup[mx]+x)
            lookup[mx] = max(lookup[mx], x)
        return result



# 解法 3 · 乘除取位、递归调用实现
# 时间 O(\Sigmalog(nums[i]))，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2815.%20Max%20Pair%20Sum%20in%20an%20Array
class SolutionV3:
  def maxSum(self, nums: list[int]) -> int:
    ans = 0
    # maxNum[i] := the maximum num we met so far with the maximum digit i
    maxNum = [0] * 10

    def getMaxDigit(num: int) -> int:
      maxDigit = 0
      while num > 0:
        # 1. maxDigit 是滚动维护的历史最大值。新候选 num % 10 不能改进时保留原值。
        maxDigit = max(maxDigit, num % 10)
        num //= 10
      return maxDigit

    for num in nums:
      d = getMaxDigit(num)
      if maxNum[d] > 0:
        # 2. ans 是滚动维护的历史最大值。新候选 num + maxNum[d] 不能改进时保留原值。
        ans = max(ans, num + maxNum[d])
      maxNum[d] = max(maxNum[d], num)

    return -1 if ans == 0 else ans
