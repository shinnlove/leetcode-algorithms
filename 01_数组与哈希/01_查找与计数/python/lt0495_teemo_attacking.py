# LeetCode 495 · 提莫攻击 / Teemo Attacking · Easy
# 配套笔记  ../LT_0495_数组与哈希_提莫攻击.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4],2] → 4
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1499
# https://leetcode.cn/problems/teemo-attacking/
# 一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0495.Teemo%20Attacking/README.md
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

# 解法 1 · 一次遍历
# 每次攻击刷新中毒，持续时间 $duration$，重叠只算一次。模拟每个时刻过慢。 最后一次攻击一定贡献完整 $duration$。相邻两次间隔若小于 $duration$，前一次只贡献间隔，否则贡献完整时长。 按相邻差取 $min(duration,b-a)$，一次遍历覆盖所有重叠。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 timeSeries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0495.Teemo%20Attacking/README.md
class SolutionV1:
    def findPoisonedDuration(self, timeSeries: list[int], duration: int) -> int:
        # 样例 1 中的一步  duration=2 → ans=2。
        ans = duration
        for a, b in pairwise(timeSeries):
            ans += min(duration, b - a)
        return ans

Solution = SolutionV1
