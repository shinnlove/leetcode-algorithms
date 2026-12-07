# LeetCode 3718 · 缺失的最小倍数 / Smallest Missing Multiple of K · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #1583
# https://leetcode.cn/problems/smallest-missing-multiple-of-k/
# 哈希表 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3718.Smallest%20Missing%20Multiple%20of%20K/README.md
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

# 解法 1 · 哈希表 + 枚举
# 所求是最小的正倍数 $k,2k,\ldots$ 中未出现者。 $n$ 与 $k$ 都不超过 $100$，先把数组放入集合，再从小到大枚举倍数即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3718.Smallest%20Missing%20Multiple%20of%20K/README.md
class SolutionV1:
    def missingMultiple(self, nums: list[int], k: int) -> int:
        s = set(nums)
        for i in count(1):
            x = k * i
            if x not in s:
                return x

Solution = SolutionV1
