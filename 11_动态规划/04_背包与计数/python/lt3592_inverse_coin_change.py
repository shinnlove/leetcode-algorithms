# LeetCode 3592 · 硬币面值还原 / Inverse Coin Change · Medium
# 配套笔记  ../LT_3592_动态规划_硬币面值还原.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,0,2,0,3,0,4,0,5]] → [2,4,6]
# 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
# 11_动态规划 / 04_背包与计数 · 全局 #1265
# https://leetcode.cn/problems/inverse-coin-change/
# 完全背包反推面额、动态规划
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/inverse-coin-change.cpp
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

# 解法 1 · 完全背包反推面额
# 按面额从小到大扫描。当前组合数和题目给定值相差 1 时，唯一的新组合是面额本身；其余差值无法由该面额修正。
# 时间 O(n²)，Java 辅助 O(n)，C++/Python 可在输入上逆向消去面额。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/inverse-coin-change.cpp
# Time:  O(n^2)
# Space: O(1)

# dp
class SolutionV1(object):
    def findCoins(self, numWays):
        """
        :type numWays: List[int]
        :rtype: List[int]
        """
        result = []
        for i in range(1, len(numWays)+1):
            if numWays[i-1] == 1:
                # 样例 1 中的一步  i=2, result=[] → result=[2]。
                result.append(i)
                for j in reversed(range(i, len(numWays)+1)):
                    numWays[j-1] -= numWays[(j-i)-1] if (j-i)-1 >= 0 else 1
            if numWays[i-1]:
                return []
        return result

# 解法 2 · 动态规划
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/inverse-coin-change.cpp
class SolutionV2(object):
    def findCoins(self, numWays):
        """
        :type numWays: List[int]
        :rtype: List[int]
        """
        result = []
        dp = [0]*(len(numWays)+1)
        dp[0] = 1
        for i in range(1, len(numWays)+1):
            if numWays[i-1]-dp[i] == 1:
                result.append(i)
                for j in range(i, len(numWays)+1):
                    dp[j] += dp[j-i]
            if numWays[i-1]-dp[i]:
                return []
        return result

Solution = SolutionV1
