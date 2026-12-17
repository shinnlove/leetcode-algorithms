# LeetCode 2697 · 字典序最小回文串 / Lexicographically Smallest Palindrome · Easy
# 配套笔记  ../LT_2697_双指针_字典序最小回文串.md
# 手算样例 1（参数列表 → 参考结果）  ["egcfe"] → "efcfe"
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1397
# https://leetcode.cn/problems/lexicographically-smallest-palindrome/
# 贪心 + 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2697.Lexicographically%20Smallest%20Palindrome/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2697.%20Lexicographically%20Smallest%20Palindrome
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

# 解法 1 · 贪心 + 双指针
# 只能把字母改小，且最终须为回文。两端应对称，字典序最小应取两端中的较小者同时写入。 $n ≤ 10^5$，双指针一次扫描即可，无需枚举改哪些位。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2697.Lexicographically%20Smallest%20Palindrome/README.md
class SolutionV1:
    def makeSmallestPalindrome(self, s: str) -> str:
        # 1. 样例 1 中的一步  s="egcfe" → cs=["e","g","c","f","e"]。
        cs = list(s)
        i, j = 0, len(s) - 1
        # 2. 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while i < j:
            cs[i] = cs[j] = min(cs[i], cs[j])
            i, j = i + 1, j - 1
        return "".join(cs)

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2697.%20Lexicographically%20Smallest%20Palindrome
class SolutionV2:
  def makeSmallestPalindrome(self, s: str) -> str:
    chars = list(s)
    i = 0
    j = len(s) - 1

    # 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
    while i < j:
      minChar = min(chars[i], chars[j])
      chars[i] = minChar
      chars[j] = minChar
      i += 1
      j -= 1

    return ''.join(chars)

Solution = SolutionV1
