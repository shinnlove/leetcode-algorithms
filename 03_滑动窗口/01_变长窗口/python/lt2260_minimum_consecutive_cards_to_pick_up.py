# LeetCode 2260 · 必须拿起的最小连续卡牌数 / Minimum Consecutive Cards to Pick Up · Medium
# 配套笔记  ../LT_2260_滑动窗口_必须拿起的最小连续卡牌数.md
# 手算样例 1（参数列表 → 参考结果）  [[3,4,2,3,4,7]] → 4
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1741
# https://leetcode.cn/problems/minimum-consecutive-cards-to-pick-up/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2260.Minimum%20Consecutive%20Cards%20to%20Pick%20Up/README.md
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

# 解法 1 · 哈希表
# 要拿起至少两张相同点数的连续段，长度尽量短。 $n ≤ 10^5$，枚举左右端再检查是否有重复过慢。最短段一定以某次「同一点数的相邻两次出现」为两端。 哈希表记下每个点数上次出现的下标，再次遇到时用 $i-last[x]+1$ 更新最短长度。没有重复则返回 $-1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2260.Minimum%20Consecutive%20Cards%20to%20Pick%20Up/README.md
class SolutionV1:
    def minimumCardPickup(self, cards: list[int]) -> int:
        last = {}
        ans = inf
        for i, x in enumerate(cards):
            if x in last:
                # ans 是滚动维护的历史最小值。新候选 i - last[x] + 1 不能改进时保留原值。
                ans = min(ans, i - last[x] + 1)
            last[x] = i
        return -1 if ans == inf else ans

Solution = SolutionV1
