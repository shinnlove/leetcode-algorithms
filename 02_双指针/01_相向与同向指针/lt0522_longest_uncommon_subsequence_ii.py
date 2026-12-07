# LeetCode 522 · 最长特殊序列 II / Longest Uncommon Subsequence II · Medium
# 02_双指针 / 01_相向与同向指针 · 全局 #1683
# https://leetcode.cn/problems/longest-uncommon-subsequence-ii/
# 判断子序列、排序、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0522.Longest%20Uncommon%20Subsequence%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/522.%20Longest%20Uncommon%20Subsequence%20II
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

# 解法 1 · 判断子序列
# 多串情形下，较长串仍可能是另一串的子序列，不能再只比长度。 $n ≤ 50$ 且串长短，枚举每个串判断它是否为其余串的子序列是可行的。 双指针检查 $s$ 是否为 $t$ 的子序列。若某个 $s$ 不是任何其他串的子序列，它就是独有的，用其长度更新答案。全部都是别人的子序列则返回 $-1$。
# 时间复杂度 O(n^2m)，空间复杂度 O(1)。其中 n 是字符串列表的长度，而 m 是字符串的平均长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0522.Longest%20Uncommon%20Subsequence%20II/README.md
class SolutionV1:
    def findLUSlength(self, strs: list[str]) -> int:
        def check(s: str, t: str):
            i = j = 0
            while i < len(s) and j < len(t):
                if s[i] == t[j]:
                    i += 1
                j += 1
            return i == len(s)

        ans = -1
        for i, s in enumerate(strs):
            for j, t in enumerate(strs):
                if i != j and check(s, t):
                    break
            else:
                ans = max(ans, len(s))
        return ans

# 解法 2 · 排序、哈希集合
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n^2\ell), 其中 n = ／strs／ and \ell = max(／strs[i]／)，空间 O(\Sigma ／strs[i]／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/522.%20Longest%20Uncommon%20Subsequence%20II
class SolutionV2:
  def findLUSlength(self, strs: list[str]) -> int:
    def isSubsequence(a: str, b: str) -> bool:
      i = 0
      j = 0

      while i < len(a) and j < len(b):
        if a[i] == b[j]:
          i += 1
        j += 1

      return i == len(a)

    seen = set()
    duplicates = set()

    for s in strs:
      if s in seen:
        duplicates.add(s)
      seen.add(s)

    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    strs.sort(key=lambda x: -len(x))

    for i in range(len(strs)):
      if strs[i] in duplicates:
        continue
      isASubsequence = False
      for j in range(i):
        isASubsequence |= isSubsequence(strs[i], strs[j])
      if not isASubsequence:
        return len(strs[i])

    return -1

Solution = SolutionV1



# 解法 3 · 排序
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(l * n^2)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-uncommon-subsequence-ii.cpp
# Time:  O(l * n^2)
# Space: O(1)

class SolutionV3(object):
    def findLUSlength(self, strs):
        """
        :type strs: List[str]
        :rtype: int
        """
        def isSubsequence(a, b):
            i = 0
            for j in range(len(b)):
                if i >= len(a):
                    break
                if a[i] == b[j]:
                    i += 1
            return i == len(a)

        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        strs.sort(key=len, reverse=True)
        for i in range(len(strs)):
            all_of = True
            for j in range(len(strs)):
                if len(strs[j]) < len(strs[i]):
                    break
                if i != j and isSubsequence(strs[i], strs[j]):
                    all_of = False
                    break
            if all_of:
                return len(strs[i])
        return -1

