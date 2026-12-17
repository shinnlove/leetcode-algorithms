# LeetCode 1987 · 不同的好子序列数目 / Number of Unique Good Subsequences · Hard
# 配套笔记  ../LT_1987_动态规划_不同的好子序列数目.md
# 手算样例 1（参数列表 → 参考结果）  ["001"] → 2
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1749
# https://leetcode.cn/problems/number-of-unique-good-subsequences/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1987.Number%20of%20Unique%20Good%20Subsequences/README.md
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
# 好子序列不以 $0$ 开头（单独的 $0$ 除外）。不同子序列若按集合计数，需避免重复拼接。 $f$ 统计以 $1$ 结尾、 $g$ 统计以 $1$ 开头且以 $0$ 结尾的不同串。遇 $0$ 时旧串均可补 $0$ 更新 $g$；遇 $1$ 时可补在 $f$、 $g$ 之后或单开。 若出现过 $0$，答案再加单独的 $0$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1987.Number%20of%20Unique%20Good%20Subsequences/README.md
class SolutionV1:
    def numberOfUniqueGoodSubsequences(self, binary: str) -> int:
        f = g = 0
        ans = 0
        mod = 10**9 + 7
        for c in binary:
            if c == "0":
                g = (g + f) % mod
                ans = 1
            else:
                # 样例 1 中的一步  f=0, g=0, mod=1000000007 → f=1。
                f = (f + g + 1) % mod
        ans = (ans + f + g) % mod
        return ans

Solution = SolutionV1
