# LeetCode 524 · 通过删除字母匹配到字典里最长单词 / Longest Word in Dictionary through Deleting · Medium
# 配套笔记  ../LT_0524_双指针_通过删除字母匹配到字典里最长单词.md
# 手算样例 1（参数列表 → 参考结果）  ["abpcplea",["ale","apple","monkey","plea"]] → "apple"
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1999
# https://leetcode.cn/problems/longest-word-in-dictionary-through-deleting/
# 判断子序列
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0524.Longest%20Word%20in%20Dictionary%20through%20Deleting/README.md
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
# 要从字典里选一个可通过删除 $s$ 中字符得到的最长串，并列时取字典序最小。对 $s$ 的每个子序列查字典不现实。 反过来对字典中每个词判断它是否为 $s$ 的子序列，双指针一次扫描即可。同时用长度优先、字典序其次的规则维护当前最优。字典大小与词长均不大，总代价可接受。
# 时间复杂度 O(d(m + n))，空间复杂度 O(1)。其中 d 是字符串列表的长度，而 m 和 n 分别是字符串 s 的长度和字符串列表中字符串的平均长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0524.Longest%20Word%20in%20Dictionary%20through%20Deleting/README.md
class SolutionV1:
    def findLongestWord(self, s: str, dictionary: list[str]) -> str:
        def check(s: str, t: str) -> bool:
            m, n = len(s), len(t)
            i = j = 0
            while i < m and j < n:
                if s[i] == t[j]:
                    # 样例 1 中的一步  i=0 → i=1。
                    i += 1
                j += 1
            return i == m

        ans = ""
        for t in dictionary:
            if check(t, s) and (len(ans) < len(t) or (len(ans) == len(t) and ans > t)):
                ans = t
        return ans

Solution = SolutionV1



# 解法 2 · 排序
# 时间 O((d * l) * logd), l is the average length of words，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-word-in-dictionary-through-deleting.cpp
# Time:  O((d * l) * logd), l is the average length of words
# Space: O(1)

class SolutionV2(object):
    def findLongestWord(self, s, d):
        """
        :type s: str
        :type d: List[str]
        :rtype: str
        """
        d.sort(key = lambda x: (-len(x), x))
        for word in d:
            i = 0
            for c in s:
                if i < len(word) and word[i] == c:
                    i += 1
            if i == len(word):
                return word
        return ""

