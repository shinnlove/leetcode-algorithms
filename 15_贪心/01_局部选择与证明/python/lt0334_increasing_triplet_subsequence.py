# LeetCode 334 · 递增的三元子序列 / Increasing Triplet Subsequence · Medium
# 配套笔记  ../LT_0334_贪心_递增的三元子序列.md
# 维护长度一和长度二的最小末尾，是 LIS 的特例。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → true
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #187
# https://leetcode.cn/problems/increasing-triplet-subsequence/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0334.Increasing%20Triplet%20Subsequence/README.md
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

# 解法 1 · 维护最小第一项和第二项
# 判断是否存在下标递增且值严格递增的三元组。枚举中间点为 $O(n^2)$。只需知道左侧更小值与当前可接的第二小值。 维护 $mi<mid$，扫描时：大于 $mid$ 则已构成三元；否则若不大于 $mi$ 则更新 $mi$，不然更新 $mid$。 $mid$ 的原下标不必保存，因其一定出现在更小的 $mi$ 之后。
# 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0334.Increasing%20Triplet%20Subsequence/README.md
class SolutionV1:
    def increasingTriplet(self, nums: list[int]) -> bool:
        mi, mid = inf, inf
        for num in nums:
            # 1. 边界自测  令 num 恰好等于 mid，不会进入这一分支。若改变比较符号，最小反例是什么？
            if num > mid:
                return True
            if num <= mi:
                # 2. 样例 1 中的一步  num=1 → mi=1。
                mi = num
            else:
                mid = num
        return False

Solution = SolutionV1



# 解法 2 · 二分查找
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/increasing-triplet-subsequence.cpp
# Time:  O(n)
# Space: O(1)

import bisect


class SolutionV2(object):
    def increasingTriplet(self, nums):
        """
        :type nums: List[int]
        :rtype: bool
        """
        min_num, a, b = float("inf"), float("inf"), float("inf")
        for c in nums:
            # 边界自测  令 min_num 恰好等于 c，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if min_num >= c:
                min_num = c
            elif b >= c:
                a, b = min_num, c
            else:  # a < b < c
                return True
        return False

# Time:  O(n * logk)
# Space: O(k)
# Generalization of k-uplet.
class Solution_GeneralizationV2(object):
    def increasingTriplet(self, nums):
        """
        :type nums: List[int]
        :rtype: bool
        """
        def increasingKUplet(nums, k):
            inc = [float('inf')] * (k - 1)
            for num in nums:
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                i = bisect.bisect_left(inc, num)
                if i >= k - 1:
                    return True
                inc[i] = num
            return k == 0

        return increasingKUplet(nums, 3)

