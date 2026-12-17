# LeetCode 2160 · 拆分数位后四位数字的最小和 / Minimum Sum of Four Digit Number After Splitting Digits · Easy
# 配套笔记  ../LT_2160_贪心_拆分数位后四位数字的最小和.md
# 手算样例 1（参数列表 → 参考结果）  [2932] → 52
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1856
# https://leetcode.cn/problems/minimum-sum-of-four-digit-number-after-splitting-digits/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2160.Minimum%20Sum%20of%20Four%20Digit%20Number%20After%20Splitting%20Digits/README.md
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

# 解法 1 · 排序
# 四位数字拆成两个整数，要求和最小。前导零允许。枚举所有拆分方式数量很少，但更直接的是让两个数都尽量小，即较小的两个数字做十位。 取出四位排序后，十位取最小的两个，个位取剩下两个。 和为 $10(a+b)+c+d$。
# 题面固定字长模型下时间 O(1)，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2160.Minimum%20Sum%20of%20Four%20Digit%20Number%20After%20Splitting%20Digits/README.md
class SolutionV1:
    def minimumSum(self, num: int) -> int:
        nums = []
        while num:
            # 1. 样例 1 中的一步  num=2932, nums=[] → nums=[2]。
            nums.append(num % 10)
            num //= 10
        # 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        return 10 * (nums[0] + nums[1]) + nums[2] + nums[3]

Solution = SolutionV1



# 解法 2 · 贪心
# 时间 O(d) = O(1), d is the number of digits，空间 O(d) = O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-sum-of-four-digit-number-after-splitting-digits.cpp
# Time:  O(d) = O(1), d is the number of digits
# Space: O(d) = O(1)

# greedy
class SolutionV2(object):
    def minimumSum(self, num):
        """
        :type num: int
        :rtype: int
        """
        def inplace_counting_sort(nums, reverse=False):  # Time: O(n)
            count = [0]*(max(nums)+1)
            for num in nums:
                # 1. count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                count[num] += 1
            for i in range(1, len(count)):
                count[i] += count[i-1]
            for i in reversed(range(len(nums))):  # inplace but unstable sort
                while nums[i] >= 0:
                    # 2. count 以 nums[i] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    count[nums[i]] -= 1
                    j = count[nums[i]]
                    nums[i], nums[j] = nums[j], ~nums[i]
            for i in range(len(nums)):
                nums[i] = ~nums[i]  # restore values
            if reverse:  # unstable sort
                nums.reverse()
    
        nums = list(map(int, list(str(num))))
        inplace_counting_sort(nums)
        a = b = 0
        for x in nums:
            a = a*10+x
            a, b = b, a
        return a+b


