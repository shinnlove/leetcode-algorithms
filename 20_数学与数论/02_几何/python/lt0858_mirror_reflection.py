# LeetCode 858 · 镜面反射 / Mirror Reflection · Medium
# 配套笔记  ../LT_0858_数学与数论_镜面反射.md
# 手算样例 1（参数列表 → 参考结果）  [2,1] → 2
# 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
# 20_数学与数论 / 02_几何 · 全局 #1772
# https://leetcode.cn/problems/mirror-reflection/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0858.Mirror%20Reflection/README.md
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
# 光线在正方形房间内反射，可展成网格上的直线，首次碰到的受体对应「横向奇数/偶数个房间、纵向奇数/偶数个房间」。 约去 $p,q$ 的最大公因数后看二者奇偶：同奇则受体 $1$，横奇纵偶为 $0$，横偶纵奇为 $2$。
# 时间复杂度 O(log p)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0858.Mirror%20Reflection/README.md
class SolutionV1:
    def mirrorReflection(self, p: int, q: int) -> int:
        # 样例 1 中的一步  p=2, q=1 → g=1。
        g = gcd(p, q)
        p = (p // g) % 2
        q = (q // g) % 2
        if p == 1 and q == 1:
            return 1
        return 0 if p == 1 else 2

Solution = SolutionV1
