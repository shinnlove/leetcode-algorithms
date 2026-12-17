# LeetCode 1780 · 判断一个数字是否可以表示成三的幂的和 / Check if Number is a Sum of Powers of Three · Medium
# 配套笔记  ../LT_1780_数学与数论_判断一个数字是否可以表示成三的幂的和.md
# 手算样例 1（参数列表 → 参考结果）  [12] → true
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1331
# https://leetcode.cn/problems/check-if-number-is-a-sum-of-powers-of-three/
# 数学分析
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1780.Check%20if%20Number%20is%20a%20Sum%20of%20Powers%20of%20Three/README.md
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

# 解法 1 · 数学分析
# 判断 $n$ 能否写成若干互异三的幂之和。这等价于三进制里每一位只能是 $0$ 或 $1$，不能出现 $2$。 反复取 $n\bmod 3$，若余数大于 $1$ 则失败，否则整除 $3$ 继续，直到 $n$ 变为 $0$。
# 时间复杂度 O(log_3 n)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1780.Check%20if%20Number%20is%20a%20Sum%20of%20Powers%20of%20Three/README.md
class SolutionV1:
    def checkPowersOfThree(self, n: int) -> bool:
        while n:
            if n % 3 > 1:
                return False
            # 样例 1 中的一步  n=12 → n=4。
            n //= 3
        return True

Solution = SolutionV1
