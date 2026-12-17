# LeetCode 789 · 逃脱阻碍者 / Escape The Ghosts · Medium
# 配套笔记  ../LT_0789_数学与数论_逃脱阻碍者.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,0],[0,3]],[0,1]] → true
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #2000
# https://leetcode.cn/problems/escape-the-ghosts/
# 曼哈顿距离
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0789.Escape%20The%20Ghosts/README.md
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

# 解法 1 · 曼哈顿距离
# 你与鬼魂同时移动，问能否先到终点且不被抓。若某鬼到终点的曼哈顿距离不大于你的，它可以在终点或途中拦截。 因此只需你到终点的距离严格小于每一个鬼到终点的距离。你从原点出发。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为阻碍者的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0789.Escape%20The%20Ghosts/README.md
class SolutionV1:
    def escapeGhosts(self, ghosts: list[list[int]], target: list[int]) -> bool:
        # 样例 1 中的一步  target=[0,1] → tx=0, ty=1。
        tx, ty = target
        return all(abs(tx - x) + abs(ty - y) > abs(tx) + abs(ty) for x, y in ghosts)

Solution = SolutionV1
