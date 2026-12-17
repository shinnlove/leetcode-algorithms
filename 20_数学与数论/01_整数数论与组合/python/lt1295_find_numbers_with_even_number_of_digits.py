# LeetCode 1295 · 统计位数为偶数的数字 / Find Numbers with Even Number of Digits · Easy
# 配套笔记  ../LT_1295_数学与数论_统计位数为偶数的数字.md
# 手算样例 1（参数列表 → 参考结果）  [[12,345,2,6,7896]] → 2
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #500
# https://leetcode.cn/problems/find-numbers-with-even-number-of-digits/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1295.Find%20Numbers%20with%20Even%20Number%20of%20Digits/README.md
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
# $n ≤ 500$，把每个数转成十进制字符串看长度奇偶即可。位数也可反复除 $10$ 得到，字符串写法更短。
# 时间复杂度 O(n log M)，空间复杂度 O(log M)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的元素的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1295.Find%20Numbers%20with%20Even%20Number%20of%20Digits/README.md
class SolutionV1:
    def findNumbers(self, nums: list[int]) -> int:
        return sum(len(str(x)) % 2 == 0 for x in nums)

Solution = SolutionV1



# 解法 2 · 二分查找
# 时间 O(nlog(logm)), n the length of nums, m is the max value of nums，空间 O(logm)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-numbers-with-even-number-of-digits.cpp
# Time:  O(nlog(logm)), n the length of nums, m is the max value of nums
# Space: O(logm)

import bisect


class SolutionV2(object):
    def __init__(self):
        M = 10**5
        self.__lookup = [0]
        i = 10
        # 边界自测  令 i 恰好等于 M，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < M:
            self.__lookup.append(i)
            i *= 10
        self.__lookup.append(i)

    def findNumbers(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def digit_count(n):
            # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            return bisect.bisect_right(self.__lookup, n)

        return sum(digit_count(n) % 2 == 0 for n in nums)
    




# 解法 3 · 递归调用实现
# 时间 O(nlogm), n the length of nums, m is the max value of nums，空间 O(logm)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-numbers-with-even-number-of-digits.cpp
import bisect
class SolutionV3(object):
    def findNumbers(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def digit_count(n):
            result = 0
            while n:
                n //= 10
                result += 1
            return result

        return sum(digit_count(n) % 2 == 0 for n in nums)


