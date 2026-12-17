# LeetCode 2289 · 使数组按非递减顺序排列 / Steps to Make Array Non-decreasing · Medium
# 08_链表 / 03_删除复制与其他重连 · 全局 #1663
# https://leetcode.cn/problems/steps-to-make-array-non-decreasing/
# 单调栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2289.Steps%20to%20Make%20Array%20Non-decreasing/README.md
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
# 每一轮同时删掉所有「左边相邻且严格更大」的元素，问多少轮后数组非递减。 $n ≤ 10^5$，不能真的一轮轮模拟。一个元素被删掉的时刻，取决于它右边连续上升段被左侧更大值「吃掉」需要的步数。 从右往左维护单调栈：栈中是尚未被当前值消灭的下标。弹出时， $dp[i] = max(dp[i]+1, dp[stk.top])$，表示 $i$ 要多一轮才能轮到更远的那个。答案是 $dp$ 的最大值。
# 每个元素至多入栈和出栈各一次。时间 O(n)，辅助 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2289.Steps%20to%20Make%20Array%20Non-decreasing/README.md
class SolutionV1:
    def totalSteps(self, nums: list[int]) -> int:
        stk = []
        ans, n = 0, len(nums)
        dp = [0] * n
        for i in range(n - 1, -1, -1):
            while stk and nums[i] > nums[stk[-1]]:
                # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[i] = max(dp[i] + 1, dp[stk.pop()])
            stk.append(i)
        return max(dp)

Solution = SolutionV1
