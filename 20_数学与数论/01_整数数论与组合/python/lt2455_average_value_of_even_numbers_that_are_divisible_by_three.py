# LeetCode 2455 · 可被三整除的偶数的平均值 / Average Value of Even Numbers That Are Divisible by Three · Easy
# 配套笔记  ../LT_2455_数学与数论_可被三整除的偶数的平均值.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,6,10,12,15]] → 9
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1766
# https://leetcode.cn/problems/average-value-of-even-numbers-that-are-divisible-by-three/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2455.Average%20Value%20of%20Even%20Numbers%20That%20Are%20Divisible%20by%20Three/README.md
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

# 解法 1 · 模拟
# $n ≤ 1000$，同时为偶数且整除 $3$ 即整除 $6$。累加这些数的和与个数，个数为 $0$ 则返回 $0$，否则整除平均。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2455.Average%20Value%20of%20Even%20Numbers%20That%20Are%20Divisible%20by%20Three/README.md
class SolutionV1:
    def averageValue(self, nums: list[int]) -> int:
        s = n = 0
        for x in nums:
            if x % 6 == 0:
                # 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                s += x
                n += 1
        return 0 if n == 0 else s // n

Solution = SolutionV1
