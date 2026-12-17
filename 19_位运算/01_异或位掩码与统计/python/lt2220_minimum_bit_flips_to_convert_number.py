# LeetCode 2220 · 转换数字的最少位翻转次数 / Minimum Bit Flips to Convert Number · Easy
# 配套笔记  ../LT_2220_位运算_转换数字的最少位翻转次数.md
# 手算样例 1（参数列表 → 参考结果）  [10,7] → 3
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1496
# https://leetcode.cn/problems/minimum-bit-flips-to-convert-number/
# 位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2220.Minimum%20Bit%20Flips%20to%20Convert%20Number/README.md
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
# 一次翻转改变 $start$ 的某一比特，要使它变成 $goal$。两个整数至多约 $30$ 位，枚举翻转集合可以，但每位独立：只有 $start$ 与 $goal$ 不同的位才需要翻。 异或 $start \oplus goal$ 恰在这些位上为 $1$，统计二进制中 $1$ 的个数即为最少翻转次数。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是题目中整数的大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2220.Minimum%20Bit%20Flips%20to%20Convert%20Number/README.md
class SolutionV1:
    def minBitFlips(self, start: int, goal: int) -> int:
        return (start ^ goal).bit_count()

Solution = SolutionV1
