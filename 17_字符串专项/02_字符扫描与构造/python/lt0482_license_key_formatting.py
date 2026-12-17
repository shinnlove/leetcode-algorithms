# LeetCode 482 · 密钥格式化 / License Key Formatting · Easy
# 配套笔记  ../LT_0482_字符串专项_密钥格式化.md
# 手算样例 1（参数列表 → 参考结果）  ["5F3Z-2e-9-w",4] → "5F3Z-2E9W"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1883
# https://leetcode.cn/problems/license-key-formatting/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0482.License%20Key%20Formatting/README.md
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
# 去掉旧破折号后，从右每 $k$ 个字符一组，第一组可以更短，字母须大写。从右扫描再反转也可以，但要先知道第一组长度。 有效字符个数对 $k$ 取模得到第一组长度（模为 $0$ 则整组为 $k$）。从左写入大写，计数用尽就加破折号并重置为 $k$，最后去掉可能多写的尾部破折号。 第一组长度先算出来，从左输出就能保持「首组较短」而不用二次反转。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0482.License%20Key%20Formatting/README.md
class SolutionV1:
    def licenseKeyFormatting(self, s: str, k: int) -> str:
        n = len(s)
        cnt = (n - s.count("-")) % k or k
        ans = []
        for i, c in enumerate(s):
            if c == "-":
                continue
            # 样例 1 中的一步  c="5", ans=[] → ans=["5"]。
            ans.append(c.upper())
            cnt -= 1
            if cnt == 0:
                cnt = k
                if i != n - 1:
                    ans.append("-")
        return "".join(ans).rstrip("-")

Solution = SolutionV1
