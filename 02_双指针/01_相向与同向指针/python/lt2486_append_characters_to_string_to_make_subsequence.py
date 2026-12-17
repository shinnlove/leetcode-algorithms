# LeetCode 2486 · 追加字符以获得子序列 / Append Characters to String to Make Subsequence · Medium
# 配套笔记  ../LT_2486_双指针_追加字符以获得子序列.md
# 手算样例 1（参数列表 → 参考结果）  ["coaching","coding"] → 4
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1274
# https://leetcode.cn/problems/append-characters-to-string-to-make-subsequence/
# 双指针、Index Jumping
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2486.Append%20Characters%20to%20String%20to%20Make%20Subsequence/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/append-characters-to-string-to-make-subsequence.md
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

# 解法 1 · 双指针
# 只能在 $s$ 末尾追加，使 $t$ 成为子序列，追加量即 $t$ 未能被 $s$ 匹配的后缀长度。 $n ≤ 10^5$，双指针在 $s$ 上贪心匹配 $t$ 的前缀，返回 $n-j$。
# 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 s 和 t 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2486.Append%20Characters%20to%20String%20to%20Make%20Subsequence/README.md
class SolutionV1:
    def appendCharacters(self, s: str, t: str) -> int:
        n, j = len(t), 0
        for c in s:
            if j < n and c == t[j]:
                # 样例 1 中的一步  j=0 → j=1。
                j += 1
        return n - j

# 解法 2 · Index Jumping
# The two-pointer approach scans `s` character by character, which can be slow if `s` is long and the characters we need are sparse. We can speed this up by precomputing where each character appears in `s`. For any position, we can instantly jump to the next occurrence of the character we need. We build a table where `store[i][c]` tells us the nearest index at or after position `i` where character `c` appears. This lets us sk…
# 时间: O(n + m) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/append-characters-to-string-to-make-subsequence.md
class SolutionV2:
    def appendCharacters(self, s: str, t: str) -> int:
        n, m = len(s), len(t)
        store = [[n + 1] * 26 for _ in range(n)]
        store[n - 1][ord(s[n - 1]) - ord('a')] = n - 1

        for i in range(n - 2, -1, -1):
            store[i] = store[i + 1][:]
            store[i][ord(s[i]) - ord('a')] = i

        i, j = 0, 0
        while i < n and j < m:
            if store[i][ord(t[j]) - ord('a')] == n + 1:
                break

            i = store[i][ord(t[j]) - ord('a')] + 1
            j += 1

        return m - j

Solution = SolutionV1
