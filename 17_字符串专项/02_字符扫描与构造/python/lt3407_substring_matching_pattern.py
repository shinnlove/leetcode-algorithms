# LeetCode 3407 · 子字符串匹配模式 / Substring Matching Pattern · Easy
# 配套笔记  ../LT_3407_字符串专项_子字符串匹配模式.md
# 手算样例 1（参数列表 → 参考结果）  ["leetcode","ee*e"] → true
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1838
# https://leetcode.cn/problems/substring-matching-pattern/
# 字符串匹配、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3407.Substring%20Matching%20Pattern/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3407.%20Substring%20Matching%20Pattern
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

# 解法 1 · 字符串匹配
# $p$ 中恰有一个 $*$，且 $|s|,|p|≤ 50$，即使回溯也能通过。真正需要保证的是：星号两侧的字面量在 $s$ 中按顺序出现，中间允许任意（含空）间隔。 若把 $p$ 整段当成正则去匹配整串，会把「子串」误写成「全串匹配」。题目只要求 $p$ 替换后是 $s$ 的某个子串。 因此按 $*$ 拆开得到至多两段字面量，从左到右在 $s$ 中依次 $find$，指针只前进不回退。任一段找不到则失败。
# 时间复杂度 O(nm)，空间复杂度 O(m)。其中 n 和 m 分别是字符串 s 和模式字符串 p 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3407.Substring%20Matching%20Pattern/README.md
class SolutionV1:
    def hasMatch(self, s: str, p: str) -> bool:
        i = 0
        for t in p.split("*"):
            # 样例 1 中的一步  t="ee", i=0, s="leetcode" → j=1。
            j = s.find(t, i)
            if j == -1:
                return False
            i = j + len(t)
        return True

# 解法 2 · 前缀和
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3407.%20Substring%20Matching%20Pattern
class SolutionV2:
  def hasMatch(self, s: str, p: str) -> bool:
    prefix, suffix = p.split('*')
    i = s.find(prefix)
    return i != -1 and s.find(suffix, i + len(prefix)) != -1

Solution = SolutionV1



# 解法 3 · kmp
# 时间 O(n + m)，空间 O(m)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/substring-matching-pattern.cpp
# Time:  O(n + m)
# Space: O(m)

# kmp 
class SolutionV3(object):
    def hasMatch(self, s, p):
        """
        :type s: str
        :type p: str
        :rtype: bool
        """
        def getPrefix(pattern):
            prefix = [-1]*len(pattern)
            j = -1
            for i in range(1, len(pattern)):
                while j+1 > 0 and pattern[j+1] != pattern[i]:
                    j = prefix[j]
                if pattern[j+1] == pattern[i]:
                    j += 1
                prefix[i] = j
            return prefix

        def KMP(text, pattern, i):
            prefix = getPrefix(pattern)
            j = -1
            for i in range(i, len(text)):
                while j+1 > 0 and pattern[j+1] != text[i]:
                    j = prefix[j]
                if pattern[j+1] == text[i]:
                    j += 1
                if j+1 == len(pattern):
                    return i-j
            return -1

        i = 0
        for x in p.split('*'):
            if not x:
                continue
            i = KMP(s, x, i)
            if i == -1:
                return False
            i += len(x)
        return True
  
