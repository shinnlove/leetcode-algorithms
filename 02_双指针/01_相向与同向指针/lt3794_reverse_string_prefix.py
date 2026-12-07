# LeetCode 3794 · 反转字符串前缀 / Reverse String Prefix · Easy
# 02_双指针 / 01_相向与同向指针 · 全局 #1450
# https://leetcode.cn/problems/reverse-string-prefix/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3794.Reverse%20String%20Prefix/README.md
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
# 只需反转前 $k$ 个字符， $k$ 不超过串长。切片取前缀反转再拼回后缀即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3794.Reverse%20String%20Prefix/README.md
class SolutionV1:
    def reversePrefix(self, s: str, k: int) -> str:
        return s[:k][::-1] + s[k:]

Solution = SolutionV1



# 解法 2 · string
# 代码使用递归调用。 更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/reverse-string-prefix.cpp
# Time:  O(n)
# Space: O(1)

# string
class SolutionV2(object):
    def reversePrefix(self, s, k):
        """
        :type s: str
        :type k: int
        :rtype: str
        """
        def reverse(arr, left, right):
            while left < right:
                arr[left], arr[right] = arr[right], arr[left]
                left += 1
                right -=1
            return arr

        return "".join(reverse(list(s), 0, k-1))
