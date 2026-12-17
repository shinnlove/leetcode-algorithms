# LeetCode 2429 · 最小异或 / Minimize XOR · Medium
# 配套笔记  ../LT_2429_贪心_最小异或.md
# 手算样例 1（参数列表 → 参考结果）  [3,5] → 3
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1558
# https://leetcode.cn/problems/minimize-xor/
# 贪心 + 位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2429.Minimize%20XOR/README.md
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

# 解法 1 · 贪心 + 位运算
# $x$ 的置位数必须等于 $num2$，并与 $num1$ 的异或尽量小，即尽量让 $x$ 在高位上对齐 $num1$ 的 $1$。置位数至多 $31$，可按位贪心。 先从高到低占用 $num1$ 已有的 $1$；若名额仍剩，再从低到高填 $num1$ 为 $0$ 的位，以免抬高异或结果。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为 num1 和 num2 的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2429.Minimize%20XOR/README.md
class SolutionV1:
    def minimizeXor(self, num1: int, num2: int) -> int:
        # 样例 1 中的一步  num2=5 → cnt=2。
        cnt = num2.bit_count()
        x = 0
        for i in range(30, -1, -1):
            if num1 >> i & 1 and cnt:
                x |= 1 << i
                cnt -= 1
        for i in range(30):
            if num1 >> i & 1 ^ 1 and cnt:
                x |= 1 << i
                cnt -= 1
        return x

Solution = SolutionV1



# 解法 2 · 位运算, 贪心
# 时间 O(logn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimize-xor.cpp
# Time:  O(logn)
# Space: O(1)

# bit manipulation, greedy
class SolutionV2(object):
    def minimizeXor(self, num1, num2):
        """
        :type num1: int
        :type num2: int
        :rtype: int
        """
        def popcount(x):
            return bin(x)[2:].count('1')
        
        cnt1, cnt2 = popcount(num1), popcount(num2)
        result = num1
        cnt = abs(cnt1-cnt2)
        expect = 1 if cnt1 >= cnt2 else 0
        i = 0
        while cnt:
            if ((num1>>i)&1) == expect:
                cnt -= 1
                result ^= 1<<i
            i += 1
        return result
