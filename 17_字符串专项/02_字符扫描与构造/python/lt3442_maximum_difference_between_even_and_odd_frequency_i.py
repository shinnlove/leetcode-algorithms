# LeetCode 3442 · 奇偶频次间的最大差值 I / Maximum Difference Between Even and Odd Frequency I · Easy
# 配套笔记  ../LT_3442_字符串专项_奇偶频次间的最大差值_I.md
# 手算样例 1（参数列表 → 参考结果）  ["aaaaabbc"] → 3
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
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
        # 1. 样例 1 中的一步  s="aaaaabbc" → cnt={"a":5,"b":2,"c":1}。
        cnt = Counter(s)
        a, b = 0, inf
        for v in cnt.values():
            if v % 2:
                # 2. a 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                a = max(a, v)
            else:
                # 3. b 是滚动维护的历史最小值。新候选 v 不能改进时保留原值。
                b = min(b, v)
        return a - b

Solution = SolutionV1



# 解法 2 · 频数表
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
            # 1. cnt 以 ord(x)-ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[ord(x)-ord('a')] += 1
        mn, mx = float("inf"), 0
        for x in cnt:
            if not x:
                continue
            if x%2 == 0:
                # 2. mn 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                mn = min(mn, x)
            else:
                # 3. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                mx = max(mx, x)
        return mx-mn
