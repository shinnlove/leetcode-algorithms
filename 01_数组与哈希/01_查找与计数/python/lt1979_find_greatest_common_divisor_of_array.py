# LeetCode 1979 · 找出数组的最大公约数 / Find Greatest Common Divisor of Array · Easy
# 配套笔记  ../LT_1979_数组与哈希_找出数组的最大公约数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,5,6,9,10]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1209
# https://leetcode.cn/problems/find-greatest-common-divisor-of-array/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1979.Find%20Greatest%20Common%20Divisor%20of%20Array/README.md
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
# 数组的最大公约数等于最大元与最小元的公约数，其余元素不必参与。一遍求两端再调用 $\gcd$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1979.Find%20Greatest%20Common%20Divisor%20of%20Array/README.md
class SolutionV1:
    def findGCD(self, nums: list[int]) -> int:
        return gcd(max(nums), min(nums))

Solution = SolutionV1
