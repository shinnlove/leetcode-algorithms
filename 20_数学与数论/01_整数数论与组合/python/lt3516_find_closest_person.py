# LeetCode 3516 · 找到最近的人 / Find Closest Person · Easy
# 配套笔记  ../LT_3516_数学与数论_找到最近的人.md
# 手算样例 1（参数列表 → 参考结果）  [2,7,4] → 1
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1175
# https://leetcode.cn/problems/find-closest-person/
# 数学
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3516.Find%20Closest%20Person/README.md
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
# 三人在数轴上以相同速度移动，先到达 $z$ 的人由距离决定。比较 $|x-z|$ 与 $|y-z|$ 即可区分先到、同时或第二人先到。 无需模拟时间轴，常数时间给出 $0$、 $1$ 或 $2$。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3516.Find%20Closest%20Person/README.md
class SolutionV1:
    def findClosest(self, x: int, y: int, z: int) -> int:
        # 样例 1 中的一步  x=2, z=4 → a=2。
        a = abs(x - z)
        b = abs(y - z)
        return 0 if a == b else (1 if a < b else 2)

Solution = SolutionV1
