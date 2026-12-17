# LeetCode 2275 · 按位与结果大于零的最长组合 / Largest Combination With Bitwise AND Greater Than Zero · Medium
# 配套笔记  ../LT_2275_位运算_按位与结果大于零的最长组合.md
# 手算样例 1（参数列表 → 参考结果）  [[16,17,71,62,12,24,14]] → 4
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1779
# https://leetcode.cn/problems/largest-combination-with-bitwise-and-greater-than-zero/
# 位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2275.Largest%20Combination%20With%20Bitwise%20AND%20Greater%20Than%20Zero/README.md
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

# 解法 1 · 位运算
# 子集的按位与大于 $0$，当且仅当存在某一比特在子集中全为 $1$。要子集尽量大，等价于某一比特上 $1$ 的个数的最大值。 $n ≤ 10^5$，枚举子集不可行。 对每一位 $i$，统计 $x>>i\&1$ 的个数，取最大。位数由最大值决定，不超过 $24$。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 candidates 的长度和数组中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2275.Largest%20Combination%20With%20Bitwise%20AND%20Greater%20Than%20Zero/README.md
class SolutionV1:
    def largestCombination(self, candidates: list[int]) -> int:
        ans = 0
        for i in range(max(candidates).bit_length()):
            # 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
            ans = max(ans, sum(x >> i & 1 for x in candidates))
        return ans

Solution = SolutionV1
