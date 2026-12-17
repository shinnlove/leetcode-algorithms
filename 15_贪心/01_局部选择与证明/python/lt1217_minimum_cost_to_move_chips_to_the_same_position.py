# LeetCode 1217 · 玩筹码 / Minimum Cost to Move Chips to The Same Position · Easy
# 配套笔记  ../LT_1217_贪心_玩筹码.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 1
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1321
# https://leetcode.cn/problems/minimum-cost-to-move-chips-to-the-same-position/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1217.Minimum%20Cost%20to%20Move%20Chips%20to%20The%20Same%20Position/README.md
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
# 移动 $2$ 步代价为 $0$，故所有偶数位互通、所有奇数位互通，且互迁代价为 $0$。真正要付费的只有奇偶之间的一步移动，代价为 $1$。 因此只需把所有筹码先免费聚到某个偶数位和某个奇数位，再把较少的一堆移到另一堆。答案即奇数个数与偶数个数的较小者。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为芯片的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1217.Minimum%20Cost%20to%20Move%20Chips%20to%20The%20Same%20Position/README.md
class SolutionV1:
    def minCostToMoveChips(self, position: list[int]) -> int:
        a = sum(p % 2 for p in position)
        # 样例 1 中的一步  position=[1,2,3], a=2 → b=1。
        b = len(position) - a
        return min(a, b)

Solution = SolutionV1
