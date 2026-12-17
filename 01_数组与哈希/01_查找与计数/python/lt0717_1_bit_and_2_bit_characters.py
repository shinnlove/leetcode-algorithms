# LeetCode 717 · 1 比特与 2 比特字符 / 1-bit and 2-bit Characters · Easy
# 配套笔记  ../LT_0717_数组与哈希_1_比特与_2_比特字符.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,0]] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1584
# https://leetcode.cn/problems/1-bit-and-2-bit-characters/
# 直接遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0717.1-bit%20and%202-bit%20Characters/README.md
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

# 解法 1 · 直接遍历
# 编码只含 $0$ 与 $10$、 $11$，问最后一位是否单独构成一个一比特字符。数组长度有限，从左到右按规则解码即可，无需回溯。 解码无歧义：遇到 $0$ 必是一比特，遇到 $1$ 必吞下后一位。因此只需模拟到倒数第二位之前，看停下来的位置是否恰好是最后一位。 下标 $i$ 每次增加 $bits[i]+1$，循环条件为 $i<n-1$。结束后 $i=n-1$ 当且仅当最后一位是单独的 $0$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 bits 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0717.1-bit%20and%202-bit%20Characters/README.md
class SolutionV1:
    def isOneBitCharacter(self, bits: list[int]) -> bool:
        i, n = 0, len(bits)
        while i < n - 1:
            # 样例 2 中的一步  i=0, bits[0]=1 → i=2。
            i += bits[i] + 1
        return i == n - 1

Solution = SolutionV1
