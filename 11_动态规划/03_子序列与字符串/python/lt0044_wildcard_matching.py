# LeetCode 44 · 通配符匹配 / Wildcard Matching · Hard
# 配套笔记  ../LT_0044_动态规划_通配符匹配.md
# 通配星号本身匹配任意串，与正则星号语义不同。
# 手算样例 1（参数列表 → 参考结果）  ["aa","a"] → false
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #444
# https://leetcode.cn/problems/wildcard-matching/
# 记忆化搜索、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0044.Wildcard%20Matching/README.md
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
# 以 dfs(i, j + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 按字符递归匹配是自然的：普通字符与 `?` 一对一消耗，`*` 可以对应空串、一个字符或多个字符。若不记忆化，`*` 会在同一位置反复分叉。 $|s|, |p| ≤ 2000$，朴素递归容易超时。 同一对下标 $(i, j)$ 会被反复询问，而能否匹配只取决于「 $s$ 从 $i$ 起、 $p$ 从 $j$ 起」这一对后缀。子问题大量重叠。 因此用 $dfs(i, j)$ 表示该后缀对是否匹配，并将结果记下。`*` 的三种走法（吞一个字符、同时推进、跳过 `*`）以及普通字符的一对一推进，都是这个状态上的转移。记忆化将搜索压成 $O(mn)$。 我们设计一个函数 $dfs(i, j)$，表示从字符串 $s$ 的第 $i$ 个字符开始和字符串 $p$ 的第 $j$ 个字符开始是否匹配。那么答案就是 $dfs(0, 0)$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是字符串 s 和 p 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0044.Wildcard%20Matching/README.md
class SolutionV1:
    def isMatch(self, s: str, p: str) -> bool:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> bool:
            if i >= len(s):
                return j >= len(p) or (p[j] == "*" and dfs(i, j + 1))
            if j >= len(p):
                return False
            if p[j] == "*":
                return dfs(i + 1, j) or dfs(i + 1, j + 1) or dfs(i, j + 1)
            return (p[j] == "?" or s[i] == p[j]) and dfs(i + 1, j + 1)

        return dfs(0, 0)

# 解法 2 · 动态规划
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一已经按前缀从短到长填好同一张匹配表。下面的 $f[i][j]$ 与那张表是同一定义。 方法一已经按前缀从短到长填好同一张表。 定义 $f[i][j]$ 表示字符串 $s$ 的前 $i$ 个字符和字符串 $p$ 的前 $j$ 个字符是否匹配。初始时 $f[0][0] = true$，表示两个空字符串是匹配的。对于 $j \in [1, n]$，如果 $p[j-1] = '*'$，那么 $f[0][j] = f[0][j-1]$。 接下来我们考虑 $i \in [1, m]$ 和 $j \in [1, n]$ 的情况： - 如果 $p[j-1] = '*'$，那么 $f[i][j] = f[i-1][j] \lor f[i][j-1] \lor f[i-1][j-1]$。 - 否则 $f[i][j] = (p[j-1] = '?' \lor s[i-1] = p[j-1]) \land f[i-1][j-1]$。 最终答案为 $f[m][n]$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是字符串 s 和 p 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0044.Wildcard%20Matching/README.md
class SolutionV2:
    def isMatch(self, s: str, p: str) -> bool:
        m, n = len(s), len(p)
        f = [[False] * (n + 1) for _ in range(m + 1)]
        f[0][0] = True
        for j in range(1, n + 1):
            if p[j - 1] == "*":
                f[0][j] = f[0][j - 1]
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if p[j - 1] == "*":
                    f[i][j] = f[i - 1][j] or f[i][j - 1] or f[i - 1][j - 1]
                else:
                    f[i][j] = f[i - 1][j - 1] and (
                        p[j - 1] == "?" or s[i - 1] == p[j - 1]
                    )
        # 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m][n]

Solution = SolutionV1
