# LeetCode 2062 · 统计字符串中的元音子字符串 / Count Vowel Substrings of a String · Easy
# 配套笔记  ../LT_2062_数组与哈希_统计字符串中的元音子字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["aeiouu"] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1432
# https://leetcode.cn/problems/count-vowel-substrings-of-a-string/
# 暴力枚举 + 哈希表、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2062.Count%20Vowel%20Substrings%20of%20a%20String/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2062.%20Count%20Vowel%20Substrings%20of%20a%20String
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

# 解法 1 · 暴力枚举 + 哈希表
# $n ≤ 100$，子串 $O(n^2)$ 可全部检查。元音子串须只含元音且五种都出现。固定左端向右扩，遇辅音则该左端结束；越界集合大小为 $5$ 时计一。 哈希集合维护当前窗口出现过的元音。
# 时间复杂度 O(n^2)，空间复杂度 O(C)。其中 n 为字符串 word 的长度；而 C 为字符集大小，本题中 C=5。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2062.Count%20Vowel%20Substrings%20of%20a%20String/README.md
class SolutionV1:
    def countVowelSubstrings(self, word: str) -> int:
        s = set("aeiou")
        ans, n = 0, len(word)
        for i in range(n):
            t = set()
            for c in word[i:]:
                if c not in s:
                    break
                # 样例 1 中的一步  c="a", t=set() → t={"a"}。
                t.add(c)
                ans += len(t) == 5
        return ans

# 解法 2 · 哈希计数
# 时间 O(n)，空间 O(26) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2062.%20Count%20Vowel%20Substrings%20of%20a%20String
class SolutionV2:
  def countVowelSubstrings(self, word: str) -> int:
    VOWELS = 'aeiou'

    def countVowelSubstringsAtMost(goal: int) -> int:
      ans = 0
      k = goal
      count = collections.Counter()

      l = 0
      for r, c in enumerate(word):
        if c not in VOWELS:  # Fresh start.
          l = r + 1
          k = goal
          count = collections.Counter()
          continue
        # 1. count 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        count[c] += 1
        if count[c] == 1:
          k -= 1
        while k == -1:
          # 2. count 以 word[l] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
          count[word[l]] -= 1
          if count[word[l]] == 0:
            k += 1
          l += 1
        ans += r - l + 1  # s[l..r], s[l + 1..r], ..., s[r]

      return ans

    return countVowelSubstringsAtMost(5) - countVowelSubstringsAtMost(4)

Solution = SolutionV1



# 解法 3 · 哈希计数、哈希集合
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-vowel-substrings-of-a-string.cpp
# Time:  O(n)
# Space: O(1)

import collections


class SolutionV3(object):
    def countVowelSubstrings(self, word):
        """
        :type word: str
        :rtype: int
        """
        VOWELS = set("aeiou")
        k = 5
        def atLeastK(word, k):
            cnt = collections.Counter()
            result = left = right = 0
            for i, c in enumerate(word):
                if c not in VOWELS:
                    cnt = collections.Counter()
                    left = right = i+1
                    continue
                # 1. cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[c] += 1
                while len(cnt) > k-1:
                    # 2. cnt 以 word[right] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    cnt[word[right]] -= 1
                    if not cnt[word[right]]:
                        del cnt[word[right]]
                    right += 1
                result += right-left
            return result

        return atLeastK(word, k)


# Time:  O(n)
# Space: O(1)
import collections


