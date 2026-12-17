# LeetCode 1431 · 拥有最多糖果的孩子 / Kids With the Greatest Number of Candies · Easy
# 配套笔记  ../LT_1431_数组与哈希_拥有最多糖果的孩子.md
# 预先取全局最大值再逐项比较。
# 手算样例 1（参数列表 → 参考结果）  [[2,3,5,1,3],3] → [true,true,true,false,true]
# 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
# 01_数组与哈希 / 02_数组原地处理 · 全局 #162
# https://leetcode.cn/problems/kids-with-the-greatest-number-of-candies/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1431.Kids%20With%20the%20Greatest%20Number%20of%20Candies/README.md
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

# 解法 1 · 与全局最大值比较
# $n≤ 100$，先求出当前最大值 $mx$，再判断每个孩子加上额外糖果后是否不小于 $mx$。不必模拟真正分配。
# 时间 O(n)，辅助 O(1)，返回的 n 个布尔值占 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1431.Kids%20With%20the%20Greatest%20Number%20of%20Candies/README.md
class SolutionV1:
    def kidsWithCandies(self, candies: list[int], extraCandies: int) -> list[bool]:
        # 样例 1 中的一步  candies=[2,3,5,1,3] → mx=5。
        mx = max(candies)
        return [candy + extraCandies >= mx for candy in candies]

Solution = SolutionV1
