# LeetCode 1392 · 最长快乐前缀 / Longest Happy Prefix · Hard
# 配套笔记  ../LT_1392_字符串专项_最长快乐前缀.md
# 手算样例 1（参数列表 → 参考结果）  ["level"] → "l"
# 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
# 17_字符串专项 / 04_模式匹配 · 全局 #685
# https://leetcode.cn/problems/longest-happy-prefix/
# 字符串哈希、KMP 算法
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1392.Longest%20Happy%20Prefix/README.md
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

# 解法 1 · 字符串哈希
# 最长真前缀且同时为后缀。 $n ≤ 10^5$ 时从短到长逐一比较是平方级。从最长的真前缀开始，检查 $s[:-i]$ 是否等于 $s[i:]$，第一次相等即为最长快乐前缀；若都不相等则空串。 字符串哈希是把一个任意长度的字符串映射成一个非负整数，并且其冲突的概率几乎为 0。字符串哈希用于计算字符串哈希值，快速判断两个字符串是否相等。 取一固定值 BASE，把字符串看作是 BASE 进制数，并分配一个大于 0 的数值，代表每种字符。一般来说，我们分配的数值都远小于 BASE。例如，对于小写字母构成的字符串，可以令 a=1, b=2, ..., z=26。取一固定值 MOD，求出该 BASE 进制对 M 的余数，作为该字符串的 hash 值。 一般来说，取 BASE=131 或者 BASE=13331，此时 hash 值产生的冲突概率极低。只要两个字符串 hash 值相同，我们就认为两个字符串是相等的。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1392.Longest%20Happy%20Prefix/README.md
class SolutionV1:
    def longestPrefix(self, s: str) -> str:
        for i in range(1, len(s)):
            if s[:-i] == s[i:]:
                return s[i:]
        return ''

# 解法 2 · KMP 算法
# 逐长度比较最坏仍要扫完整段。KMP 的 $next$ 数组恰为「真前缀等于真后缀」的最长长度：在 $s$ 末尾加分隔符后求 $next$，末位即为所求长度，线性完成。 根据题目描述，我们需要找到一个字符串的最长快乐前缀，即找到一个字符串的最长前缀，使得这个前缀同时也是这个字符串的后缀。我们可以使用 KMP 算法来解决这个问题。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1392.Longest%20Happy%20Prefix/README.md
class SolutionV2:
    def longestPrefix(self, s: str) -> str:
        s += "#"
        n = len(s)
        next = [0] * n
        next[0] = -1
        i, j = 2, 0
        # 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            if s[i - 1] == s[j]:
                j += 1
                next[i] = j
                i += 1
            elif j:
                j = next[j]
            else:
                next[i] = 0
                i += 1
        return s[: next[-1]]

Solution = SolutionV1



# 解法 3 · 前缀或后缀表、字符编码表、递归调用实现
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1392.%20Longest%20Happy%20Prefix
class SolutionV3:
  def longestPrefix(self, s: str) -> str:
    BASE = 26
    HASH = 8_417_508_174_513
    n = len(s)
    maxLength = 0
    pow = 1
    prefixHash = 0  # the hash of s[0..i]
    suffixHash = 0  # the hash of s[j..n)

    def val(c: str) -> int:
      return ord(c) - ord('a')

    j = n - 1
    for i in range(n - 1):
      prefixHash = (prefixHash * BASE + val(s[i])) % HASH
      suffixHash = (val(s[j]) * pow + suffixHash) % HASH
      pow = pow * BASE % HASH
      if prefixHash == suffixHash:
        maxLength = i + 1
      j -= 1

    return s[:maxLength]
