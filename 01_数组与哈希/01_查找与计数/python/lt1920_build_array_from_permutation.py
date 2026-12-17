# LeetCode 1920 · 基于排列构建数组 / Build Array from Permutation · Easy
# 配套笔记  ../LT_1920_数组与哈希_基于排列构建数组.md
# 手算样例 1（参数列表 → 参考结果）  [[0,2,1,5,3,4]] → [0,1,2,4,5,3]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #529
# https://leetcode.cn/problems/build-array-from-permutation/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1920.Build%20Array%20from%20Permutation/README.md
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
# $ans[i]=nums[nums[i]]$ 已由题面给出，且允许使用额外数组。直接按定义构造即可，不必原地编码。 一次遍历写下每个映射，时间为 $O(n)$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1920.Build%20Array%20from%20Permutation/README.md
class SolutionV1:
    def buildArray(self, nums: list[int]) -> list[int]:
        return [nums[num] for num in nums]

Solution = SolutionV1
