# LeetCode 10 · 正则表达式匹配 / Regular Expression Matching · Hard
# 11_动态规划 / 03_子序列与字符串 · 全局 #247
# https://leetcode.cn/problems/regular-expression-matching/
# 记忆化搜索、动态规划、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0010.Regular%20Expression%20Matching/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/regular-expression-matching.md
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

# 解法 1 · 记忆化搜索
# 若对模式中的每个 `*` 枚举它匹配 $0,1,2,\ldots$ 个字符，时间复杂度为指数级。 $s$ 与 $p$ 最长仅为 $20$，但同一对位置会被反复计算，直接枚举难以稳定通过。 `*` 只作用于其前一个元素：要么匹配 $0$ 次，模式下标前进 $2$；要么当前字符与该元素相符（含 `.`），再让同一个 `*` 继续匹配 $s$ 的下一个字符。普通字符则必须与 $s$ 中对应位置一一匹配。 因此可以将状态定义为： $s$ 从下标 $i$ 起的后缀与 $p$ 从下标 $j$ 起的后缀能否匹配。递归求解时加以记忆化，即可避免同一对 $(i,j)$ 被重复计算。 我们设计一个函数 $dfs(i, j)$，表示从 $s$ 的第 $i$ 个字符开始，和 $p$ 的第 $j$ 个字符开始是否匹配。那么答案就是 $dfs(0, 0)$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是 s 和 p 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0010.Regular%20Expression%20Matching/README.md
class SolutionV1:
    def isMatch(self, s: str, p: str) -> bool:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(i, j):
            if j >= n:
                return i == m
            if j + 1 < n and p[j + 1] == '*':
                return dfs(i, j + 2) or (
                    i < m and (s[i] == p[j] or p[j] == '.') and dfs(i + 1, j)
                )
            return i < m and (s[i] == p[j] or p[j] == '.') and dfs(i + 1, j + 1)

        m, n = len(s), len(p)
        return dfs(0, 0)

# 解法 2 · 动态规划
# 方法一经记忆化后时间复杂度已是 $O(mn)$，但仍依赖递归，调用栈与常系数都更大。转移没有后效，可以按 $i$、 $j$ 从小到大填表。 定义 $f[i][j]$ 表示 $s$ 的前 $i$ 个字符与 $p$ 的前 $j$ 个字符是否匹配。空串与空模式匹配；还须允许 $i=0$ 去匹配形如 `a*` 这类可以匹配空串的模式，因此外层循环从空串开始。 `*` 的转移与方法一相同：跳过两个模式字符，或在当前字符匹配时再消耗 $s$ 的一个字符。迭代填完后直接读取 $f[m][n]$。 我们可以将方法一中的记忆化搜索转换为动态规划。 定义 $f[i][j]$ 表示字符串 $s$ 的前 $i$ 个字符和字符串 $p$ 的前 $j$ 个字符是否匹配。那么答案就是 $f[m][n]$。初始化 $f[0][0] = true$，表示空字符串和空正则表达式是匹配的。 与方法一类似，我们可以分情况来讨论。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是 s 和 p 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0010.Regular%20Expression%20Matching/README.md
class SolutionV2:
    def isMatch(self, s: str, p: str) -> bool:
        m, n = len(s), len(p)
        f = [[False] * (n + 1) for _ in range(m + 1)]
        f[0][0] = True
        for i in range(m + 1):
            for j in range(1, n + 1):
                if p[j - 1] == "*":
                    f[i][j] = f[i][j - 2]
                    if i > 0 and (p[j - 2] == "." or s[i - 1] == p[j - 2]):
                        f[i][j] |= f[i - 1][j]
                elif i > 0 and (p[j - 1] == "." or s[i - 1] == p[j - 1]):
                    f[i][j] = f[i - 1][j - 1]
        return f[m][n]

# 解法 3 · 动态规划 (自顶向下)
# We need to check if `s` matches pattern `p`, where: - `.` matches any single character - `*` means "zero or more of the previous character" A recursive solution explores all matching possibilities, especially because `*` can represent many choices. However, the same `(i, j)` states get recomputed multiple times, making plain recursion slow. So we use top-down dynamic programming (memoization). We define `dfs(i, j)` as: "Can…
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/regular-expression-matching.md
class SolutionV3:
    def isMatch(self, s: str, p: str) -> bool:
        m, n = len(s), len(p)
        cache = {}

        def dfs(i, j):
            if j == n:
                return i == m
            if (i, j) in cache:
                return cache[(i, j)]

            match = i < m and (s[i] == p[j] or p[j] == ".")
            if (j + 1) < n and p[j + 1] == "*":
                cache[(i, j)] = (dfs(i, j + 2) or
                                (match and dfs(i + 1, j)))
                return cache[(i, j)]

            if match:
                cache[(i, j)] = dfs(i + 1, j + 1)
                return cache[(i, j)]

            cache[(i, j)] = False
            return False

        return dfs(0, 0)

Solution = SolutionV1
