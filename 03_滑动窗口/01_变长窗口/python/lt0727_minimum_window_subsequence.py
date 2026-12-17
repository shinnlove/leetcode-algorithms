# LeetCode 727 · 最小窗口子序列 / Minimum Window Subsequence · Hard
# 配套笔记  ../LT_0727_滑动窗口_最小窗口子序列.md
# 手算样例 1（参数列表 → 参考结果）  ["abcdebdde","bde"] → "bcde"
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1038
# https://leetcode.cn/problems/minimum-window-subsequence/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0727.Minimum%20Window%20Subsequence/README.md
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
# 在 $s_1$ 中找最短窗口，使其为 $s_2$ 的超序列。 $s_1$ 长至 $2× 10^4$、 $s_2$ 长至 $100$，枚举窗口再双指针匹配偏慢，也难以保证最短。 一旦匹配到 $s_2$ 的末字符，真正决定窗口长度的是「这个匹配从 $s_1$ 的哪一格开始」。把该起点随匹配进度传下去，即可在每个结束位置还原窗口。 $f[i][j]$ 表示 $s_1$ 前 $i$ 个字符匹配 $s_2$ 前 $j$ 个字符时的起点：字符相等则继承 $f[i-1][j-1]$（ $j=1$ 时起点就是 $i$），否则继承 $f[i-1][j]$。扫到 $f[i][n]>0$ 时更新最短区间。 我们定义 $f[i][j]$ 表示字符串 $s1$ 的前 $i$ 个字符包含字符串 $s2$ 的前 $j$ 个字符时的最短子串的起始位置，如果不存在则为 $0$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为字符串 s1 和 s2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0727.Minimum%20Window%20Subsequence/README.md
class SolutionV1:
    def minWindow(self, s1: str, s2: str) -> str:
        m, n = len(s1), len(s2)
        f = [[0] * (n + 1) for _ in range(m + 1)]
        for i, a in enumerate(s1, 1):
            for j, b in enumerate(s2, 1):
                if a == b:
                    # 样例 1 中的一步  j=1, i=2, f[1][0]=0 → f[2][1]=2。
                    f[i][j] = i if j == 1 else f[i - 1][j - 1]
                else:
                    f[i][j] = f[i - 1][j]
        p, k = 0, m + 1
        for i, a in enumerate(s1, 1):
            if a == s2[n - 1] and f[i][n]:
                j = f[i][n] - 1
                if i - j < k:
                    k = i - j
                    p = j
        return "" if k > m else s1[p : p + k]

Solution = SolutionV1



# 解法 2 · 反转顺序、字符编码表实现
# 时间 O(s * t)，空间 O(s)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-window-subsequence.cpp
# Time:  O(s * t)
# Space: O(s)

class SolutionV2(object):
    def minWindow(self, S, T):
        """
        :type S: str
        :type T: str
        :rtype: str
        """
        lookup = [[None for _ in range(26)] for _ in range(len(S)+1)]
        find_char_next_pos = [None]*26
        for i in reversed(range(len(S))):
            find_char_next_pos[ord(S[i])-ord('a')] = i+1
            lookup[i] = list(find_char_next_pos)

        min_i, min_len = None, float("inf")
        for i in range(len(S)):
            if S[i] != T[0]:
                continue
            start = i
            for c in T:
                start = lookup[start][ord(c)-ord('a')]
                if start == None:
                    break
            else:
                if start-i < min_len:
                    min_i, min_len = i, start-i
        return S[min_i:min_i+min_len] if min_i is not None else ""

    
