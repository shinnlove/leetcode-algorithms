# LeetCode 954 · 二倍数对数组 / Array of Doubled Pairs · Medium
# 01_数组与哈希 / 01_查找与计数 · 全局 #1783
# https://leetcode.cn/problems/array-of-doubled-pairs/
# 哈希表 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0954.Array%20of%20Doubled%20Pairs/README.md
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

# 解法 1 · 哈希表 + 排序
# 把数组重排成每项都是前一项的两倍。 $0$ 只能与 $0$ 配对，奇数个则失败。其余应按绝对值从小到大匹配：较小的 $x$ 必须能在 $2x$ 上找到足够次数，否则大数可能已被更小的数占用。计数表记录剩余次数。
# 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0954.Array%20of%20Doubled%20Pairs/README.md
class SolutionV1:
    def canReorderDoubled(self, arr: list[int]) -> bool:
        freq = Counter(arr)
        if freq[0] & 1:
            return False
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        for x in sorted(freq, key=abs):
            if freq[x << 1] < freq[x]:
                return False
            freq[x << 1] -= freq[x]
        return True

Solution = SolutionV1
