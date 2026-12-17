# LeetCode 849 · 到最近的人的最大距离 / Maximize Distance to Closest Person · Medium
# 配套笔记  ../LT_0849_数组与哈希_到最近的人的最大距离.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,0,0,1,0,1]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1231
# https://leetcode.cn/problems/maximize-distance-to-closest-person/
# 一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0849.Maximize%20Distance%20to%20Closest%20Person/README.md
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
# 在空座位中选一个，最大化到最近有人座位的距离。端点空位的距离是到第一个/最后一个有人座位的距离，中间空段的最佳位置在段中点。 一次遍历记录首尾有人下标及相邻有人座位的最大间隔。答案取「最左空段、最右空段、中间间隔的一半」三者最大。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 seats 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0849.Maximize%20Distance%20to%20Closest%20Person/README.md
class SolutionV1:
    def maxDistToClosest(self, seats: list[int]) -> int:
        first = last = None
        d = 0
        for i, c in enumerate(seats):
            if c:
                if last is not None:
                    # 1. d 是滚动维护的历史最大值。新候选 i - last 不能改进时保留原值。
                    d = max(d, i - last)
                if first is None:
                    first = i
                # 2. 样例 1 中的一步  i=4 → last=4。
                last = i
        return max(first, len(seats) - last - 1, d // 2)

Solution = SolutionV1
