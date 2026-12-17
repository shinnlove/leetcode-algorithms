# LeetCode 2264 · 字符串中最大的 3 位相同数字 / Largest 3-Same-Digit Number in String · Easy
# 配套笔记  ../LT_2264_字符串专项_字符串中最大的_3_位相同数字.md
# 手算样例 1（参数列表 → 参考结果）  ["6777133339"] → "777"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1313
# https://leetcode.cn/problems/largest-3-same-digit-number-in-string/
# 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2264.Largest%203-Same-Digit%20Number%20in%20String/README.md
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

# 解法 1 · 枚举
# 要找 $num$ 中出现过的最大「三位相同」子串。长度 $10^3$，从大到小检查 $999,\ldots,000$ 是否为子串即可，命中即最大。 对 $i$ 从 $9$ 到 $0$，判断 $str(i)*3$ 是否在 $num$ 中。都没有则返回空串。
# 时间复杂度 O(10n)，空间复杂度 O(1)。其中 n 是字符串 num 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2264.Largest%203-Same-Digit%20Number%20in%20String/README.md
class SolutionV1:
    def largestGoodInteger(self, num: str) -> str:
        for i in range(9, -1, -1):
            if (s := str(i) * 3) in num:
                return s
        return ""

Solution = SolutionV1
