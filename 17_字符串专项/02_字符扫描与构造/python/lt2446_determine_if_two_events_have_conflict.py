# LeetCode 2446 · 判断两个事件是否存在冲突 / Determine if Two Events Have Conflict · Easy
# 配套笔记  ../LT_2446_字符串专项_判断两个事件是否存在冲突.md
# 手算样例 1（参数列表 → 参考结果）  [["01:15","02:00"],["02:00","03:00"]] → true
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1920
# https://leetcode.cn/problems/determine-if-two-events-have-conflict/
# 字符串比较
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2446.Determine%20if%20Two%20Events%20Have%20Conflict/README.md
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

# 解法 1 · 字符串比较
# 时间格式 $HH:MM$ 可直接按字符串比较。两区间无交当且仅当其一完全在另一之左，即 $event1[0]>event2[1]$ 或 $event1[1]<event2[0]$。取反即为冲突。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2446.Determine%20if%20Two%20Events%20Have%20Conflict/README.md
class SolutionV1:
    def haveConflict(self, event1: list[str], event2: list[str]) -> bool:
        return not (event1[0] > event2[1] or event1[1] < event2[0])

Solution = SolutionV1
