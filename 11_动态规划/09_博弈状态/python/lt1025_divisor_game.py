# LeetCode 1025 · 除数博弈 / Divisor Game · Easy
# 配套笔记  ../LT_1025_动态规划_除数博弈.md
# 手算样例 1（参数列表 → 参考结果）  [2] → true
# 自测  每走一步都要明确下一步由谁决策。若记录当前玩家的优势，轮到对手时视角也随之改变。
# 11_动态规划 / 09_博弈状态 · 全局 #599
# https://leetcode.cn/problems/divisor-game/
# 数学归纳法
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1025.Divisor%20Game/README.md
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

# 解法 1 · 数学归纳法
# $n≤ 1000$，可用 DP 记录每个剩余值的胜负：存在一种 $x$ 使对手面对必败态则先手胜。观察小值可知奇数先手败、偶数先手胜，随后可用归纳确认。 奇数的真因数仍为奇数，减去后留给对手偶数；偶数总能减 $1$ 留给对手奇数。因此胜负完全由 $n$ 的奇偶决定。 返回 $n$ 为偶数即可，不必再做递推。 - 当 $n=1$，先手败 - 当 $n=2$，先手拿 $1$，剩下 $1$，后手败，先手胜 - 当 $n=3$，先手拿 $1$，剩下 $2$，后手胜，先手败 - 当 $n=4$，先手拿 $1$，剩下 $3$，后手败，先手胜 - ... 猜想，当 $n$ 为奇数时，先手败；当 $n$ 为偶数时，先手胜。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1025.Divisor%20Game/README.md
class SolutionV1:
    def divisorGame(self, n: int) -> bool:
        return n % 2 == 0

Solution = SolutionV1



# 解法 2 · 动态规划, 数论
# 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 时间 O(nlogn)，空间 O(nlogn)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/divisor-game.cpp

class SolutionV2(object):
    def divisorGame(self, n):
        """
        :type n: int
        :rtype: bool
        """
        def factors(n):
            result = [[] for _ in range(n+1)]
            for i in range(1, n+1):
                for j in range(i, n+1, i):
                    result[j].append(i)
            return result

        FACTORS = factors(n)
        dp = [False]*(n+1)
        for i in range(2, n+1):
            dp[i] = any(not dp[i-j] for j in FACTORS[i] if j != i)
        # 需要交出的状态是 dp[-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[-1]


