# LeetCode 115 · 不同的子序列 / Distinct Subsequences · Hard
# 配套笔记  ../LT_0115_动态规划_不同的子序列.md
# 求匹配成目标的方案数，来源字符可跳过。
# 手算样例 1（参数列表 → 参考结果）  ["rabbbit","rabbit"] → 3
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #355
# https://leetcode.cn/problems/distinct-subsequences/
# 动态规划、动态规划优化、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0115.Distinct%20Subsequences/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-subsequences.md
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
# 统计 $s$ 中有多少子序列等于 $t$。对每个位置选或不选， $s$ 与 $t$ 长度可达 $1000$，朴素递归会重复计算同一后缀对。 子问题只依赖「 $s$ 用了多长、 $t$ 匹配了多长」。 $f[i][j]$ 表示 $s$ 前 $i$ 个字符形成 $t$ 前 $j$ 个字符的方案数； $s$ 当前字符与 $t$ 对齐时可以多一条「用掉这对字符」的转移。空 $t$ 有且仅有一种空子序列。 我们定义 $f[i][j]$ 表示字符串 $s$ 的前 $i$ 个字符中，子序列构成字符串 $t$ 的前 $j$ 个字符的方案数。初始时 $f[i][0]=1$，其中 $i \in [0,m]$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0115.Distinct%20Subsequences/README.md
class SolutionV1:
    def numDistinct(self, s: str, t: str) -> int:
        m, n = len(s), len(t)
        f = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(m + 1):
            f[i][0] = 1
        for i, a in enumerate(s, 1):
            for j, b in enumerate(t, 1):
                # 1. 样例 1 中的一步  j=5, f[3][5]=0, i=4 → f[4][5]=0。
                f[i][j] = f[i - 1][j]
                if a == b:
                    f[i][j] += f[i - 1][j - 1]
        # 2. 需要交出的状态是 f[m][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m][n]

# 解法 2 · 动态规划优化
# 方法一的 $f[i][j]$ 只依赖上一行。压缩成一维后，内层必须从大到小更新 $j$，以免覆盖尚未使用的 $f[j-1]$。空间降为 $O(|t|)$。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
# f[i][j] 只与上一行有关，因此可以去掉第一维。内层对 j 从大到小更新，避免覆盖还未使用的 f[j-1]，空间复杂度降为 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0115.Distinct%20Subsequences/README.md
class SolutionV2:
    def numDistinct(self, s: str, t: str) -> int:
        n = len(t)
        f = [1] + [0] * n
        for a in s:
            for j in range(n, 0, -1):
                if a == t[j - 1]:
                    f[j] += f[j - 1]
        # 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n]

# 解法 3 · 递归
# 以 dfs(i, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# This problem asks how many distinct subsequences of string `s` are equal to string `t`. A subsequence is formed by deleting some characters from `s` without changing the order of the remaining characters. At every position in `s`, we have a choice: - skip the current character in `s` - use the current character, but only if it matches the current character in `t` The recursive function represents: “How many ways can we form…
# 时间: O(2 ^ m) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-subsequences.md
class SolutionV3:
    def numDistinct(self, s: str, t: str) -> int:
        if len(t) > len(s):
            return 0

        def dfs(i, j):
            if j == len(t):
                return 1
            if i == len(s):
                return 0

            res = dfs(i + 1, j)
            if s[i] == t[j]:
                res += dfs(i + 1, j + 1)
            return res

        return dfs(0, 0)

Solution = SolutionV1
