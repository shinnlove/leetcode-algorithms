# LeetCode 520 · 检测大写字母 / Detect Capital · Easy
# 配套笔记  ../LT_0520_字符串专项_检测大写字母.md
# 手算样例 1（参数列表 → 参考结果）  ["USA"] → true
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1194
# https://leetcode.cn/problems/detect-capital/
# 统计大写字母的个数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0520.Detect%20Capital/README.md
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

# 解法 1 · 统计大写字母的个数
# 合法大小写只有三种：全小写、全大写、或仅首字母大写。扫描一遍统计大写个数即可区分。 大写个数为 $0$ 或等于长度，或恰好为 $1$ 且首字母大写，三者之一即合法。无需多次正则或复制字符串。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 word 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0520.Detect%20Capital/README.md
class SolutionV1:
    def detectCapitalUse(self, word: str) -> bool:
        cnt = sum(c.isupper() for c in word)
        return cnt == 0 or cnt == len(word) or (cnt == 1 and word[0].isupper())

Solution = SolutionV1
