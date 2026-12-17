# LeetCode 2207 · 字符串中最多数目的子序列 / Maximize Number of Subsequences in a String · Medium
# 配套笔记  ../LT_2207_前后缀与差分_字符串中最多数目的子序列.md
# 手算样例 1（参数列表 → 参考结果）  ["abdcdbc","ac"] → 4
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1626
# https://leetcode.cn/problems/maximize-number-of-subsequences-in-a-string/
# 遍历 + 计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2207.Maximize%20Number%20of%20Subsequences%20in%20a%20String/README.md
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

# 解法 1 · 遍历 + 计数
# 可在 $text$ 任意位置插入一个 $pattern$ 中的字符，使作为子序列出现的 $pattern$ 尽量多。 $|text| ≤ 10^5$，不能对每个插入位置重新统计子序列个数。 不插入时，从左扫描即可： $x$ 记下已出现的 $pattern[0]$，每遇到 $pattern[1]$ 就累加 $x$。插入一次后，新增的子序列只可能来自「多一个前缀字符」或「多一个后缀字符」：插在最前则新增量为现有 $pattern[1]$ 的个数，插在最后则新增量为现有 $pattern[0]$ 的个数。 因此一遍扫描同时得到不插入的答案以及 $x$、 $y$，最后再把 $max(x, y)$ 加上即可。注意两个字符相同时，判断顺序要先结算 $pattern[1]$ 再增加 $x$，以免把当前位置与自身配对。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 text 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2207.Maximize%20Number%20of%20Subsequences%20in%20a%20String/README.md
class SolutionV1:
    def maximumSubsequenceCount(self, text: str, pattern: str) -> int:
        ans = x = y = 0
        for c in text:
            if c == pattern[1]:
                y += 1
                # 1. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += x
            if c == pattern[0]:
                # 2. 样例 1 中的一步  x=0 → x=1。
                x += 1
        ans += max(x, y)
        return ans

Solution = SolutionV1
