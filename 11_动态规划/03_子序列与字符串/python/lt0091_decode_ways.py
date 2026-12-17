# LeetCode 91 · 解码方法 / Decode Ways · Medium
# 配套笔记  ../LT_0091_动态规划_解码方法.md
# 一位与两位解码都必须合法，零不能独立解码。
# 手算样例 1（参数列表 → 参考结果）  ["12"] → 2
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #280
# https://leetcode.cn/problems/decode-ways/
# 动态规划、动态规划优化、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0091.Decode%20Ways/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/decode-ways.md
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
# 递归走到第 $i$ 位时，可以单独解码 $s[i]$（非 $0$），或与前一位拼成 $10$– $26$。 $n ≤ 100$，若不记忆化，同一前缀会被反复计算，搜索规模过大。 「前 $i$ 个字符有多少种解法」只取决于更短前缀，且合法划分只有一位或两位两种。结构与爬楼梯相同，约束换成数字编码是否合法。 令 $f[i]$ 为前 $i$ 个字符的方案数。空串一种； $0$ 不能单独成码， $10$– $26$ 才能两位成码。按位递推即可，不必枚举所有划分。 我们定义 $f[i]$ 表示字符串的前 $i$ 个字符的解码方法数，初始时 $f[0]=1$，其余 $f[i]=0$。 考虑 $f[i]$ 如何进行状态转移。 - 如果第 $i$ 个字符（即 $s[i-1]$）单独形成编码，那么它对应一种解码方式，即 $f[i]=f[i-1]$。前提是 $s[i-1] \neq 0$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0091.Decode%20Ways/README.md
class SolutionV1:
    def numDecodings(self, s: str) -> int:
        n = len(s)
        # 1. 样例 1 中的一步  n=2 → f=[1,0,0]。
        f = [1] + [0] * n
        for i, c in enumerate(s, 1):
            if c != "0":
                f[i] = f[i - 1]
            if i > 1 and s[i - 2] != "0" and int(s[i - 2 : i]) <= 26:
                f[i] += f[i - 2]
        # 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n]

# 解法 2 · 动态规划优化
# 方法一的递推已经正确。每次转移只用到 $f[i-1]$ 与 $f[i-2]$，不必保留整张表。用两个变量滚动即可把空间降到 $O(1)$，时间仍是一遍扫描。
# 我们注意到，状态 f[i] 仅与状态 f[i-1] 和状态 f[i-2] 有关，因此我们可以使用两个变量代替这两个状态，将空间复杂度从 O(n) 降低至 O(1)。时间复杂度仍为 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0091.Decode%20Ways/README.md
class SolutionV2:
    def numDecodings(self, s: str) -> int:
        f, g = 0, 1
        for i, c in enumerate(s, 1):
            h = g if c != "0" else 0
            if i > 1 and s[i - 2] != "0" and int(s[i - 2 : i]) <= 26:
                h += f
            f, g = g, h
        return g

# 解法 3 · 递归
# 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Each digit (or pair of digits) in the string can be mapped to a letter: - `"1"` → `"A"`, `"2"` → `"B"`, …, `"26"` → `"Z"` At any index `i`, you only have two possible decoding choices: 1. Take one digit (`s[i]`) → valid if it’s not `'0'` 2. Take two digits (`s[i:i+2]`) → valid if it forms a number between `10` and `26` So the problem naturally breaks into subproblems: > “How many ways can I decode the substring starting at …
# 时间: O(2 ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/decode-ways.md
class SolutionV3:
    def numDecodings(self, s: str) -> int:

        def dfs(i):
            if i == len(s):
                return 1
            if s[i] == '0':
                return 0

            res = dfs(i + 1)
            if i < len(s) - 1:
                if (s[i] == '1' or
                   (s[i] == '2' and s[i + 1] < '7')):
                    # 本轮对 res 的贡献是 dfs(i + 2)。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += dfs(i + 2)

            return res

        return dfs(0)

Solution = SolutionV1
