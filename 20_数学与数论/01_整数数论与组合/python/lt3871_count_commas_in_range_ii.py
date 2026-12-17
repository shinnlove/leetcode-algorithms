# LeetCode 3871 · 统计范围内的逗号 II / Count Commas in Range II · Medium
# 配套笔记  ../LT_3871_数学与数论_统计范围内的逗号_II.md
# 手算样例 1（参数列表 → 参考结果）  [1002] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #960
# https://leetcode.cn/problems/count-commas-in-range-ii/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3871.Count%20Commas%20in%20Range%20II/README.md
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
# 同样统计千分位逗号，但 $n ≤ 10^{15}$，一个数可能有多个逗号。 每跨过一个 $10^{3t}$ 的门槛，其后每个数都多一个逗号。 从 $x=1000$ 起每次乘 $1000$，累加 $n-x+1$，直到 $x>n$。 迭代次数为 $O(log_{1000} n)$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3871.Count%20Commas%20in%20Range%20II/README.md
class SolutionV1:
    def countCommas(self, n: int) -> int:
        ans = 0
        x = 1000
        while x <= n:
            # 本轮对 ans 的贡献是 n - x + 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += n - x + 1
            x *= 1000
        return ans

Solution = SolutionV1
