# LeetCode 2769 · 找出最大的可达成数字 / Find the Maximum Achievable Number · Easy
# 配套笔记  ../LT_2769_数学与数论_找出最大的可达成数字.md
# 手算样例 1（参数列表 → 参考结果）  [4,1] → 6
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1276
# https://leetcode.cn/problems/find-the-maximum-achievable-number/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2769.Find%20the%20Maximum%20Achievable%20Number/README.md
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

# 解法 1 · 数学
# 一次操作让 $x$ 与 $num$ 朝相反方向各走 $1$，最多 $t$ 次，求能与 $num$ 相等的最大 $x$。模拟逐步逼近没有必要。 每次操作把 $x-num$ 缩小 $2$，故最大可行的 $x$ 为 $num+2t$。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2769.Find%20the%20Maximum%20Achievable%20Number/README.md
class SolutionV1:
    def theMaximumAchievableX(self, num: int, t: int) -> int:
        return num + t * 2

Solution = SolutionV1
