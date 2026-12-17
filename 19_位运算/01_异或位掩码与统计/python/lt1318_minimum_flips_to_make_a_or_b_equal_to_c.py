# LeetCode 1318 · 或运算的最小翻转次数 / Minimum Flips to Make a OR b Equal to c · Medium
# 配套笔记  ../LT_1318_位运算_或运算的最小翻转次数.md
# 手算样例 1（参数列表 → 参考结果）  [2,6,5] → 3
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #736
# https://leetcode.cn/problems/minimum-flips-to-make-a-or-b-equal-to-c/
# 位运算、位异或
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1318.Minimum%20Flips%20to%20Make%20a%20OR%20b%20Equal%20to%20c/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-flips-to-make-a-or-b-equal-to-c.cpp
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

# 解法 1 · 位运算
# 按位或等于 $c$ 的最少翻转。位与位独立，不必枚举整数。对每一位：若 $c$ 该位为 $0$，则 $a$、 $b$ 中每一个 $1$ 都要翻掉；若为 $1$，则仅当 $a$、 $b$ 该位都为 $0$ 时需要翻一次。累加 $32$ 位即可。 我们可以枚举 $a$, $b$, $c$ 的二进制表示的每一位，分别记为 $x$, $y$, $z$。如果 $x$ 和 $y$ 的按位或运算结果与 $z$ 不同，此时我们判断 $x$ 和 $y$ 是否都是 $1$，如果是，则需要翻转两次，否则只需要翻转一次。我们将所有需要翻转的次数累加即可。
# 时间复杂度 O(log M)，空间复杂度 O(1)。其中 M 是题目中数字的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1318.Minimum%20Flips%20to%20Make%20a%20OR%20b%20Equal%20to%20c/README.md
class SolutionV1:
    def minFlips(self, a: int, b: int, c: int) -> int:
        ans = 0
        for i in range(32):
            # 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
            x, y, z = a >> i & 1, b >> i & 1, c >> i & 1
            ans += x + y if z == 0 else int(x == 0 and y == 0)
        return ans

# 解法 2 · 位异或
# 时间 O(5)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-flips-to-make-a-or-b-equal-to-c.cpp
# Time:  O(31)
# Space: O(1)

class SolutionV2(object):
    def minFlips(self, a, b, c):
        """
        :type a: int
        :type b: int
        :type c: int
        :rtype: int
        """
        def number_of_1_bits(n):
            result = 0
            while n:
                # 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
                n &= n-1
                result += 1
            return result

        return number_of_1_bits((a|b)^c) + number_of_1_bits(a&b&~c)

Solution = SolutionV1
