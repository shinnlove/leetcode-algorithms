# LeetCode 507 · 完美数 / Perfect Number · Easy
# 配套笔记  ../LT_0507_数学与数论_完美数.md
# 手算样例 1（参数列表 → 参考结果）  [28] → true
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #630
# https://leetcode.cn/problems/perfect-number/
# 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0507.Perfect%20Number/README.md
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

# 解法 1 · 枚举
# 完美数要求真因子之和等于自身。枚举 $1$ 到 $num-1$ 的因子在 $num ≤ 10^8$ 时过慢。 因子成对出现：若 $i$ 整除 $num$，则 $num/i$ 也是因子，枚举上界可收到 $\sqrt{num}$。 $1$ 的真因子之和为 $0$，需单独排除。累加全部真因子后与 $num$ 比较即可。
# 时间复杂度 O(√{n})，空间复杂度 O(1)。其中 n 为 num 的大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0507.Perfect%20Number/README.md
class SolutionV1:
    def checkPerfectNumber(self, num: int) -> bool:
        if num == 1:
            return False
        s, i = 1, 2
        while i <= num // i:
            if num % i == 0:
                # 1. 本轮对 s 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
                s += i
                if i != num // i:
                    # 2. 样例 1 中的一步  s=3, num=28, i=2 → s=17。
                    s += num // i
            i += 1
        return s == num

Solution = SolutionV1
