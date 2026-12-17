# LeetCode 2910 · 合法分组的最少组数 / Minimum Number of Groups to Create a Valid Assignment · Medium
# 配套笔记  ../LT_2910_数组与哈希_合法分组的最少组数.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,3,2,3]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1669
# https://leetcode.cn/problems/minimum-number-of-groups-to-create-a-valid-assignment/
# 哈希表 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2910.Minimum%20Number%20of%20Groups%20to%20Create%20a%20Valid%20Assignment/README.md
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

# 解法 1 · 哈希表 + 枚举
# 同值必须分到若干组，且任意两组大小相差不超过 $1$，故全局组大小只能是某 $k$ 或 $k+1$。组数最少时 $k$ 应尽可能大，其上界不超过最小频次。 从 $min(cnt.values())$ 递减枚举 $k$。对频次 $v$，若 $⌊ v/k ⌋ < v \bmod k$，则无法拆成若干个 $k$ 或 $k+1$；否则最少组数为 $⌈ v/(k+1) ⌉$。第一个完全可行的 $k$ 即为最优。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2910.Minimum%20Number%20of%20Groups%20to%20Create%20a%20Valid%20Assignment/README.md
class SolutionV1:
    def minGroupsForValidAssignment(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[3,2,3,2,3] → cnt={3:3,2:2}。
        cnt = Counter(nums)
        for k in range(min(cnt.values()), 0, -1):
            ans = 0
            for v in cnt.values():
                if v // k < v % k:
                    ans = 0
                    break
                ans += (v + k) // (k + 1)
            if ans:
                return ans

Solution = SolutionV1



# 解法 2 · linear search, 贪心, 数学
# 时间 O(min(cnt.values()) * n/min(cnt.values())) = O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-groups-to-create-a-valid-assignment.cpp
# Time:  O(min(cnt.values()) * n/min(cnt.values())) = O(n)
# Space: O(n)

import collections


# linear search, greedy, math
class SolutionV2(object):
    def minGroupsForValidAssignment(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        INF = float("inf")

        def ceil_divide(a, b):
            return (a+b-1)//b
    
        def count(x):
            result = 0
            for c in cnt.values():
                if c%x > c//x:
                    return INF
                result += ceil_divide(c, x+1)
            return result

        cnt = collections.Counter(nums)
        for i in reversed(range(1, min(cnt.values())+1)):
            c = count(i)
            if c != INF:
                return c
        return 0
