# LeetCode 190 · 颠倒二进制位 / Reverse Bits · Easy
# 配套笔记  ../LT_0190_位运算_颠倒二进制位.md
# 固定处理三十二位，右移需注意符号扩展。
# 手算样例 1（参数列表 → 参考结果）  [43261596] → 964176192
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #185
# https://leetcode.cn/problems/reverse-bits/
# 位运算、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0190.Reverse%20Bits/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-bits.md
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
# 把 $32$ 位无符号整数的比特左右对调。可以按位取出再放到对称位置。从低到高扫 $32$ 次：取出 $n$ 的最低位，写入答案的 $31-i$ 位，然后 $n$ 右移。位数固定，时间常数。 我们可以从低位到高位，逐个取出 $n$ 的每一位，然后将其放到 $ans$ 的对应位置上。 比如，对于第 $i$ 位，我们可以通过 $(n \& 1) \ll (31 - i)$ 来取出 $n$ 的第 $i$ 位，并将其放到 $ans$ 的第 $31 - i$ 位上，然后将 $n$ 右移一位。
# 时间复杂度 O(log n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0190.Reverse%20Bits/README.md
class SolutionV1:
    def reverseBits(self, n: int) -> int:
        ans = 0
        for i in range(32):
            ans |= (n & 1) << (31 - i)
            # 样例 1 中的一步  n=43261596 → n=21630798。
            n >>= 1
        return ans

# 解法 2 · 枚举所有候选
# We are given a 32-bit unsigned integer, and we need to reverse its bits. The most straightforward way to think about this problem is: - Read the bits of the number from right to left - Build a new number by placing those bits from left to right In simpler terms: - Extract each bit one by one - Reverse their order - Reconstruct the number from the reversed bits This brute force approach closely follows how humans would solve…
# 时间: O(1) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-bits.md
class SolutionV2:
    def reverseBits(self, n: int) -> int:
        binary = ""
        for i in range(32):
            # 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
            if n & (1 << i):
                binary += "1"
            else:
                binary += "0"

        res = 0
        for i, bit in enumerate(binary[::-1]):
            if bit == "1":
                res |= (1 << i)

        return res

Solution = SolutionV1
