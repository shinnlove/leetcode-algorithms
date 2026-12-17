# LeetCode 2320 · 统计放置房子的方式数 / Count Number of Ways to Place Houses · Medium
# 配套笔记  ../LT_2320_动态规划_统计放置房子的方式数.md
# 手算样例 1（参数列表 → 参考结果）  [1] → 4
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1934
# https://leetcode.cn/problems/count-number-of-ways-to-place-houses/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2320.Count%20Number%20of%20Ways%20to%20Place%20Houses/README.md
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

# 解法 1 · 动态规划
# 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 街道两侧独立，每侧相邻地块不能同时盖房。 $n ≤ 10^4$，一侧方案数平方即答案。一侧若按位置搜索，状态可压缩为「上一块是否已建」。 令 $f[i]$、 $g[i]$ 分别表示前 $i+1$ 块中最后一块建或不建的方案。建则上一块必须空，不建则上一块任意。两侧相乘取模。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为街道的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2320.Count%20Number%20of%20Ways%20to%20Place%20Houses/README.md
class SolutionV1:
    def countHousePlacements(self, n: int) -> int:
        mod = 10**9 + 7
        # 样例 1 中的一步  n=1 → f=[1]。
        f = [1] * n
        g = [1] * n
        for i in range(1, n):
            f[i] = g[i - 1]
            g[i] = (f[i - 1] + g[i - 1]) % mod
        v = f[-1] + g[-1]
        return v * v % mod


Solution = SolutionV1
