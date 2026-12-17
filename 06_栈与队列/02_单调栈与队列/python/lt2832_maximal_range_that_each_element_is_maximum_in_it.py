# LeetCode 2832 · 每个元素为最大值的最大范围 / Maximal Range That Each Element Is Maximum in It · Medium
# 配套笔记  ../LT_2832_栈与队列_每个元素为最大值的最大范围.md
# 手算样例 1（参数列表 → 参考结果）  [[1,5,4,3,6]] → [1,4,2,1,5]
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #1722
# https://leetcode.cn/problems/maximal-range-that-each-element-is-maximum-in-it/
# 单调栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2832.Maximal%20Range%20That%20Each%20Element%20Is%20Maximum%20in%20It/README.md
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

# 解法 1 · 单调栈
# 每个位置作为区间最大值的最长范围，由左右第一个严格更大的元素决定。单调栈一次扫描即可得到两侧边界， $right[i]-left[i]-1$ 即为所求长度。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2832.Maximal%20Range%20That%20Each%20Element%20Is%20Maximum%20in%20It/README.md
class SolutionV1:
    def maximumLengthOfRanges(self, nums: list[int]) -> list[int]:
        n = len(nums)
        # 1. 样例 1 中的一步  n=5 → left=[-1,-1,-1,-1,-1]。
        left = [-1] * n
        right = [n] * n
        stk = []
        for i, x in enumerate(nums):
            # 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and nums[stk[-1]] <= x:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        for i in range(n - 1, -1, -1):
            while stk and nums[stk[-1]] <= nums[i]:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)
        return [r - l - 1 for l, r in zip(left, right)]

Solution = SolutionV1
