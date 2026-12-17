# LeetCode 3046 · 分割数组 / Split the Array · Easy
# 配套笔记  ../LT_3046_数组与哈希_分割数组.md
# 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,3,4]] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1307
# https://leetcode.cn/problems/split-the-array/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3046.Split%20the%20Array/README.md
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

# 解法 1 · 计数
# 把数组分成两个等长子集，各自元素互异。 $n ≤ 100$。 每个值最多出现两次，才能分别放进两个子集；出现三次则必在某一侧重复。 因此只需看最大频次是否小于 $3$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3046.Split%20the%20Array/README.md
class SolutionV1:
    def isPossibleToSplit(self, nums: list[int]) -> bool:
        return max(Counter(nums).values()) < 3

Solution = SolutionV1
