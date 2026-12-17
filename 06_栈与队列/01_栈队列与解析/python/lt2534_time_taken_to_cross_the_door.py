# LeetCode 2534 · 通过门的时间 / Time Taken to Cross the Door · Hard
# 配套笔记  ../LT_2534_栈与队列_通过门的时间.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,1,2,4],[0,1,0,0,1]] → [0,3,1,2,4]
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #1281
# https://leetcode.cn/problems/time-taken-to-cross-the-door/
# 队列 + 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2534.Time%20Taken%20to%20Cross%20the%20Door/README.md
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

# 解法 1 · 队列 + 模拟
# 每秒门只让一人通过；两侧都有人时沿用上一秒的方向，空闲后默认先出。按到达时间模拟即可， $n≤ 10^5$ 时需避免每秒空转过久，但到达时间与 $n$ 同阶，逐秒处理仍是线性。 用两个队列分别收进入与离开的请求。时钟 $t$ 前进时把已到达者入队；两队皆非空则弹出门当前方向 $st$ 的队首，仅一队非空则改 $st$ 为该方向，皆空则把门重置为离开。每人的通过时刻写入答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示数组 arrival 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2534.Time%20Taken%20to%20Cross%20the%20Door/README.md
class SolutionV1:
    def timeTaken(self, arrival: list[int], state: list[int]) -> list[int]:
        q = [deque(), deque()]
        n = len(arrival)
        t = i = 0
        st = 1
        # 样例 1 中的一步  n=5 → ans=[0,0,0,0,0]。
        ans = [0] * n
        while i < n or q[0] or q[1]:
            while i < n and arrival[i] <= t:
                q[state[i]].append(i)
                i += 1
            if q[0] and q[1]:
                ans[q[st].popleft()] = t
            elif q[0] or q[1]:
                st = 0 if q[0] else 1
                ans[q[st].popleft()] = t
            else:
                st = 1
            t += 1
        return ans

Solution = SolutionV1



# 解法 2 · queue, 模拟
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/time-taken-to-cross-the-door.cpp
# Time:  O(n)
# Space: O(n)

import collections
import itertools


# queue, simulation
class SolutionV2(object):
    def timeTaken(self, arrival, state):
        """
        :type arrival: List[int]
        :type state: List[int]
        :rtype: List[int]
        """
        def go_until(t):
            while curr[0] <= t and any(q):
                if not q[direction[0]]:
                    direction[0] ^= 1
                result[q[direction[0]].popleft()] = curr[0]
                curr[0] += 1
    
        UNKNOWN, ENTERING, EXITING = range(-1, 1+1)
        result = [0]*len(arrival)
        curr, direction = [float("-inf")], [UNKNOWN]
        q = [collections.deque(), collections.deque()]
        for i, (a, s) in enumerate(zip(arrival, state)):
            go_until(a-1)
            q[s].append(i)
            if not (a <= curr[0]):
                curr, direction = [a], [EXITING]
        go_until(float("inf"))
        return result
