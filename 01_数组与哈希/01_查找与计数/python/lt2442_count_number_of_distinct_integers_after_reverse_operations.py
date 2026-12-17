# LeetCode 2442 · 反转之后不同整数的数目 / Count Number of Distinct Integers After Reverse Operations · Medium
# 配套笔记  ../LT_2442_数组与哈希_反转之后不同整数的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,13,10,12,31]] → 6
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1481
# https://leetcode.cn/problems/count-number-of-distinct-integers-after-reverse-operations/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2442.Count%20Number%20of%20Distinct%20Integers%20After%20Reverse%20Operations/README.md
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

# 解法 1 · 哈希表
# 每个原数及其数位反转都要计入集合。 $n ≤ 10^5$、数值 $≤ 10^6$，反转可按字符串倒置。先把原数组放入集合，再逐个插入反转结果，大小即为答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2442.Count%20Number%20of%20Distinct%20Integers%20After%20Reverse%20Operations/README.md
class SolutionV1:
    def countDistinctIntegers(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[1,13,10,12,31] → s={1,10,12,13,31}。
        s = set(nums)
        for x in nums:
            y = int(str(x)[::-1])
            s.add(y)
        return len(s)

Solution = SolutionV1



# 解法 2 · 乘除取位、递归调用实现
# 时间 O(nlogr), r = max(nums)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-number-of-distinct-integers-after-reverse-operations.cpp
# Time:  O(nlogr), r = max(nums)
# Space: O(n)

# hash table   
class SolutionV2(object):
    def countDistinctIntegers(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def reverse(n):
            result = 0
            while n:
                result = result*10 + n%10
                n //= 10
            return result

        return len({y for x in nums for y in (x, reverse(x))})


