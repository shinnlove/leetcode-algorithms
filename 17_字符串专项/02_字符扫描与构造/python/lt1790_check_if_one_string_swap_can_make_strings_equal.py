# LeetCode 1790 · 仅执行一次字符串交换能否使两个字符串相等 / Check if One String Swap Can Make Strings Equal · Easy
# 配套笔记  ../LT_1790_字符串专项_仅执行一次字符串交换能否使两个字符串相等.md
# 手算样例 1（参数列表 → 参考结果）  ["bank","kanb"] → true
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #943
# https://leetcode.cn/problems/check-if-one-string-swap-can-make-strings-equal/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1790.Check%20if%20One%20String%20Swap%20Can%20Make%20Strings%20Equal/README.md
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
# 至多交换 $s1$ 中两个位置使其等于 $s2$。差异位置只能是 $0$ 个（已相等）或 $2$ 个（正好互换）。 扫描记下至多两处不同的字符对：超过两处，或第二处不能与第一处对调，则失败。恰好一处不同也无法靠一次交换修复。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1790.Check%20if%20One%20String%20Swap%20Can%20Make%20Strings%20Equal/README.md
class SolutionV1:
    def areAlmostEqual(self, s1: str, s2: str) -> bool:
        cnt = 0
        c1 = c2 = None
        for a, b in zip(s1, s2):
            if a != b:
                # 样例 1 中的一步  cnt=0 → cnt=1。
                cnt += 1
                if cnt > 2 or (cnt == 2 and (a != c2 or b != c1)):
                    return False
                c1, c2 = a, b
        return cnt != 1

Solution = SolutionV1
