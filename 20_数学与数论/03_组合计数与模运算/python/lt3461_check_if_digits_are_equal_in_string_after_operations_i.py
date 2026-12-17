# LeetCode 3461 · 判断操作后字符串中的数字是否相等 I / Check If Digits Are Equal in String After Operations I · Easy
# 配套笔记  ../LT_3461_数学与数论_判断操作后字符串中的数字是否相等_I.md
# 手算样例 1（参数列表 → 参考结果）  ["3902"] → true
# 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
# 20_数学与数论 / 03_组合计数与模运算 · 全局 #912
# https://leetcode.cn/problems/check-if-digits-are-equal-in-string-after-operations-i/
# 模拟、优化前
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3461.Check%20If%20Digits%20Are%20Equal%20in%20String%20After%20Operations%20I/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/438/c/README.md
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
# 每次把相邻两数之和模 $10$ 写成新串，直到剩两位。 $n≤ 100$，直接模拟 $O(n^2)$ 即可。 不必保留历史串，原地把第 $i$ 位写成 $(t[i]+t[i+1])\bmod 10$，层数从 $n-1$ 降到 $2$。 最后比较 $t[0]$ 与 $t[1]$。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3461.Check%20If%20Digits%20Are%20Equal%20in%20String%20After%20Operations%20I/README.md
class SolutionV1:
    def hasSameDigits(self, s: str) -> bool:
        # 样例 1 中的一步  s="3902" → t=[3,9,0,2]。
        t = list(map(int, s))
        n = len(t)
        for k in range(n - 1, 1, -1):
            for i in range(k):
                t[i] = (t[i] + t[i + 1]) % 10
        return t[0] == t[1]


Solution = SolutionV1
