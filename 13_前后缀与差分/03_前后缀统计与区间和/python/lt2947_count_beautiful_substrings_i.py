# LeetCode 2947 · 统计美丽子字符串 I / Count Beautiful Substrings I · Medium
# 配套笔记  ../LT_2947_前后缀与差分_统计美丽子字符串_I.md
# 手算样例 1（参数列表 → 参考结果）  ["baeyh",2] → 2
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1670
# https://leetcode.cn/problems/count-beautiful-substrings-i/
# 枚举、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2947.Count%20Beautiful%20Substrings%20I/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2947.%20Count%20Beautiful%20Substrings%20I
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

# 解法 1 · 枚举
# 美丽子串元辅音个数相等且乘积能被 $k$ 整除。 $n ≤ 1000$，枚举左右端点并维护元音计数即可，辅音数为长度减元音。 每次判断两个条件，总时间 $O(n^2)$。无需前缀哈希。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2947.Count%20Beautiful%20Substrings%20I/README.md
class SolutionV1:
    def beautifulSubstrings(self, s: str, k: int) -> int:
        n = len(s)
        vs = set("aeiou")
        ans = 0
        for i in range(n):
            vowels = 0
            for j in range(i, n):
                vowels += s[j] in vs
                # 1. 样例 1 中的一步  j=0, i=0, vowels=0 → consonants=1。
                consonants = j - i + 1 - vowels
                if vowels == consonants and vowels * consonants % k == 0:
                    # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 1
        return ans

# 解法 2 · 哈希计数
# 时间 O(／s／ + k)，空间 O(／s／ + k)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2947.%20Count%20Beautiful%20Substrings%20I
class SolutionV2:
  def beautifulSubstrings(self, s: str, k: int) -> int:
    VOWELS = 'aeiou'
    root = self._getRoot(k)
    ans = 0
    vowels = 0
    vowelsMinusConsonants = 0
    # {(vowels, vowelsMinusConsonants): count}
    prefixCount = collections.Counter({(0, 0): 1})

    for c in s:
      if c in VOWELS:
        vowelsMinusConsonants += 1
        vowels = (vowels + 1) % root
      else:
        vowelsMinusConsonants -= 1
      ans += prefixCount[(vowels, vowelsMinusConsonants)]
      prefixCount[(vowels, vowelsMinusConsonants)] += 1

    return ans

  def _getRoot(self, k: int) -> int:
    for i in range(1, k + 1):
      if i * i % k == 0:
        return i

Solution = SolutionV1



# 解法 3 · 数论, 前缀和, 频数表
# 时间 O(n + sqrt(k))，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-beautiful-substrings-i.cpp
# Time:  O(n + sqrt(k))
# Space: O(n)

# number theory, prefix sum, freq table
class SolutionV3(object):
    def beautifulSubstrings(self, s, k):
        """
        :type s: str
        :type k: int
        :rtype: int
        """
        VOWELS = set("aeiou")
        prefix = [0]*(len(s)+1)
        for i in range(len(s)):
            prefix[i+1] = prefix[i]+(+1 if s[i] in VOWELS else -1)
        new_k = 1
        x = k
        for i in range(2, k+1):
            if i*i > k:
                break
            cnt = 0
            while x%i == 0:
                x //= i
                # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
            if cnt:
                new_k *= i**((cnt+1)//2+int(i == 2))
        if x != 1:
            new_k *= x**((1+1)//2+int(x == 2))
        cnt = collections.Counter()
        result = 0
        for i, p in enumerate(prefix):
            result += cnt[p, i%new_k]
            # 2. cnt 以 p, i%new_k 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[p, i%new_k] += 1
        return result
    

