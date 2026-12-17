# LeetCode 3688 · 偶数的按位或运算 / Bitwise OR of Even Numbers in an Array · Easy
# 配套笔记  ../LT_3688_位运算_偶数的按位或运算.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6]] → 6
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1902
# https://leetcode.cn/problems/bitwise-or-of-even-numbers-in-an-array/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3688.Bitwise%20OR%20of%20Even%20Numbers%20in%20an%20Array/README.md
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
# 只对偶数做按位或。没有偶数时答案为 $0$，与或的单位元一致。 过滤偶数后 $reduce$ 求或，初值 $0$。 $n≤ 100$，一次遍历。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3688.Bitwise%20OR%20of%20Even%20Numbers%20in%20an%20Array/README.md
class SolutionV1:
    def evenNumberBitwiseORs(self, nums: list[int]) -> int:
        return reduce(or_, (x for x in nums if x % 2 == 0), 0)

Solution = SolutionV1
