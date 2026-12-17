# LeetCode 2654 · 使数组所有元素变成 1 的最少操作次数 / Minimum Number of Operations to Make All Array Elements Equal to 1 · Medium
# 配套笔记  ../LT_2654_数学与数论_使数组所有元素变成_1_的最少操作次数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,6,3,4]] → 4
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1491
# https://leetcode.cn/problems/minimum-number-of-operations-to-make-all-array-elements-equal-to-1/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2654.Minimum%20Number%20of%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%201/README.md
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
# 一次操作用相邻 gcd 覆盖其中一个数。若已有 $1$，其余位置各需一次覆盖，共 $n-cnt$。否则须先在某处制造 $1$。 gcd 具有区间递降性质，最短能得到 $1$ 的子数组长度 $mi$ 即制造 $1$ 的最少步数 $mi-1$，再把这个 $1$ 扩到其余 $n-1$ 个位置。 $n ≤ 50$，枚举区间累计 gcd 即可；若全局 gcd 大于 $1$ 则无解。
# 时间复杂度 O(n(n + log M))，空间复杂度 O(log M)。其中 n 和 M 分别是数组 nums 的长度以及数组 nums 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2654.Minimum%20Number%20of%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%201/README.md
class SolutionV1:
    def minOperations(self, nums: list[int]) -> int:
        n = len(nums)
        cnt = nums.count(1)
        if cnt:
            return n - cnt
        # 1. 样例 1 中的一步  n=4 → mi=5。
        mi = n + 1
        for i in range(n):
            g = 0
            for j in range(i, n):
                g = gcd(g, nums[j])
                if g == 1:
                    # 2. mi 是滚动维护的历史最小值。新候选 j - i + 1 不能改进时保留原值。
                    mi = min(mi, j - i + 1)
        return -1 if mi > n else n - 1 + mi - 1

Solution = SolutionV1



# 解法 2 · 数学, 数论, constructive algorithms
# 时间 O(n^2)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-operations-to-make-all-array-elements-equal-to-1.cpp
# Time:  O(n^2)
# Space: O(1)

# math, number theory, constructive algorithms
class SolutionV2(object):
    def minOperations(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def gcd(a, b):
            while b:
                a, b = b, a%b
            return a

        cnt = nums.count(1)
        if cnt:
            return len(nums)-cnt
        result = float("inf")
        for i in range(len(nums)): 
            g = nums[i]
            for j in range(i+1, len(nums)):
                g = gcd(g, nums[j])
                if g == 1:
                    # result 是滚动维护的历史最小值。新候选 j-i 不能改进时保留原值。
                    result = min(result, j-i)
                    break
        return result+(len(nums)-1) if result != float("inf") else -1
