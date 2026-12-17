# LeetCode 2315 · 统计星号 / Count Asterisks · Easy
# 配套笔记  ../LT_2315_字符串专项_统计星号.md
# 手算样例 1（参数列表 → 参考结果）  ["l|*e*et|c**o|*de|"] → 2
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1991
# https://leetcode.cn/problems/count-asterisks/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2315.Count%20Asterisks/README.md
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
# 竖线成对出现，只需统计不在任何一对之间的星号。 $s$ 长度不超过 $1000$，一次扫描足够。 用开关 $ok$ 表示当前是否处于成对竖线之外。遇到 `|` 翻转开关，遇到 `*` 仅在开关打开时计数。无需真正切分字符串。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2315.Count%20Asterisks/README.md
class SolutionV1:
    def countAsterisks(self, s: str) -> int:
        ans, ok = 0, 1
        for c in s:
            if c == "*":
                # 样例 1 中的一步  ans=0, ok=1 → ans=1。
                ans += ok
            elif c == "|":
                ok ^= 1
        return ans

Solution = SolutionV1
