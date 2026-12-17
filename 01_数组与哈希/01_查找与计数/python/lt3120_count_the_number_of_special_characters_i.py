# LeetCode 3120 · 统计特殊字母的数量 I / Count the Number of Special Characters I · Easy
# 配套笔记  ../LT_3120_数组与哈希_统计特殊字母的数量_I.md
# 手算样例 1（参数列表 → 参考结果）  ["aaAbcBC"] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #998
# https://leetcode.cn/problems/count-the-number-of-special-characters-i/
# 哈希表或数组、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3120.Count%20the%20Number%20of%20Special%20Characters%20I/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3120.%20Count%20the%20Number%20of%20Special%20Characters%20I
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

# 解法 1 · 哈希表或数组
# 特殊字母指同一字母的大小写均出现过。若对每个字母再扫一遍原串，重复访问达 $O(n|\Sigma|)$。 只需知道每个字符是否出现，集合一次扫描即可回答全部 $26$ 对查询。 因此先把 $word$ 放入集合，再枚举 `a`/`A` 至 `z`/`Z`，大小写同时存在则计数加一。
# 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 word 的长度；而 ／\Sigma／ 为字符集大小，本题中 ／\Sigma／ ≤ 128。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3120.Count%20the%20Number%20of%20Special%20Characters%20I/README.md
class SolutionV1:
    def numberOfSpecialChars(self, word: str) -> int:
        # 样例 1 中的一步  word="aaAbcBC" → s={"C","a","b","c","B","A"}。
        s = set(word)
        return sum(a in s and b in s for a, b in zip(ascii_lowercase, ascii_uppercase))

# 解法 2 · 哈希计数
# 先从 lower[c] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
# 时间 O(n)，空间 O(26) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3120.%20Count%20the%20Number%20of%20Special%20Characters%20I
class SolutionV2:
  def numberOfSpecialChars(self, word: str) -> int:
    lower = collections.defaultdict(bool)
    upper = collections.defaultdict(bool)

    for c in word:
      if c.islower():
        lower[c] = True
      else:
        upper[c] = True

    return sum(lower[a] and upper[b]
               for a, b in zip(string.ascii_lowercase,
                               string.ascii_uppercase))

Solution = SolutionV1



# 解法 3 · 哈希表
# 时间 O(n + 26)，空间 O(26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-the-number-of-special-characters-i.cpp
# Time:  O(n + 26)
# Space: O(26)

import itertools


# hash table
class SolutionV3(object):
    def numberOfSpecialChars(self, word):
        """
        :type word: str
        :rtype: int
        """
        lookup1 = [False]*26
        lookup2 = [False]*26
        for x in word:
            if x.islower():
                lookup1[ord(x)-ord('a')] = True
            else:
                lookup2[ord(x)-ord('A')] = True
        return sum(x == y == True for x, y in zip(lookup1, lookup2))
