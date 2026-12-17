# LeetCode 453 · 最小操作次数使数组元素相等 / Minimum Moves to Equal Array Elements · Medium
# 配套笔记  ../LT_0453_数学与数论_最小操作次数使数组元素相等.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1077
# https://leetcode.cn/problems/minimum-moves-to-equal-array-elements/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0453.Minimum%20Moves%20to%20Equal%20Array%20Elements/README.md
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

# 解法 1 · 数学
# 每次把 $n-1$ 个数加一，等价于把剩下那个数减一，直到全部等于最小值。模拟加一会改动整个数组。 因此答案是每个数减到最小值的次数之和，即 $\sum nums - n·min(nums)$。 一次求最小与总和即可，不必真的执行操作。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0453.Minimum%20Moves%20to%20Equal%20Array%20Elements/README.md
class SolutionV1:
    def minMoves(self, nums: list[int]) -> int:
        return sum(nums) - min(nums) * len(nums)

Solution = SolutionV1



# 解法 2 · 排序
# 受到上面的想法的启发，反思方法一，没必要每次循环都排下序，按照相减的策略，排序后，第一个元素就是最小元素，再求出其他元素与最小元素的差的和即可。 排序算法的时间复杂度是O(nlog(n))
# 排序算法的时间复杂度是O(nlog(n))
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/400-499/453.%20Minimum%20Moves%20to%20Equal%20Array%20Elements%20%E6%9C%80%E5%B0%8F%E6%93%8D%E4%BD%9C%E6%AC%A1%E6%95%B0%E4%BD%BF%E6%95%B0%E7%BB%84%E5%85%83%E7%B4%A0%E7%9B%B8%E7%AD%89.md
class SolutionV2:
    def minMoves(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        # 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        res = 0
        for num in nums:
            # 2. 本轮对 res 的贡献是 num - nums[0]。手推时保留累加前后的两个值，检查是否多算了一次。
            res += num - nums[0]
        return res
