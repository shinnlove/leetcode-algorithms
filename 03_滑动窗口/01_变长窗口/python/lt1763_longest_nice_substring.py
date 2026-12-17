# LeetCode 1763 · 最长的美好子字符串 / Longest Nice Substring · Easy
# 配套笔记  ../LT_1763_滑动窗口_最长的美好子字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["YazaAay"] → "aAa"
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1376
# https://leetcode.cn/problems/longest-nice-substring/
# 枚举 + 哈希表、枚举 + 位运算、哈希集合、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1763.Longest%20Nice%20Substring/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1763.%20Longest%20Nice%20Substring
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

# 解法 1 · 枚举 + 哈希表
# 美好子串要求每个出现的字母大小写都在。 $n$ 很小，可枚举全部子串。 固定左端 $i$，向右扩张并用集合记录字符；集合内每个字母的大小写都在且更长时更新答案。同长时保留先出现的那段。
# 时间复杂度 O(n^2C)，空间复杂度 O(C)。其中 n 为字符串 s 的长度，而 C 为字符集的大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1763.Longest%20Nice%20Substring/README.md
class SolutionV1:
    def longestNiceSubstring(self, s: str) -> str:
        n = len(s)
        ans = ''
        for i in range(n):
            ss = set()
            for j in range(i, n):
                # 样例 1 中的一步  s[0]="Y", j=0, ss=set() → ss={"Y"}。
                ss.add(s[j])
                if (
                    all(c.lower() in ss and c.upper() in ss for c in ss)
                    and len(ans) < j - i + 1
                ):
                    ans = s[i : j + 1]
        return ans

# 解法 2 · 枚举 + 位运算
# 方法一对每个窗口扫描集合判断大小写，多一个 $C$ 因子。字母只有 $26$ 对，可用两个位掩码分别记小写与大写，窗口合法当且仅当两掩码相等。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1763.Longest%20Nice%20Substring/README.md
class SolutionV2:
    def longestNiceSubstring(self, s: str) -> str:
        n = len(s)
        ans = ''
        for i in range(n):
            lower = upper = 0
            for j in range(i, n):
                if s[j].islower():
                    lower |= 1 << (ord(s[j]) - ord('a'))
                else:
                    upper |= 1 << (ord(s[j]) - ord('A'))
                if lower == upper and len(ans) < j - i + 1:
                    ans = s[i : j + 1]
        return ans

# 解法 3 · 哈希集合、前缀和
# 时间 O(nlog n) \to O(n^2)，空间 O(nlog n) \to O(n^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1763.%20Longest%20Nice%20Substring
class SolutionV3:
  def longestNiceSubstring(self, s: str) -> str:
    if len(s) < 2:
      return ''

    seen = set(s)

    for i, c in enumerate(s):
      # If both upper and lower case letters exists in the string, keep moving,
      # else take the erroneous character as a partition and check for its left
      # and right parts to be nice strings.
      if c.swapcase() not in seen:
        prefix = self.longestNiceSubstring(s[:i])
        suffix = self.longestNiceSubstring(s[i + 1:])
        return max(prefix, suffix, key=len)

    return s

Solution = SolutionV1
