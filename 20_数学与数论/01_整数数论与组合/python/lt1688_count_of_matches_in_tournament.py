# LeetCode 1688 · 比赛中的配对次数 / Count of Matches in Tournament · Easy
# 配套笔记  ../LT_1688_数学与数论_比赛中的配对次数.md
# 手算样例 1（参数列表 → 参考结果）  [7] → 6
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1521
# https://leetcode.cn/problems/count-of-matches-in-tournament/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1688.Count%20of%20Matches%20in%20Tournament/README.md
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

# 解法 1 · 脑筋急转弯
# 每场比赛淘汰一支队伍，产生一名冠军需要淘汰 $n-1$ 支，因此比赛场数恒为 $n-1$，不必按奇偶模拟。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1688.Count%20of%20Matches%20in%20Tournament/README.md
class SolutionV1:
    def numberOfMatches(self, n: int) -> int:
        return n - 1

Solution = SolutionV1
