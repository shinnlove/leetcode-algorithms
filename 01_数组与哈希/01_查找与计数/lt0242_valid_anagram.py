# LeetCode 242 · 有效的字母异位词 / Valid Anagram · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #123
# https://leetcode.cn/problems/valid-anagram/
# 计数、排序、哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0242.Valid%20Anagram/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-anagram.md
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

# 解法 1 · 计数
# 字母异位词当且仅当字符计数相同。长度不等则可立即否决。 统计 $s$ 的频次，再扫 $t$ 递减；若某字符减到负数则不是。 我们先判断两个字符串的长度是否相等，如果不相等，说明两个字符串中的字符肯定不同，返回 `false`。 否则，我们用哈希表或者一个长度为 $26$ 的数组来记录字符串 $s$ 中每个字符出现的次数，然后遍历另一个字符串 $t$，每遍历到一个字符，就将哈希表中对应的字符次数减一，如果减一后的次数小于 $0$，说明该字符在两个字符串中出现的次数不同，返回 `false`。如果遍历完两个字符串后，哈希表中的所有字符次数都为 $0$，说明两个字符串中的字符出现次数相同，返回 `true`。
# 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 是字符串的长度；而 C 是字符集的大小，本题中 C=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0242.Valid%20Anagram/README.md
class SolutionV1:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False
        cnt = Counter(s)
        for c in t:
            cnt[c] -= 1
            if cnt[c] < 0:
                return False
        return True

# 解法 2 · 排序
# If two strings are anagrams, they must contain exactly the same characters with the same frequencies. By sorting both strings, all characters will be arranged in a consistent order. If the two sorted strings are identical, then every character and its count match, which means the strings are anagrams.
# 时间: O(n log n + m log m) 空间: O(1) or O(n + m) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-anagram.md
class SolutionV2:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False

        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        return sorted(s) == sorted(t)

# 解法 3 · 哈希表
# If two strings are anagrams, they must use the same characters with the same frequencies. Instead of sorting, we can count how many times each character appears in both strings. By using two hash maps (or dictionaries), we track the frequency of every character in each string. If both frequency maps match exactly, then the strings contain the same characters with same frequencies, meaning they are anagrams.
# 时间: O(n + m) 空间: O(1) since we have at most 26 different characters.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/is-anagram.md
class SolutionV3:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False

        countS, countT = {}, {}

        for i in range(len(s)):
            countS[s[i]] = 1 + countS.get(s[i], 0)
            countT[t[i]] = 1 + countT.get(t[i], 0)
        return countS == countT

Solution = SolutionV1
