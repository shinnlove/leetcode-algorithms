# LeetCode 2749 · 得到整数零需要执行的最少操作数 / Minimum Operations to Make the Integer Zero · Medium
# 配套笔记  ../LT_2749_位运算_得到整数零需要执行的最少操作数.md
# 手算样例 1（参数列表 → 参考结果）  [3,-2] → 3
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1087
# https://leetcode.cn/problems/minimum-operations-to-make-the-integer-zero/
# 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2749.Minimum%20Operations%20to%20Make%20the%20Integer%20Zero/README.md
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
# 每次从 $num1$ 减去 $2^i+num2$，求最少次数使结果为 $0$。 $i$ 的范围大，搜索减数序列不可行。 若恰做 $k$ 次，则 $x=num1-k· num2$ 必须能写成 $k$ 个二的幂之和，即 $x≥ k$ 且 $x$ 的二进制中 $1$ 的个数不超过 $k$。 $k$ 从 $1$ 递增，一旦 $x<0$ 即可停止。
# 时间复杂度 O(log x)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2749.Minimum%20Operations%20to%20Make%20the%20Integer%20Zero/README.md
class SolutionV1:
    def makeTheIntegerZero(self, num1: int, num2: int) -> int:
        for k in count(1):
            x = num1 - k * num2
            # 边界自测  令 x 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if x < 0:
                break
            if x.bit_count() <= k <= x:
                return k
        return -1

Solution = SolutionV1



# 解法 2 · 数学, linear search, bit manipulations
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-operations-to-make-the-integer-zero.cpp
# Time:  O(1)
# Space: O(1)

# math, linear search, bit manipulations
class SolutionV2(object):
    def makeTheIntegerZero(self, num1, num2):
        """
        :type num1: int
        :type num2: int
        :rtype: int
        """
        def popcount(x):
            result = 0
            while x:
                x &= (x-1)
                result += 1
            return result

        for i in range(1, 60+1):
            if num1-i*num2 < 0:
                break
            if popcount(num1-i*num2) <= i <= num1-i*num2:
                return i
        return -1
