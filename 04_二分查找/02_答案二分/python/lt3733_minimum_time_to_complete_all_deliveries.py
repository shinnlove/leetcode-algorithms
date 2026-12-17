# LeetCode 3733 · 完成所有送货任务的最少时间 / Minimum Time to Complete All Deliveries · Medium
# 配套笔记  ../LT_3733_二分查找_完成所有送货任务的最少时间.md
# 手算样例 1（参数列表 → 参考结果）  [[3,1],[2,3]] → 5
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1360
# https://leetcode.cn/problems/minimum-time-to-complete-all-deliveries/
# 二分最短时间与最小公倍数
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-time-to-complete-all-deliveries.cpp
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

# 解法 1 · 二分最短时间与最小公倍数
# T 小时能由第 i 架无人机使用 T−⌊T/r[i]⌋ 小时。还要满足两台至少一台可用的总时段足以完成两个订单数之和。三个条件同时成立才可收缩右边界。
# 时间 O(logr + logd)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-time-to-complete-all-deliveries.cpp
# Time:  O(logr + logd)
# Space: O(1)

# binary search, number theory
class SolutionV1(object):
    def minimumTime(self, d, r):
        """
        :type d: List[int]
        :type r: List[int]
        :rtype: int
        """
        def gcd(a, b):
            while b:
                a, b = b, a%b
            return a

        def lcm(a, b):
            return a//gcd(a,b)*b

        def binary_search(left, right, check):
            while left <= right:
                # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                mid = left+(right-left)//2
                if check(mid):
                    right = mid-1
                else:
                    # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    left = mid+1
            return left
    
        def check(t):
            return t-t//r[0] >= d[0] and t-t//r[1] >= d[1] and t-t//l >= d[0]+d[1]

        # 3. 样例 1 中的一步  r[0]=2, r[1]=3 → l=6。
        l = lcm(r[0], r[1])
        return binary_search(sum(d), sum(d)*2, check)

Solution = SolutionV1
