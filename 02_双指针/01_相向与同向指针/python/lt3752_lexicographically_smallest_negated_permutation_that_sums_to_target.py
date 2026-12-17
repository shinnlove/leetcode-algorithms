# LeetCode 3752 · 字典序最小和为目标值且绝对值是排列的数组 / Lexicographically Smallest Negated Permutation that Sums to Target · Medium
# 配套笔记  ../LT_3752_双指针_字典序最小和为目标值且绝对值是排列的数组.md
# 手算样例 1（参数列表 → 参考结果）  [3,0] → [-3,1,2]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1419
# https://leetcode.cn/problems/lexicographically-smallest-negated-permutation-that-sums-to-target/
# 从大到小确定负号
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-negated-permutation-that-sums-to-target.cpp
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

# 解法 1 · 从大到小确定负号
# 全取正数的和为 S。取负的数总和必须是 (S−target)/2。从 n 到 1 优先取能放入剩余和的最大数，最后按符号顺序输出。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-negated-permutation-that-sums-to-target.cpp
# Time:  O(n)
# Space: O(1)

# greedy, two pointers
class SolutionV1(object):
    def lexSmallestNegatedPerm(self, n, target):
        """
        :type n: int
        :type target: int
        :rtype: List[int]
        """
        def count(x):
            return (x+1)*x//2

        # 样例 1 中的一步  n=3 → total=6。
        total = count(n)
        if abs(target) > total or (target-total)%2:
            return []
        result = [0]*n
        left, right = 0, n-1
        for i in reversed(range(1, n+1)):
            if target-(-i) <= count(i-1):
                target -= -i
                result[left] = -i
                left += 1
            else:
                target -= i
                result[right] = i
                right -= 1
        return result

Solution = SolutionV1
