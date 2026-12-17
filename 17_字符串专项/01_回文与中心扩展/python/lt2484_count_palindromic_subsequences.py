# LeetCode 2484 · 统计回文子序列数目 / Count Palindromic Subsequences · Hard
# 配套笔记  ../LT_2484_字符串专项_统计回文子序列数目.md
# 手算样例 1（参数列表 → 参考结果）  ["103301"] → 2
# 自测  分别以单个字符和两个字符之间为中心，检查奇偶长度的回文边界。
# 17_字符串专项 / 01_回文与中心扩展 · 全局 #1585
# https://leetcode.cn/problems/count-palindromic-subsequences/
# 枚举 + 计数、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2484.Count%20Palindromic%20Subsequences/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2484.%20Count%20Palindromic%20Subsequences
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

# 解法 1 · 枚举 + 计数
# 长度为 $5$ 的回文子序列形如 $abxba$。 $n ≤ 10^4$、字符为数字，枚举中心 $i$ 与两端数字对 $(j,k)$，左侧 $jk$ 出现次数乘右侧 $jk$ 出现次数。 预处理前缀 $pre[i][j][k]$ 与后缀 $suf$：扫到数字 $v$ 时，对每个已出现的 $j$ 累加二元组 $(j,v)$。中心两侧相乘后取模。
# 时间复杂度 O(100n)，空间复杂度 O(100n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2484.Count%20Palindromic%20Subsequences/README.md
class SolutionV1:
    def countPalindromes(self, s: str) -> int:
        mod = 10**9 + 7
        n = len(s)
        pre = [[[0] * 10 for _ in range(10)] for _ in range(n + 2)]
        suf = [[[0] * 10 for _ in range(10)] for _ in range(n + 2)]
        t = list(map(int, s))
        c = [0] * 10
        for i, v in enumerate(t, 1):
            for j in range(10):
                for k in range(10):
                    pre[i][j][k] = pre[i - 1][j][k]
            for j in range(10):
                pre[i][j][v] += c[j]
            # 1. c 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            c[v] += 1
        c = [0] * 10
        for i in range(n, 0, -1):
            v = t[i - 1]
            for j in range(10):
                for k in range(10):
                    # 2. 样例 1 中的一步  k=3, suf[7][5][3]=0, i=6 → suf[6][5][3]=0。
                    suf[i][j][k] = suf[i + 1][j][k]
            for j in range(10):
                suf[i][j][v] += c[j]
            c[v] += 1
        ans = 0
        for i in range(1, n + 1):
            for j in range(10):
                for k in range(10):
                    ans += pre[i - 1][j][k] * suf[i + 1][j][k]
                    ans %= mod
        return ans

# 解法 2 · 动态规划
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2484.%20Count%20Palindromic%20Subsequences
class SolutionV2:
  def countPalindromes(self, s: str) -> int:
    MOD = 1_000_000_007
    ans = 0

    for a in range(10):
      for b in range(10):
        pattern = f'{a}{b}.{b}{a}'
        # dp[i] := the number of subsequences of pattern[i..n) in s, where
        # pattern[2] can be any character
        dp = [0] * 5 + [1]
        for c in s:
          for i, p in enumerate(pattern):
            if p == '.' or p == c:
              dp[i] += dp[i + 1]
        ans += dp[0]
        ans %= MOD

    return ans

Solution = SolutionV1
