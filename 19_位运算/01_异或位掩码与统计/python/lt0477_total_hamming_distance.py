# LeetCode 477 · 汉明距离总和 / Total Hamming Distance · Medium
# 配套笔记  ../LT_0477_位运算_汉明距离总和.md
# 手算样例 1（参数列表 → 参考结果）  [[4,14,2]] → 6
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1972
# https://leetcode.cn/problems/total-hamming-distance/
# 位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0477.Total%20Hamming%20Distance/README.md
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
# 所有数对的汉明距离之和。两两异或再计数是 $O(n^2)$。某一位上的贡献互相独立。 对第 $i$ 位，统计 $1$ 的个数 $a$，则 $0$ 的个数为 $n-a$，该位贡献 $a(n-a)$。累加 $32$ 位。 按位拆开后，每对数在该位上是否不同被计数一次，不必枚举数对。
# 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组的长度和数组中的元素的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0477.Total%20Hamming%20Distance/README.md
class SolutionV1:
    def totalHammingDistance(self, nums: list[int]) -> int:
        ans, n = 0, len(nums)
        for i in range(32):
            # 1. 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
            a = sum(x >> i & 1 for x in nums)
            b = n - a
            # 2. 样例 1 中的一步  ans=0, a=0, b=3 → ans=0。
            ans += a * b
        return ans

Solution = SolutionV1
