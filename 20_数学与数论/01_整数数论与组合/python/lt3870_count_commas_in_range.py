# LeetCode 3870 · 统计范围内的逗号 / Count Commas in Range · Easy
# 配套笔记  ../LT_3870_数学与数论_统计范围内的逗号.md
# 手算样例 1（参数列表 → 参考结果）  [1002] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #880
# https://leetcode.cn/problems/count-commas-in-range/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3870.Count%20Commas%20in%20Range/README.md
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
# 统计 $[1,n]$ 按千分位书写所用逗号数。 $n ≤ 10^5$，最多到六位数，每数至多一个逗号。 $1$ 到 $999$ 无逗号； $1000$ 到 $n$ 各恰一个。 因此答案为 $max(0,n-999)$。 常数时间，无需枚举。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3870.Count%20Commas%20in%20Range/README.md
class SolutionV1:
    def countCommas(self, n: int) -> int:
        return max(0, n - 999)

Solution = SolutionV1
