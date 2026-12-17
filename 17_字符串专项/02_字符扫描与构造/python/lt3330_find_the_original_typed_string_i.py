# LeetCode 3330 · 找到初始输入字符串 I / Find the Original Typed String I · Easy
# 配套笔记  ../LT_3330_字符串专项_找到初始输入字符串_I.md
# 手算样例 1（参数列表 → 参考结果）  ["abbcccc"] → 5
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1043
# https://leetcode.cn/problems/find-the-original-typed-string-i/
# 直接遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3330.Find%20the%20Original%20Typed%20String%20I/README.md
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

# 解法 1 · 直接遍历
# Alice 至多有一处「长按」，因此可能的原串要么是 $word$ 本身，要么是某段连续相同字符少按一次。 $n ≤ 100$，扫描相邻相等位置即可。每一对相邻相同字符对应一次可缩短的长按。 故答案为相邻相等对数加 $1$（全部不缩短的那一种）。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3330.Find%20the%20Original%20Typed%20String%20I/README.md
class SolutionV1:
    def possibleStringCount(self, word: str) -> int:
        return 1 + sum(x == y for x, y in pairwise(word))

Solution = SolutionV1
