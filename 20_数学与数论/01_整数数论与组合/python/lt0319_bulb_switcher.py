# LeetCode 319 · 灯泡开关 / Bulb Switcher · Medium
# 配套笔记  ../LT_0319_数学与数论_灯泡开关.md
# 只有完全平方数有奇数个因子。
# 手算样例 1（参数列表 → 参考结果）  [3] → 1
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #433
# https://leetcode.cn/problems/bulb-switcher/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0319.Bulb%20Switcher/README.md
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
# 第 $i$ 盏灯被操作的次数等于 $i$ 的因子个数；奇数次则最终亮着。模拟 $n$ 轮开关为 $O(n log n)$，而 $n$ 可达 $10^9$。 因子成对出现，仅完全平方数有奇数个因子。 $1\ldots n$ 中平方数的个数为 $⌊\sqrt{n}⌋$，直接返回该值。 我们不妨将 $n$ 个灯泡编号为 $1, 2, 3, …, n$，那么对于第 $i$ 个灯泡，它会在第 $d$ 轮被操作，当且仅当 $d$ 是 $i$ 的因子。 对于一个数 $i$，它的因子个数是有限的，且因子个数为奇数时，最后的状态是开启的，否则是关闭的。 因此，我们只需要找到 $1$ 到 $n$ 中因子个数为奇数的数的个数即可。 对于一个数 $i$，如果它有因子 $d$，那么它一定有因子 $i/d$，因此因子个数为奇数的数一定是平方数。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0319.Bulb%20Switcher/README.md
class SolutionV1:
    def bulbSwitch(self, n: int) -> int:
        return int(sqrt(n))

Solution = SolutionV1
