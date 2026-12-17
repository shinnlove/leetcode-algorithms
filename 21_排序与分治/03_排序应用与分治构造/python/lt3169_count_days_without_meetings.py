# LeetCode 3169 · 无需开会的工作日 / Count Days Without Meetings · Medium
# 配套笔记  ../LT_3169_排序与分治_无需开会的工作日.md
# 手算样例 1（参数列表 → 参考结果）  [10,[[5,7],[1,3],[9,10]]] → 2
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1370
# https://leetcode.cn/problems/count-days-without-meetings/
# 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3169.Count%20Days%20Without%20Meetings/README.md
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

# 解法 1 · 排序
# 统计 $[1,days]$ 中未被任何会议覆盖的天数。会议可重叠，逐日标记在 $days$ 很大时不可行。 按开始时间排序后合并区间，相邻间隙即为空闲。维护已覆盖的最右端 $last$。 若 $last<st$ 则加上 $st-last-1$ 天空，并更新 $last=max(last,ed)$。最后补上 $days-last$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为会议的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3169.Count%20Days%20Without%20Meetings/README.md
class SolutionV1:
    def countDays(self, days: int, meetings: list[list[int]]) -> int:
        # 1. 直接重排 meetings 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        meetings.sort()
        ans = last = 0
        for st, ed in meetings:
            if last < st:
                # 2. 本轮对 ans 的贡献是 st - last - 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += st - last - 1
            last = max(last, ed)
        # 3. 本轮对 ans 的贡献是 days - last。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += days - last
        return ans

Solution = SolutionV1
