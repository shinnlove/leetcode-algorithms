# LeetCode 1929 · 数组串联 / Concatenation of Array · Easy
# 配套笔记  ../LT_1929_数组与哈希_数组串联.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,1]] → [1,2,1,1,2,1]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #350
# https://leetcode.cn/problems/concatenation-of-array/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1929.Concatenation%20of%20Array/README.md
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
# 答案定义为原数组首尾相接。直接拼接两份 $nums$ 即满足下标映射，无需逐格赋值循环。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1929.Concatenation%20of%20Array/README.md
class SolutionV1:
    def getConcatenation(self, nums: list[int]) -> list[int]:
        return nums + nums

Solution = SolutionV1
