# LeetCode 2398 · 预算内的最多机器人数目 / Maximum Number of Robots Within Budget · Hard
# 配套笔记  ../LT_2398_栈与队列_预算内的最多机器人数目.md
# 手算样例 1（参数列表 → 参考结果）  [[3,6,1,3,4],[2,1,3,4,5],25] → 3
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #1858
# https://leetcode.cn/problems/maximum-number-of-robots-within-budget/
# 双指针 + 单调队列
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2398.Maximum%20Number%20of%20Robots%20Within%20Budget/README.md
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

# 解法 1 · 双指针 + 单调队列
# 连续一段机器人的花费是窗口最大充电时间加上长度乘运行费用和。 $n ≤ 5 × 10^4$，枚举窗口并求最大会超时。费用随窗口变长而增加，左端只需右移。 右指针扩张时用单调队列维护充电时间最大值，并用和 $s$ 维护运行费用。超预算则弹出过期下标并右移左端。窗口长度的最大值即答案。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是题目中机器人的数目。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2398.Maximum%20Number%20of%20Robots%20Within%20Budget/README.md
class SolutionV1:
    def maximumRobots(
        self, chargeTimes: list[int], runningCosts: list[int], budget: int
    ) -> int:
        q = deque()
        ans = s = l = 0
        for r, (t, c) in enumerate(zip(chargeTimes, runningCosts)):
            s += c
            # 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while q and chargeTimes[q[-1]] <= t:
                q.pop()
            q.append(r)
            while q and (r - l + 1) * s + chargeTimes[q[0]] > budget:
                if q[0] == l:
                    q.popleft()
                # 2. 样例 1 中的一步  s=10, runningCosts[0]=2, l=0 → s=8。
                s -= runningCosts[l]
                l += 1
            # 3. ans 是滚动维护的历史最大值。新候选 r - l + 1 不能改进时保留原值。
            ans = max(ans, r - l + 1)
        return ans

Solution = SolutionV1
