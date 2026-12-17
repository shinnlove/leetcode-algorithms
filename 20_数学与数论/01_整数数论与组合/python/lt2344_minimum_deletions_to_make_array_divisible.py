# LeetCode 2344 · 使数组可以被整除的最少删除次数 / Minimum Deletions to Make Array Divisible · Hard
# 配套笔记  ../LT_2344_数学与数论_使数组可以被整除的最少删除次数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,2,4,3],[9,6,9,3,15]] → 2
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1943
# https://leetcode.cn/problems/minimum-deletions-to-make-array-divisible/
# 数学 + 排序、数学 + 枚举（无需排序）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2344.Minimum%20Deletions%20to%20Make%20Array%20Divisible/README.md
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

# 解法 1 · 数学 + 排序
# 删去若干元素后，剩下的最小值须整除 $numsDivide$ 中每一个。该最小值必是 $\gcd(numsDivide)$ 的因子。 $n$ 可达 $10^5$。 先求 $x=\gcd(numsDivide)$，再将 $nums$ 升序扫描，第一个整除 $x$ 的值之前的个数即为删除次数；若没有则无解。
# 时间复杂度 O(m + log M + n log n)。其中 n 和 m 分别是数组 nums 和 numsDivide 的长度，而 M 是数组 numsDivide 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2344.Minimum%20Deletions%20to%20Make%20Array%20Divisible/README.md
class SolutionV1:
    def minOperations(self, nums: list[int], numsDivide: list[int]) -> int:
        # 1. 样例 1 中的一步  numsDivide[0]=9 → x=9。
        x = numsDivide[0]
        for v in numsDivide[1:]:
            x = gcd(x, v)
        # 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        for i, v in enumerate(nums):
            if x % v == 0:
                return i
        return -1

# 解法 2 · 数学 + 枚举（无需排序）
# 方法一为找最小合法因子而排序。直接扫描得到能整除 $x$ 的最小 $y$，再数小于 $y$ 的元素，时间降为线性。
# 时间复杂度 O(m + log M + n)，空间复杂度 O(1)。其中 n 和 m 分别是数组 nums 和 numsDivide 的长度，而 M 是数组 numsDivide 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2344.Minimum%20Deletions%20to%20Make%20Array%20Divisible/README.md
class SolutionV2:
    def minOperations(self, nums: list[int], numsDivide: list[int]) -> int:
        x = gcd(*numsDivide)
        y = min((v for v in nums if x % v == 0), default=0)
        return sum(v < y for v in nums) if y else -1

Solution = SolutionV1
