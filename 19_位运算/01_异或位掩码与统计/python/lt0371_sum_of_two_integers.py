# LeetCode 371 · 两整数之和 / Sum of Two Integers · Medium
# 配套笔记  ../LT_0371_位运算_两整数之和.md
# 手算样例 1（参数列表 → 参考结果）  [1,2] → 3
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #512
# https://leetcode.cn/problems/sum-of-two-integers/
# 位运算、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0371.Sum%20of%20Two%20Integers/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-two-integers.md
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
# 不用加减号求两整数之和。按位：无进位和为异或，进位为与再左移。重复直到进位为零。 Python 整数无限长，先与 `0xFFFFFFFF` 截到 $32$ 位；循环中同样掩码。结果若符号位为 $1$ 则按补码还原为负。 两数字的二进制形式 a,b ，求和 s = a + b ，a(i)、b(i) 分别表示 a、b 的第 i 个二进制位。一共有 4 种情况： | a(i) | b(i) | 不进位的和 | 进位 | | ---- | ---- | ---------- | ---- | | 0 | 0 | 0 | 0 | | 0 | 1 | 1 | 0 | | 1 | 0 | 1 | 0 | | 1 | 1 | 0 | 1 | 观察可以发现，“不进位的和”与“异或运算”有相同规律，而进位则与“与”运算规律相同，并且需要左移一位。
# 时间复杂度 O(log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0371.Sum%20of%20Two%20Integers/README.md
class SolutionV1:
    def getSum(self, a: int, b: int) -> int:
        a, b = a & 0xFFFFFFFF, b & 0xFFFFFFFF
        while b:
            carry = ((a & b) << 1) & 0xFFFFFFFF
            a, b = a ^ b, carry
        return a if a < 0x80000000 else ~(a ^ 0xFFFFFFFF)

# 解法 2 · 枚举所有候选
# The goal is to compute the sum of two integers. In the brute force approach, we rely directly on the language’s built-in arithmetic addition operator. This is the most straightforward and intuitive solution because: - Addition is a fundamental operation supported natively by all programming languages - The language runtime already handles all edge cases such as: - negative numbers - carry propagation - integer representatio…
# 时间: O(1) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-two-integers.md
class SolutionV2:
    def getSum(self, a: int, b: int) -> int:
        return a + b

Solution = SolutionV1



# 解法 3 · 位运算 (优化)
# We need to add two integers without using `+` or `-`. Binary addition can be built from two operations: 1. Sum without `carry` - `a XOR b` gives the bit-by-bit sum ignoring `carry` (because `1 XOR 1 = 0`, which matches sum without `carry`) 2. `Carry` information - `a AND b` tells us where both bits are `1`, which creates a `carry` - shifting left by 1 (`<< 1`) moves that `carry` to the next higher bit So we can repeatedly: …
# 时间: O(1) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-two-integers.md
class SolutionV3:
    def getSum(self, a: int, b: int) -> int:
        mask = 0xFFFFFFFF
        max_int = 0x7FFFFFFF

        while b != 0:
            carry = (a & b) << 1
            a = (a ^ b) & mask
            b = carry & mask

        return a if a <= max_int else ~(a ^ mask)
