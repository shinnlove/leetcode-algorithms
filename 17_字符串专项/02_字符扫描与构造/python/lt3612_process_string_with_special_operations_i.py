# LeetCode 3612 · 用特殊操作处理字符串 I / Process String with Special Operations I · Medium
# 配套笔记  ../LT_3612_字符串专项_用特殊操作处理字符串_I.md
# 手算样例 1（参数列表 → 参考结果）  ["a#b%*"] → "ba"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1341
# https://leetcode.cn/problems/process-string-with-special-operations-i/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3612.Process%20String%20with%20Special%20Operations%20I/README.md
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
# 操作定义在当前结果串上，字母追加、`*` 删末位、`#` 复制、`%` 反转。 $n$ 不大，直接用列表模拟即可。 `#` 可能使长度倍增，最坏达指数级，但仍是题目允许的物化方式。`*` 在空串上应忽略，避免越界。 按字符顺序执行后拼接列表。同一结构同时支持尾部删除、整段复制与原地反转。
# 时间复杂度 O(2^n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。最坏情况下，可能会因为 `#` 操作导致 result 的长度每次翻倍，因此时间复杂度是指数级的。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3612.Process%20String%20with%20Special%20Operations%20I/README.md
class SolutionV1:
    def processStr(self, s: str) -> str:
        result = []
        for c in s:
            if c.isalpha():
                # 样例 1 中的一步  c="a", result=[] → result=["a"]。
                result.append(c)
            elif c == "*" and result:
                result.pop()
            elif c == "#":
                result.extend(result)
            elif c == "%":
                result.reverse()
        return "".join(result)

Solution = SolutionV1



# 解法 2 · 模拟, deque
# 时间 O(r), r = len(result)，空间 O(r)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/process-string-with-special-operations-i.cpp
# Time:  O(r), r = len(result)
# Space: O(r)

import collections


# simulation, deque
class SolutionV2(object):
    def processStr(self, s):
        """
        :type s: str
        :rtype: str
        """
        result = collections.deque()
        right = True
        for x in s:
            if x == '*':
                if not result:
                    continue
                if right:
                    result.pop()
                else:
                    result.popleft()
            elif x == '#':
                result.extend(result)
            elif x == '%':
                right = not right
            else:
                if right:
                    result.append(x)
                else:
                    result.appendleft(x)
        if not right:
            result.reverse()
        return "".join(result)
