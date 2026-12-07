# LeetCode 1052 · 爱生气的书店老板 / Grumpy Bookstore Owner · Medium
# 03_滑动窗口 / 01_变长窗口 · 全局 #1034
# https://leetcode.cn/problems/grumpy-bookstore-owner/
# 滑动窗口、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1052.Grumpy%20Bookstore%20Owner/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/grumpy-bookstore-owner.md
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

# 解法 1 · 滑动窗口
# 不生气的顾客始终计入；技巧只能覆盖连续 $minutes$ 分钟的生气顾客。 $n≤ 2× 10^4$，应一次扫清所有窗口。 先把不生气时段的客流求和，再在生气客流上维护长为 $minutes$ 的滑动窗口最大值。 窗口右移时加上新分钟的 $customers[i]· grumpy[i]$、减去滑出的对应项，答案为固定客流加上该最大值。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 customers 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1052.Grumpy%20Bookstore%20Owner/README.md
class SolutionV1:
    def maxSatisfied(
        self, customers: list[int], grumpy: list[int], minutes: int
    ) -> int:
        mx = cnt = sum(c * g for c, g in zip(customers[:minutes], grumpy))
        for i in range(minutes, len(customers)):
            cnt += customers[i] * grumpy[i]
            cnt -= customers[i - minutes] * grumpy[i - minutes]
            mx = max(mx, cnt)
        return sum(c * (g ^ 1) for c, g in zip(customers, grumpy)) + mx

# 解法 2 · 枚举所有候选
# Customers are satisfied when the owner is not grumpy. The owner can use a secret technique to suppress grumpiness for a consecutive window of `minutes`. We want to find the best position for this window to maximize total satisfied customers. The idea is straightforward: first count all customers who are already satisfied (when grumpy is `0`), then try every possible window position and see how many additional customers we c…
# 时间: O(n * m) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/grumpy-bookstore-owner.md
class SolutionV2:
    def maxSatisfied(self, customers: List[int], grumpy: List[int], minutes: int) -> int:
        res, n = 0, len(customers)
        for i in range(n):
            if not grumpy[i]:
                res += customers[i]

        satisfied = res
        for i in range(n - minutes + 1):
            cur = 0
            for j in range(i, i + minutes):
                if grumpy[j]:
                    cur += customers[j]
            res = max(res, satisfied + cur)

        return res

Solution = SolutionV1
