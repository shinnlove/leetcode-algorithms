# LeetCode 3442 · 奇偶频次间的最大差值 I / Maximum Difference Between Even and Odd Frequency I · Easy
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1110
# https://leetcode.cn/problems/maximum-difference-between-even-and-odd-frequency-i/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3442.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20I/README.md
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

# 解法 1 · 计数
# 只要最大奇数频次减去最小偶数频次。字符串只含小写字母，计数一次即可。 无需枚举子串，题面针对整串的频次。 用计数器扫一遍，奇数频次取最大，偶数频次取最小，作差返回。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 \Sigma 是字符集，本题中 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3442.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20I/README.md
class SolutionV1:
    def maxDifference(self, s: str) -> int:
        cnt = Counter(s)
        a, b = 0, inf
        for v in cnt.values():
            if v % 2:
                a = max(a, v)
            else:
                b = min(b, v)
        return a - b

Solution = SolutionV1



# 解法 2 · 频数表
# 代码使用字符编码表。与首解相比，省去散列表。 完整实现位于本题的 Python 文件。返回处 `return mx-mn` 给出了这一版最终取值的位置。
# 时间 O(n + 26)，空间 O(26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-difference-between-even-and-odd-frequency-i.cpp
# Time:  O(n + 26)
# Space: O(26)

# freq table
class SolutionV2(object):
    def maxDifference(self, s):
        """
        :type s: str
        :rtype: int
        """
        cnt = [0]*26
        for x in s:
            cnt[ord(x)-ord('a')] += 1
        mn, mx = float("inf"), 0
        for x in cnt:
            if not x:
                continue
            if x%2 == 0:
                mn = min(mn, x)
            else:
                mx = max(mx, x)
        return mx-mn
