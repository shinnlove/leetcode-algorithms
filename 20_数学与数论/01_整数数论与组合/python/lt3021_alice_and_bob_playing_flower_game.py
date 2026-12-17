# LeetCode 3021 · Alice 和 Bob 玩鲜花游戏 / Alice and Bob Playing Flower Game · Medium
# 配套笔记  ../LT_3021_数学与数论_Alice_和_Bob_玩鲜花游戏.md
# 手算样例 1（参数列表 → 参考结果）  [3,2] → 3
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1760
# https://leetcode.cn/problems/alice-and-bob-playing-flower-game/
# 数学、数学（优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3021.Alice%20and%20Bob%20Playing%20Flower%20Game/README.md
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
# 每步从某一行摘一朵，先手在 $x+y$ 为奇数时获胜。 $n,m ≤ 10^5$，枚举格子不可行。 奇数对偶数、偶数对奇数各构成合法对。两侧奇数个数为 $⌈ n/2 ⌉$ 等，乘积相加即得。 因此用整除直接计算四类奇偶个数再交叉相乘。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3021.Alice%20and%20Bob%20Playing%20Flower%20Game/README.md
class SolutionV1:
    def flowerGame(self, n: int, m: int) -> int:
        # 样例 1 中的一步  n=3 → a1=2。
        a1 = (n + 1) // 2
        b1 = (m + 1) // 2
        a2 = n // 2
        b2 = m // 2
        return a1 * b2 + a2 * b1

# 解法 2 · 数学（优化）
# 方法一的交叉乘积按 $n,m$ 的奇偶展开后，四种情形均可写成 $⌊ nm/2 ⌋$。 因此不必再分奇偶，一次整除乘法即可。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3021.Alice%20and%20Bob%20Playing%20Flower%20Game/README.md
class SolutionV2:
    def flowerGame(self, n: int, m: int) -> int:
        return (n * m) // 2

Solution = SolutionV1
