# LeetCode 3190 · 使所有元素都可以被 3 整除的最少操作数 / Find Minimum Operations to Make All Elements Divisible by Three · Easy
# 配套笔记  ../LT_3190_数学与数论_使所有元素都可以被_3_整除的最少操作数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1578
# https://leetcode.cn/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/
# 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3190.Find%20Minimum%20Operations%20to%20Make%20All%20Elements%20Divisible%20by%20Three/README.md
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

# 解法 1 · 计数
# 一次操作将一个数加一或减一。余 $1$ 减一、余 $2$ 加一都只需一步，余 $0$ 不必动。 没有跨元素的约束，答案即不能被 $3$ 整除的个数。 遍历计数 $x\bmod 3\neq 0$ 的元素。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3190.Find%20Minimum%20Operations%20to%20Make%20All%20Elements%20Divisible%20by%20Three/README.md
class SolutionV1:
    def minimumOperations(self, nums: list[int]) -> int:
        return sum(x % 3 != 0 for x in nums)

Solution = SolutionV1
