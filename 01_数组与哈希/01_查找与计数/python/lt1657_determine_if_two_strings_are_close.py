# LeetCode 1657 · 确定两个字符串是否接近 / Determine if Two Strings Are Close · Medium
# 配套笔记  ../LT_1657_数组与哈希_确定两个字符串是否接近.md
# 字符集合必须相同，频数多重集相同。
# 手算样例 1（参数列表 → 参考结果）  ["abc","bca"] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #449
# https://leetcode.cn/problems/determine-if-two-strings-are-close/
# 计数 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1657.Determine%20if%20Two%20Strings%20Are%20Close/README.md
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

# 解法 1 · 计数 + 排序
# 操作一交换任意两字符，操作二把某种字母整体改成另一种。前者不改变字母集合与频次数组的多重集合，后者在字母集合不变时可以重排频次。 因此两串接近当且仅当字母种类相同，且频次排序后相等。 各做一次计数，比较键集合与排序后的值列表。 根据题目描述，两个字符串接近，需要同时满足以下两个条件： 1. 字符串 `word1` 和 `word2` 包含的字母种类必须相同； 1. 将字符串 `word1` 和 `word2` 的所有字符出现次数排序，得到的两个数组必须相同。 因此，我们可以先用数组或哈希表分别统计 `word1` 和 `word2` 中每种字母出现的次数，然后比较两者是否相同，不相同则提前返回 `false`。 否则，我们将对应的次数排序，然后依次比较对应位置的两个次数是否相同，不同则返回 `false`。 遍历结束，返回 `true`。
# 时间复杂度 O(m + n + C log C)，空间复杂度 O(C)。其中 m 和 n 分别为字符串 word1 和 word2 的长度，而 C 是字母种类。本题中 C=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1657.Determine%20if%20Two%20Strings%20Are%20Close/README.md
class SolutionV1:
    def closeStrings(self, word1: str, word2: str) -> bool:
        cnt1, cnt2 = Counter(word1), Counter(word2)
        return sorted(cnt1.values()) == sorted(cnt2.values()) and set(
            cnt1.keys()
        ) == set(cnt2.keys())

Solution = SolutionV1



# 解法 2 · 排序、哈希计数
# 与首解相比，省去哈希集合。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1657.%20Determine%20if%20Two%20Strings%20Are%20Close
class SolutionV2:
  def closeStrings(self, word1: str, word2: str) -> bool:
    if len(word1) != len(word2):
      return False

    count1 = collections.Counter(word1)
    count2 = collections.Counter(word2)
    if count1.keys() != count2.keys():
      return False

    return sorted(count1.values()) == sorted(count2.values())



# 解法 3 · 哈希计数、哈希集合
# 与首解相比，省去排序。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/determine-if-two-strings-are-close.cpp
# Time:  O(n)
# Space: O(1)

import collections


class SolutionV3(object):
    def closeStrings(self, word1, word2):
        """
        :type word1: str
        :type word2: str
        :rtype: bool
        """
        if len(word1) != len(word2):
            return False 
        
        cnt1, cnt2 = collections.Counter(word1), collections.Counter(word2)   # Reuse of keys
        return set(cnt1.keys()) == set(cnt2.keys()) and \
               collections.Counter(cnt1.values()) == collections.Counter(cnt2.values())
