# LeetCode 1736 · 替换隐藏数字得到的最晚时间 / Latest Time by Replacing Hidden Digits · Easy
# 配套笔记  ../LT_1736_贪心_替换隐藏数字得到的最晚时间.md
# 手算样例 1（参数列表 → 参考结果）  ["2?:?0"] → "23:50"
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1889
# https://leetcode.cn/problems/latest-time-by-replacing-hidden-digits/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1736.Latest%20Time%20by%20Replacing%20Hidden%20Digits/README.md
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

# 解法 1 · 贪心
# 合法时刻为 $00$:$00$ 到 $23$:$59$，要把 $?$ 换成数字使时刻尽量晚。各位约束局部，从左到右贪心取最大可行数字即可。 小时十位依赖个位是否已是 $4$– $9$；小时个位依赖十位是否为 $2$；分钟两位分别最大为 $5$ 与 $9$。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1736.Latest%20Time%20by%20Replacing%20Hidden%20Digits/README.md
class SolutionV1:
    def maximumTime(self, time: str) -> str:
        # 样例 1 中的一步  time="2?:?0" → t=["2","?",":","?","0"]。
        t = list(time)
        if t[0] == '?':
            t[0] = '1' if '4' <= t[1] <= '9' else '2'
        if t[1] == '?':
            t[1] = '3' if t[0] == '2' else '9'
        if t[3] == '?':
            t[3] = '5'
        if t[4] == '?':
            t[4] = '9'
        return ''.join(t)

Solution = SolutionV1
