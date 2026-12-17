# LeetCode 3927 · 可整除替换后的数组最小元素和 / Minimize Array Sum Using Divisible Replacements · Medium
# 配套笔记  ../LT_3927_贪心_可整除替换后的数组最小元素和.md
# 手算样例 1（参数列表 → 参考结果）  [[3,6,2]] → 7
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1632
# https://leetcode.cn/problems/minimize-array-sum-using-divisible-replacements/
# 按倍数筛最小可替代值
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimize-array-sum-using-divisible-replacements.cpp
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

# 解法 1 · 按倍数筛最小可替代值
# 从小到大处理实际出现的除数。一个值第一次被覆盖时即得到最小的可用因子。累加时使用 long。
# 时间 O(n + rlogr), r = max(nums)，空间 O(r)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimize-array-sum-using-divisible-replacements.cpp
# Time:  O(n + rlogr), r = max(nums)
# Space: O(r)

# number theory
class SolutionV1(object):
    def minArraySum(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        # 样例 1 中的一步  nums=[3,6,2] → mx=6。
        mx = max(nums)
        lookup = [0]*(mx+1)
        for x in nums:
            lookup[x] = x
        for i in range(1, mx+1):
            if not lookup[i]:
                continue
            for j in range(i+i, mx+1, i):
                if lookup[j] == j:
                    lookup[j] = i
        return sum(lookup[x] for x in nums)

Solution = SolutionV1
