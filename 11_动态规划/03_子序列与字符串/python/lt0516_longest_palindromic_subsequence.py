# LeetCode 516 · 最长回文子序列 / Longest Palindromic Subsequence · Medium
# 配套笔记  ../LT_0516_动态规划_最长回文子序列.md
# 允许跳过字符，求回文子序列而非子串。
# 手算样例 1（参数列表 → 参考结果）  ["bbbab"] → 4
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #385
# https://leetcode.cn/problems/longest-palindromic-subsequence/
# 动态规划、动态规划 (Top Down)、动态规划 (自顶向下 Optimized)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0516.Longest%20Palindromic%20Subsequence/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-palindromic-subsequence.md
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
# 最长回文子序列不是子串，不能只扩中心。枚举所有子序列再判断回文，数量过多。 设 $f[i][j]$ 为 $s[i..j]$ 的最长回文子序列长度。两端相等则由内段加 $2$，否则取丢掉左端或右端的较优者。按区间长度从短到长（代码中 $i$ 从右向左、 $j$ 向右）填表，保证转移依赖已算出。 $f[0][n-1]$ 即为答案。 我们定义 $f[i][j]$ 表示字符串 $s$ 的第 $i$ 个字符到第 $j$ 个字符之间的最长回文子序列的长度。初始时 $f[i][i] = 1$，其余位置的值均为 $0$。 如果 $s[i] = s[j]$，那么 $f[i][j] = f[i + 1][j - 1] + 2$；否则 $f[i][j] = max(f[i + 1][j], f[i][j - 1])$。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0516.Longest%20Palindromic%20Subsequence/README.md
class SolutionV1:
    def longestPalindromeSubseq(self, s: str) -> int:
        n = len(s)
        f = [[0] * n for _ in range(n)]
        for i in range(n):
            # 1. 样例 1 中的一步  i=0 → f[0][0]=1。
            f[i][i] = 1
        for i in range(n - 1, -1, -1):
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                if s[i] == s[j]:
                    f[i][j] = f[i + 1][j - 1] + 2
                else:
                    # 3. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = max(f[i + 1][j], f[i][j - 1])
        return f[0][-1]

# 解法 2 · 动态规划 (Top Down)
# A palindrome reads the same forwards and backwards, so we can think of building one by expanding outward from a center. For each possible center (single character for odd length, between two characters for even length), we try to extend the palindrome by checking if the characters on both sides match. If the characters match, we include both in our subsequence and continue expanding. If they don't match, we have a choice: s…
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-palindromic-subsequence.md
class SolutionV2:
    def longestPalindromeSubseq(self, s: str) -> int:
        n = len(s)
        dp = [[-1] * n for _ in range(n)]

        def dfs(i, j):
            if i < 0 or j == n:
                return 0
            if dp[i][j] != -1:
                # 1. 需要交出的状态是 dp[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[i][j]

            if s[i] == s[j]:
                length = 1 if i == j else 2
                dp[i][j] = length + dfs(i - 1, j + 1)
            else:
                # 2. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i][j] = max(dfs(i - 1, j), dfs(i, j + 1))

            return dp[i][j]

        for i in range(n):
            dfs(i, i)  # odd length
            dfs(i, i + 1)  # even length

        return max(max(row) for row in dp if row != -1)

# 解法 3 · 动态规划 (自顶向下 Optimized)
# 以 dfs(i, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Instead of expanding from centers, we can approach this problem by considering the entire string and shrinking inward. We define our subproblem as finding the longest palindromic subsequence within the substring from index `i` to index `j`. When the first and last characters match, they can both be part of our palindrome, so we add 2 and solve for the inner substring. When they don't match, one of them must be excluded, so …
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-palindromic-subsequence.md
class SolutionV3:
    def longestPalindromeSubseq(self, s: str) -> int:
        cache = {}

        def dfs(i, j):
            if i > j:
                return 0
            if i == j:
                return 1
            if (i, j) in cache:
                # 需要交出的状态是 cache[(i, j)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return cache[(i, j)]

            if s[i] == s[j]:
                cache[(i, j)] = dfs(i + 1, j - 1) + 2
            else:
                cache[(i, j)] = max(dfs(i + 1, j), dfs(i, j - 1))

            return cache[(i, j)]

        return dfs(0, len(s) - 1)

Solution = SolutionV1
