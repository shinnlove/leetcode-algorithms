# LeetCode 461 · 汉明距离 / Hamming Distance · Easy
# 配套笔记  ../LT_0461_位运算_汉明距离.md
# 手算样例 1（参数列表 → 参考结果）  [1,4] → 2
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #643
# https://leetcode.cn/problems/hamming-distance/
# 位运算、位异或
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0461.Hamming%20Distance/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/hamming-distance.cpp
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

# 解法 1 · 位运算
# 汉明距离是二进制不同位的个数。逐位比较需要循环 $32$ 次。 $x\oplus y$ 的 $1$ 位恰是不同位，对其做 $bit\_count$ 即可。 异或把比较收成一次字运算，再数 $1$ 的硬件指令或循环均可。 我们将 $x$ 和 $y$ 按位异或，得到的结果中的 $1$ 的个数就是汉明距离。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0461.Hamming%20Distance/README.md
class SolutionV1:
    def hammingDistance(self, x: int, y: int) -> int:
        return (x ^ y).bit_count()

# 解法 2 · 位异或
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/hamming-distance.cpp
# Time:  O(1)
# Space: O(1)

class SolutionV2(object):
    def hammingDistance(self, x, y):
        """
        :type x: int
        :type y: int
        :rtype: int
        """
        distance = 0
        # 1. 相同的比特异或得到 0，对同一个值异或两次会恢复原值。
        z = x ^ y
        while z:
            distance += 1
            # 2. 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
            z &= z - 1
        return distance

    def hammingDistance2(self, x, y):
        """
        :type x: int
        :type y: int
        :rtype: int
        """
        return bin(x ^ y).count('1')

Solution = SolutionV1
