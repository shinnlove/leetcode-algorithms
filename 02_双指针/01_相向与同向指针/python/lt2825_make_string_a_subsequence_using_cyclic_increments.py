# LeetCode 2825 · 循环增长使字符串子序列等于另一个字符串 / Make String a Subsequence Using Cyclic Increments · Medium
# 配套笔记  ../LT_2825_双指针_循环增长使字符串子序列等于另一个字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["abc","ad"] → true
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1404
# https://leetcode.cn/problems/make-string-a-subsequence-using-cyclic-increments/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2825.Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2825.%20Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments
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

# 解法 1 · 双指针
# $str2$ 须成为 $str1$ 的子序列，且每位至多做一次循环加一。从左到右扫描 $str1$，若当前字符或其后继等于 $str2$ 的待匹配位则推进指针；指针走完即成功。
# 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是字符串 str1 和 str2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2825.Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments/README.md
class SolutionV1:
    def canMakeSubsequence(self, str1: str, str2: str) -> bool:
        i = 0
        for c in str1:
            d = "a" if c == "z" else chr(ord(c) + 1)
            if i < len(str2) and str2[i] in (c, d):
                # 样例 1 中的一步  i=0 → i=1。
                i += 1
        return i == len(str2)

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2825.%20Make%20String%20a%20Subsequence%20Using%20Cyclic%20Increments
class SolutionV2:
  def canMakeSubsequence(self, str1: str, str2: str) -> bool:
    i = 0  # str2's index

    for c in str1:
      if c == str2[i] or chr(
              ord('a') + (ord(c) - ord('a') + 1) % 26) == str2[i]:
        i += 1
        if i == len(str2):
          return True

    return False

Solution = SolutionV1
