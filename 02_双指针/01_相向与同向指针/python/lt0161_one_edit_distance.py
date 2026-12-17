# LeetCode 161 · 相隔为 1 的编辑距离 / One Edit Distance · Medium
# 配套笔记  ../LT_0161_双指针_相隔为_1_的编辑距离.md
# 手算样例 1（参数列表 → 参考结果）  ["ab","acb"] → true
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1971
# https://leetcode.cn/problems/one-edit-distance/
# 分情况讨论
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0161.One%20Edit%20Distance/README.md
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

# 解法 1 · 分情况讨论
# 判断能否用恰好一次插入、删除或替换把 $s$ 变成 $t$。长度差超过 $1$ 则不可能。 $n≤ 10^4$。先保证 $s$ 不短于 $t$，扫到第一处不同：等长则比较后面是否相同（替换），不等长则比较 $s$ 删掉该字符后是否等于 $t$ 剩余（删除）。全部相同则只能是 $s$ 恰好比 $t$ 多一个字符。
# 时间复杂度 O(m)，空间复杂度 O(1)。其中 m 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0161.One%20Edit%20Distance/README.md
class SolutionV1:
    def isOneEditDistance(self, s: str, t: str) -> bool:
        if len(s) < len(t):
            return self.isOneEditDistance(t, s)
        m, n = len(s), len(t)
        if m - n > 1:
            return False
        for i, c in enumerate(t):
            if c != s[i]:
                return s[i + 1 :] == t[i + 1 :] if m == n else s[i + 1 :] == t[i:]
        return m == n + 1

Solution = SolutionV1
