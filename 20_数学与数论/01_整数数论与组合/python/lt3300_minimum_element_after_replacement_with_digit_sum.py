# LeetCode 3300 · 替换为数位和以后的最小元素 / Minimum Element After Replacement With Digit Sum · Easy
# 配套笔记  ../LT_3300_数学与数论_替换为数位和以后的最小元素.md
# 手算样例 1（参数列表 → 参考结果）  [[10,12,13,14]] → 1
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1361
# https://leetcode.cn/problems/minimum-element-after-replacement-with-digit-sum/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3300.Minimum%20Element%20After%20Replacement%20With%20Digit%20Sum/README.md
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
# 题目要求对每个元素取数位和后再求最小值。 $n ≤ 100$ 且 $M ≤ 10^4$，逐个数拆位的代价仅为 $O(log M)$，整体可行。 数位和只依赖该数本身，元素之间没有耦合，因此不必排序或建表。遍历时维护当前最小值即可。 为此对每个 $x$ 累加各位数字，再对所有结果取 $min$。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和数组中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3300.Minimum%20Element%20After%20Replacement%20With%20Digit%20Sum/README.md
class SolutionV1:
    def minElement(self, nums: list[int]) -> int:
        return min(sum(int(b) for b in str(x)) for x in nums)

Solution = SolutionV1



# 解法 2 · array
# 时间 O(nlogr)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-element-after-replacement-with-digit-sum.cpp
# Time:  O(nlogr)
# Space: O(1)

# array
class SolutionV2(object):
    def minElement(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def f(x):
            result = 0
            while x:
                result += x%10
                x //= 10
            return result

        return min(f(x) for x in nums)
