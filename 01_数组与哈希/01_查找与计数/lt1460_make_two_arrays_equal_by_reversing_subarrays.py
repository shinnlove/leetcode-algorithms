# LeetCode 1460 · 通过翻转子数组使两个数组相等 / Make Two Arrays Equal by Reversing Subarrays · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #1900
# https://leetcode.cn/problems/make-two-arrays-equal-by-reversing-subarrays/
# 排序、计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1460.Make%20Two%20Arrays%20Equal%20by%20Reversing%20Subarrays/README.md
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

# 解法 1 · 排序
# 任意子数组翻转等价于可以任意重排。 $n≤ 1000$，两数组排序后相等当且仅当能互变。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1460.Make%20Two%20Arrays%20Equal%20by%20Reversing%20Subarrays/README.md
class SolutionV1:
    def canBeEqual(self, target: list[int], arr: list[int]) -> bool:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        return sorted(target) == sorted(arr)

# 解法 2 · 计数
# 方法一花费 $O(n log n)$。值域仅为 $1$～ $1000$，比较频次即可，线性判定。
# 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 arr 的长度，而 M 是数组元素的范围，本题中 M = 1001。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1460.Make%20Two%20Arrays%20Equal%20by%20Reversing%20Subarrays/README.md
class SolutionV2:
    def canBeEqual(self, target: list[int], arr: list[int]) -> bool:
        return Counter(target) == Counter(arr)

Solution = SolutionV1
