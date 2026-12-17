# LeetCode 2148 · 元素计数 / Count Elements With Strictly Smaller and Greater Elements  · Easy
# 配套笔记  ../LT_2148_排序与分治_元素计数.md
# 手算样例 1（参数列表 → 参考结果）  [[11,7,2,15]] → 2
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1753
# https://leetcode.cn/problems/count-elements-with-strictly-smaller-and-greater-elements/
# 求最小值和最大值
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2148.Count%20Elements%20With%20Strictly%20Smaller%20and%20Greater%20Elements/README.md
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

# 解法 1 · 求最小值和最大值
# 一个元素要同时存在严格更小与严格更大者，当且仅当它不是全局最小或最大。统计不等于两端极值的个数即可。 先求 $mi$、 $mx$，再数满足 $mi<x<mx$ 的元素。 两遍线性扫描，常数空间。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2148.Count%20Elements%20With%20Strictly%20Smaller%20and%20Greater%20Elements/README.md
class SolutionV1:
    def countElements(self, nums: list[int]) -> int:
        mi, mx = min(nums), max(nums)
        return sum(mi < x < mx for x in nums)

Solution = SolutionV1
