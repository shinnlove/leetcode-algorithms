# LeetCode 709 · 转换成小写字母 / To Lower Case · Easy
# 配套笔记  ../LT_0709_字符串专项_转换成小写字母.md
# 手算样例 1（参数列表 → 参考结果）  ["Hello"] → "hello"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1232
# https://leetcode.cn/problems/to-lower-case/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0709.To%20Lower%20Case/README.md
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
# 将字符串中的大写字母改为小写，长度不超过 $100$。直接调用库函数即可，也可以按 ASCII 自行转换。 大写与对应小写恰好相差 $32$，在二进制上等价于把第 $5$ 位置 $1$。对大写字母做按位或 $32$ 便得到小写，其余字符保持不变。 遍历每个字符，若为大写则 $ord(c)\,|\,32$，再拼回字符串。时间 $O(n)$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0709.To%20Lower%20Case/README.md
class SolutionV1:
    def toLowerCase(self, s: str) -> str:
        return "".join([chr(ord(c) | 32) if c.isupper() else c for c in s])

Solution = SolutionV1



# 解法 2 · 字符编码表实现
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/to-lower-case.cpp
# Time:  O(n)
# Space: O(1)

class SolutionV2(object):
    def toLowerCase(self, str):
        """
        :type str: str
        :rtype: str
        """
        return "".join([chr(ord('a')+ord(c)-ord('A')) 
                        if 'A' <= c <= 'Z' else c for c in str])

