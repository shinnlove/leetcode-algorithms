# LeetCode 1689 · 十-二进制数的最少数目 / Partitioning Into Minimum Number Of Deci-Binary Numbers · Medium
# 配套笔记  ../LT_1689_贪心_十-二进制数的最少数目.md
# 手算样例 1（参数列表 → 参考结果）  ["32"] → 3
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1773
# https://leetcode.cn/problems/partitioning-into-minimum-number-of-deci-binary-numbers/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1689.Partitioning%20Into%20Minimum%20Number%20Of%20Deci-Binary%20Numbers/README.md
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
# 十进制二进制数每位只能是 $0$ 或 $1$，把它们相加得到 $n$ 时，某一位为 $d$ 至少需要 $d$ 个数在该位为 $1$。因此答案就是 $n$ 各位数字的最大值。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1689.Partitioning%20Into%20Minimum%20Number%20Of%20Deci-Binary%20Numbers/README.md
class SolutionV1:
    def minPartitions(self, n: str) -> int:
        return int(max(n))

Solution = SolutionV1
