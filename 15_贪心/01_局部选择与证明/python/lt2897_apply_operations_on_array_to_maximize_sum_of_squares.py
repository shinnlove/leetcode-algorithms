# LeetCode 2897 · 对数组执行操作使平方和最大 / Apply Operations on Array to Maximize Sum of Squares · Hard
# 配套笔记  ../LT_2897_贪心_对数组执行操作使平方和最大.md
# 手算样例 1（参数列表 → 参考结果）  [[2,6,5,8],2] → 261
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1649
# https://leetcode.cn/problems/apply-operations-on-array-to-maximize-sum-of-squares/
# 位运算 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2897.Apply%20Operations%20on%20Array%20to%20Maximize%20Sum%20of%20Squares/README.md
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

# 解法 1 · 位运算 + 贪心
# 一次操作可把某个 $1$ 从一数移到另一数的同一比特上，平方和在 $1$ 尽量集中时更大。按位统计 $1$ 的个数后，贪心构造 $k$ 个能凑出的最大数（每位能取则取），再累加它们的平方。
# 时间复杂度 O(n log M)，空间复杂度 O(log M)。其中 M 是数组中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2897.Apply%20Operations%20on%20Array%20to%20Maximize%20Sum%20of%20Squares/README.md
class SolutionV1:
    def maxSum(self, nums: list[int], k: int) -> int:
        mod = 10**9 + 7
        cnt = [0] * 31
        for x in nums:
            for i in range(31):
                if x >> i & 1:
                    # 1. cnt 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[i] += 1
        ans = 0
        for _ in range(k):
            x = 0
            for i in range(31):
                if cnt[i]:
                    x |= 1 << i
                    # 2. cnt 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    cnt[i] -= 1
            ans = (ans + x * x) % mod
        return ans

Solution = SolutionV1
