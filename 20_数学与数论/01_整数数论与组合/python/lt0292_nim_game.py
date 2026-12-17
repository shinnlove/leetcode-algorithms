# LeetCode 292 · Nim 游戏 / Nim Game · Easy
# 配套笔记  ../LT_0292_数学与数论_Nim_游戏.md
# 每轮一至三枚，四的倍数是必败态。
# 手算样例 1（参数列表 → 参考结果）  [4] → false
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #487
# https://leetcode.cn/problems/nim-game/
# 找规律
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0292.Nim%20Game/README.md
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

# 解法 1 · 找规律
# 每次可取 $1$ 到 $3$ 块，谁面对 $4$ 的倍数都无法一次取完，对手总能补到 $4$。因此先手获胜当且仅当 $n$ 不能被 $4$ 整除。 第一个得到 $4$ 的倍数（即 $n$ 能被 $4$ 整除）的将会输掉比赛。 证明： 1. 当 $n \lt 4$ 时，第一个玩家可以直接拿走所有的石头，所以第一个玩家将会赢得比赛。 1. 当 $n = 4$，无论第一个玩家选择 $1, 2, 3$ 哪个数字，第二个玩家总能选择剩下的数字，所以第一个玩家将会输掉比赛。 1. 当 $4 \lt n \lt 8$ 时，即 $n = 5, 6, 7$，第一个玩家可以相应地将数字减少为 $4$，那么 $4$ 这个死亡数字给到了第二个玩家，第二个玩家将会输掉比赛。 1. 当 $n = 8$，无论第一个玩家选择 $1, 2, 3$ 哪个数字，都会把 $4 \lt n \lt 8$ 的数字留给第二个，所以第一个玩家将会输掉比赛。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0292.Nim%20Game/README.md
class SolutionV1:
    def canWinNim(self, n: int) -> bool:
        return n % 4 != 0

Solution = SolutionV1
