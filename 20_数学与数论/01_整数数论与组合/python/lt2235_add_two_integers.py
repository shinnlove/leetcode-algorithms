# LeetCode 2235 · 两整数相加 / Add Two Integers · Easy
# 配套笔记  ../LT_2235_数学与数论_两整数相加.md
# 手算样例 1（参数列表 → 参考结果）  [12,5] → 17
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #290
# https://leetcode.cn/problems/add-two-integers/
# 使用加法运算符、位运算（不使用加法运算符）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2235.Add%20Two%20Integers/README.md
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

# 解法 1 · 使用加法运算符
# 求两整数之和，取值范围只有 $[-100,100]$。直接使用语言提供的加法即可在常数时间得到结果，无需额外处理进位。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2235.Add%20Two%20Integers/README.md
class SolutionV1:
    def sum(self, num1: int, num2: int) -> int:
        return num1 + num2

# 解法 2 · 位运算（不使用加法运算符）
# 方法一依赖加法运算符。若不允许使用它，就要在比特上模拟竖式加法：异或给出无进位的和，与运算左移一位给出进位，反复直到进位为 $0$。 Python 整数无限长，需先与 `0xFFFFFFFF` 截成 $32$ 位再循环；若最高位为 $1$，再按补码还原成负数。时间与位数成正比。
# 时间复杂度 O(log M)，空间复杂度 O(1)。其中 M 为题目中数字的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2235.Add%20Two%20Integers/README.md
class SolutionV2:
    def sum(self, num1: int, num2: int) -> int:
        num1, num2 = num1 & 0xFFFFFFFF, num2 & 0xFFFFFFFF
        while num2:
            carry = ((num1 & num2) << 1) & 0xFFFFFFFF
            num1, num2 = num1 ^ num2, carry
        return num1 if num1 < 0x80000000 else ~(num1 ^ 0xFFFFFFFF)

Solution = SolutionV1
