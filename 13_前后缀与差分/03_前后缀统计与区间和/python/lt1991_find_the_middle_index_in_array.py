# LeetCode 1991 · 找到数组的中间位置 / Find the Middle Index in Array · Easy
# 配套笔记  ../LT_1991_前后缀与差分_找到数组的中间位置.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,-1,8,4]] → 3
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1500
# https://leetcode.cn/problems/find-the-middle-index-in-array/
# 前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1991.Find%20the%20Middle%20Index%20in%20Array/README.md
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

# 解法 1 · 前缀和
# 中间下标使左右和相等。预计算总和后从左扫描：先从右侧减去当前值再比较，相等则返回，否则累加到左侧。 避免每次重新求和，空间常数。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1991.Find%20the%20Middle%20Index%20in%20Array/README.md
class SolutionV1:
    def findMiddleIndex(self, nums: list[int]) -> int:
        l, r = 0, sum(nums)
        for i, x in enumerate(nums):
            # 样例 1 中的一步  r=16, x=2 → r=14。
            r -= x
            if l == r:
                return i
            l += x
        return -1

Solution = SolutionV1
