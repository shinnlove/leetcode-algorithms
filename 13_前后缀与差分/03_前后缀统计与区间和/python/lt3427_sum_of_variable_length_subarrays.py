# LeetCode 3427 · 变长子数组求和 / Sum of Variable Length Subarrays · Easy
# 配套笔记  ../LT_3427_前后缀与差分_变长子数组求和.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,1]] → 11
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1178
# https://leetcode.cn/problems/sum-of-variable-length-subarrays/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3427.Sum%20of%20Variable%20Length%20Subarrays/README.md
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

# 解法 1 · 前缀和
# 每个下标 $i$ 对应子数组 $nums[max(0,i-nums[i]):i]$，求这些子数组之和。 $n≤ 100$，即便朴素双重循环也可过。 每个询问都是一段前缀和之差。若每次现场累加，会重复访问同一前缀。 预处理 $s[i]=nums[0]+…+nums[i-1]$，则第 $i$ 段的和为 $s[i+1]-s[max(0,i-x)]$。全部相加即答案。
# 前缀或分组累计使每个元素只处理常数次。总时间 O(n)，数组型预处理 O(n) 空间，若滚动保存可更低。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3427.Sum%20of%20Variable%20Length%20Subarrays/README.md
class SolutionV1:
    def subarraySum(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[2,3,1] → s=[0,2,5,6]。
        s = list(accumulate(nums, initial=0))
        return sum(s[i + 1] - s[max(0, i - x)] for i, x in enumerate(nums))

Solution = SolutionV1



# 解法 2 · difference array
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-variable-length-subarrays.cpp
# Time:  O(n)
# Space: O(n)

# difference array
class SolutionV2(object):
    def subarraySum(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        diff = [0]*(len(nums)+1)
        for i, x in enumerate(nums):
            # diff 以 max(i-x, 0) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            diff[max(i-x, 0)] += 1
            diff[i+1] -= 1
        for i in range(len(nums)):
            diff[i+1] += diff[i]
        return sum(nums[i]*diff[i] for i in range(len(nums)))
