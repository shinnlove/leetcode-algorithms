# LeetCode 1893 · 检查是否区域内所有整数都被覆盖 / Check if All the Integers in a Range Are Covered · Easy
# 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1997
# https://leetcode.cn/problems/check-if-all-the-integers-in-a-range-are-covered/
# 差分数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1893.Check%20if%20All%20the%20Integers%20in%20a%20Range%20Are%20Covered/README.md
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

# 解法 1 · 差分数组
# 判断 $[left,right]$ 是否都被给定区间覆盖。值域不超过 $50$，不必用线段树。 差分数组在每个 $[l,r]$ 的左端 $+1$、右端后一位 $-1$，前缀和即该点被覆盖次数。若 $[left,right]$ 中出现前缀和为 $0$ 的点则未完全覆盖。
# 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 ranges 的长度，而 M 是区间的最大值，本题中 M ≤ 50。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1893.Check%20if%20All%20the%20Integers%20in%20a%20Range%20Are%20Covered/README.md
class SolutionV1:
    def isCovered(self, ranges: list[list[int]], left: int, right: int) -> bool:
        diff = [0] * 52
        for l, r in ranges:
            diff[l] += 1
            diff[r + 1] -= 1
        s = 0
        for i, x in enumerate(diff):
            s += x
            if s <= 0 and left <= i <= right:
                return False
        return True

Solution = SolutionV1



# 解法 2 · if r is big, this is better
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(nlogn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/check-if-all-the-integers-in-a-range-are-covered.cpp

class SolutionV2(object):
    def isCovered(self, ranges, left, right):
        """
        :type ranges: List[List[int]]
        :type left: int
        :type right: int
        :rtype: bool
        """
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        ranges.sort()
        for l, r in ranges:
            if l <= left <= r:
                left = r+1
        return left > right


