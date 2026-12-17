# LeetCode 3455 · 最短匹配子字符串 / Shortest Matching Substring · Hard
# 配套笔记  ../LT_3455_二分查找_最短匹配子字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["abaacbaecebce","ba*c*ce"] → 8
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1880
# https://leetcode.cn/problems/shortest-matching-substring/
# 题解实现、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3455.Shortest%20Matching%20Substring/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3455.%20Shortest%20Matching%20Substring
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

# 解法 1 · 逐项维护状态
# $p$ 恰含两个 $*$，把模式拆成三段字面量 $a$、 $b$、 $c$。 $|s|,|p|≤ 10^5$，不能对每个起点做朴素匹配。 最短匹配由三段在 $s$ 中的出现位置决定：找到 $a$ 的一次出现后，在其右侧找最早的 $b$，再找最早的 $c$。 用 KMP 或 Z 函数预处理三段的全部出现下标，再对 $a$ 的每个出现做双指针推进 $b$、 $c$。长度取 $c$ 的右端减 $a$ 的左端，没有则返回 $-1$。
# 时间复杂度 O(n+m)，空间复杂度 O(n)。其中 n 和 m 分别是 s 和 p 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3455.Shortest%20Matching%20Substring/README.md
class SolutionV1:
    def shortestMatchingSubstring(self, s: str, p: str) -> int:
        def starts(pat: str):
            if not pat:
                return list(range(len(s) + 1))
            m = len(pat)
            # 1. 样例 1 中的一步  m=2 → lps=[0,0]。
            lps = [0] * m
            length = 0
            i = 1
            while i < m:
                if pat[i] == pat[length]:
                    length += 1
                    lps[i] = length
                    i += 1
                elif length:
                    length = lps[length - 1]
                else:
                    i += 1
            res = []
            i = j = 0
            n = len(s)
            while i < n:
                if s[i] == pat[j]:
                    i += 1
                    j += 1
                    if j == m:
                        res.append(i - m)
                        j = lps[j - 1]
                elif j:
                    j = lps[j - 1]
                else:
                    i += 1
            return res

        a, b, c = p.split('*')
        A, B, C = starts(a), starts(b), starts(c)
        la, lb, lc = len(a), len(b), len(c)
        ans = len(s) + 1
        j = k = 0
        for i in A:
            while j < len(B) and B[j] < i + la:
                j += 1
            if j == len(B):
                break
            while k < len(C) and C[k] < B[j] + lb:
                k += 1
            if k == len(C):
                break
            # 2. ans 是滚动维护的历史最小值。新候选 C[k] + lc - i 不能改进时保留原值。
            ans = min(ans, C[k] + lc - i)
        return -1 if ans > len(s) else ans

# 解法 2 · 前缀和
# 时间 O(／s／ + ／p／)，空间 O(／s／ + ／p／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3455.%20Shortest%20Matching%20Substring
class SolutionV2:
  def shortestMatchingSubstring(self, s: str, p: str) -> int:
    n = len(s)
    a, b, c = p.split('*')
    lpsA = self._getLPS(a + '#' + s)[len(a) + 1:]
    lpsB = self._getLPS(b + '#' + s)[len(b) + 1:]
    lpsC = self._getLPS(c + '#' + s)[len(c) + 1:]
    ans = math.inf

    i = 0  # lpsA's index
    j = 0  # lpsB's index
    k = 0  # lpsC's index
    while i + len(b) + len(c) < n:
      while i < n and lpsA[i] != len(a):
        i += 1
      while j < n and (j < i + len(b) or lpsB[j] != len(b)):
        j += 1
      while k < n and (k < j + len(c) or lpsC[k] != len(c)):
        k += 1
      if k == n:
        break
      # ans 是滚动维护的历史最小值。新候选 k - i + len(a) 不能改进时保留原值。
      ans = min(ans, k - i + len(a))
      i += 1

    return -1 if ans == math.inf else ans

  def _getLPS(self, pattern: str) -> list[int]:
    """
    Returns the lps array, where lps[i] is the length of the longest prefix of
    pattern[0..i] which is also a suffix of this substring.
    """
    lps = [0] * len(pattern)
    j = 0
    for i in range(1, len(pattern)):
      while j > 0 and pattern[j] != pattern[i]:
        j = lps[j - 1]
      if pattern[i] == pattern[j]:
        lps[i] = j + 1
        j += 1
    return lps

Solution = SolutionV1
