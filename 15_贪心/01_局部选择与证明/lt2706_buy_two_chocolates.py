# LeetCode 2706 · 购买两块巧克力 / Buy Two Chocolates · Easy
# 15_贪心 / 01_局部选择与证明 · 全局 #1831
# https://leetcode.cn/problems/buy-two-chocolates/
# 排序、一次遍历、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2706.Buy%20Two%20Chocolates/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/buy-two-chocolates.md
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

# 解法 1 · 排序
# 必须恰好买两块且花费不超过 $money$，并最大化剩余。枚举所有无序对在 $n≤ 50$ 下可通过，但答案只取决于最便宜的两块。 将价格排序后取前两项之和 $cost$，若 $cost>money$ 则无法购买，否则剩余为 $money-cost$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2706.Buy%20Two%20Chocolates/README.md
class SolutionV1:
    def buyChoco(self, prices: list[int], money: int) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        prices.sort()
        cost = prices[0] + prices[1]
        return money if money < cost else money - cost

# 解法 2 · 一次遍历
# 排序付出 $O(n log n)$，而我们只需要两个最小值。一次扫描维护当前最小与次小，即可在线性时间内得到同样的 $cost$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2706.Buy%20Two%20Chocolates/README.md
class SolutionV2:
    def buyChoco(self, prices: list[int], money: int) -> int:
        a = b = inf
        for x in prices:
            if x < a:
                a, b = x, a
            elif x < b:
                b = x
        cost = a + b
        return money if money < cost else money - cost

# 解法 3 · 枚举所有候选
# We want to buy two chocolates and maximize the leftover money, which means we should minimize the total cost of the two chocolates. The brute force approach tries every possible pair of chocolates and keeps track of the maximum leftover (or equivalently, the pair with minimum total cost that we can afford).
# 时间: O(n ^ 2) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/buy-two-chocolates.md
class SolutionV3:
    def buyChoco(self, prices: List[int], money: int) -> int:
        res = -1
        for i in range(len(prices)):
            for j in range(i + 1, len(prices)):
                if prices[i] + prices[j] <= money:
                    res = max(res, money - prices[i] - prices[j])
        return res if res != -1 else money

Solution = SolutionV1
