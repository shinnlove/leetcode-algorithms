# LeetCode 3151 · 特殊数组 I / Special Array I · Easy
# 配套笔记  ../LT_3151_数组与哈希_特殊数组_I.md
# 手算样例 1（参数列表 → 参考结果）  [[1]] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1216
# https://leetcode.cn/problems/special-array-i/
# 一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3151.Special%20Array%20I/README.md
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

# 解法 1 · 一次遍历
# 特殊数组要求相邻元素奇偶性不同。任一相等奇偶即失败，不必看更远的元素。 $n$ 很小，一次相邻比较足够。 对 `pairwise(nums)` 检查模 $2$ 是否都不同，全部不同则返回真。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3151.Special%20Array%20I/README.md
class SolutionV1:
    def isArraySpecial(self, nums: list[int]) -> bool:
        return all(a % 2 != b % 2 for a, b in pairwise(nums))

Solution = SolutionV1
