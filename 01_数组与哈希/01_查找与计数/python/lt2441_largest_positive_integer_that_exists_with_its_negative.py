# LeetCode 2441 · 与对应负数同时存在的最大正整数 / Largest Positive Integer That Exists With Its Negative · Easy
# 配套笔记  ../LT_2441_数组与哈希_与对应负数同时存在的最大正整数.md
# 手算样例 1（参数列表 → 参考结果）  [[-1,2,-3,3]] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1256
# https://leetcode.cn/problems/largest-positive-integer-that-exists-with-its-negative/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2441.Largest%20Positive%20Integer%20That%20Exists%20With%20Its%20Negative/README.md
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
# $n ≤ 1000$，判断 $x$ 与 $-x$ 是否同时出现。放入集合后遍历集合，取同时存在相反数的最大正值；没有则 $-1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2441.Largest%20Positive%20Integer%20That%20Exists%20With%20Its%20Negative/README.md
class SolutionV1:
    def findMaxK(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[-1,2,-3,3] → s={2,3,-3,-1}。
        s = set(nums)
        return max((x for x in s if -x in s), default=-1)

Solution = SolutionV1
