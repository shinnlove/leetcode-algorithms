# LeetCode 3121 · 统计特殊字母的数量 II / Count the Number of Special Characters II · Medium
# 配套笔记  ../LT_3121_数组与哈希_统计特殊字母的数量_II.md
# 手算样例 1（参数列表 → 参考结果）  ["aaAbcBC"] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1275
# https://leetcode.cn/problems/count-the-number-of-special-characters-ii/
# 哈希表或数组、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3121.Count%20the%20Number%20of%20Special%20Characters%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3121.%20Count%20the%20Number%20of%20Special%20Characters%20II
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
# 先从 first[c] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
# 本题还要求全部小写出现都在该字母首次大写之前。只判断存在性会把后出现的小写误算进去。 每个字母只需比较「最后一次小写」与「第一次大写」的下标。一次遍历即可记下这两个位置。 为此维护 $first$ 与 $last$，再枚举 $26$ 对字母，当 $last[a]$ 存在、 $first[A]$ 存在且前者更左时计入答案。
# 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 word 的长度；而 ／\Sigma／ 为字符集大小，本题中 ／\Sigma／ ≤ 128。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3121.Count%20the%20Number%20of%20Special%20Characters%20II/README.md
class SolutionV1:
    def numberOfSpecialChars(self, word: str) -> int:
        first, last = {}, {}
        for i, c in enumerate(word):
            if c not in first:
                first[c] = i
            # 样例 1 中的一步  c="a", i=1 → last["a"]=1。
            last[c] = i
        return sum(
            a in last and b in first and last[a] < first[b]
            for a, b in zip(ascii_lowercase, ascii_uppercase)
        )

# 解法 2 · 哈希计数
# 先从 upper[c] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
# 时间 O(n)，空间 O(26) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3121.%20Count%20the%20Number%20of%20Special%20Characters%20II
class SolutionV2:
  def numberOfSpecialChars(self, word: str) -> int:
    lower = collections.defaultdict(bool)
    upper = collections.defaultdict(bool)

    for c in word:
      if c.islower():
        lower[c] = not upper[c.upper()]
      else:
        upper[c] = True

    return sum(lower[a] and upper[b]
               for a, b in zip(string.ascii_lowercase,
                               string.ascii_uppercase))

Solution = SolutionV1



# 解法 3 · 哈希表
# 时间 O(n + 26)，空间 O(26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-the-number-of-special-characters-ii.cpp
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
        lookup1 = [len(word)]*26
        lookup2 = [-1]*26
        for i, x in enumerate(word):
            if x.islower():
                lookup1[ord(x)-ord('a')] = i
            elif lookup2[ord(x)-ord('A')] == -1:
                lookup2[ord(x)-ord('A')] = i
        return sum(x < y for x, y in zip(lookup1, lookup2))
