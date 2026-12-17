# LeetCode 616 · 给字符串添加加粗标签 / Add Bold Tag in String · Medium
# 配套笔记  ../LT_0616_Trie与字典检索_给字符串添加加粗标签.md
# 手算样例 1（参数列表 → 参考结果）  ["abcxyz123",["abc","123"]] → "<b>abc</b>xyz<b>123</b>"
# 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
# 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #975
# https://leetcode.cn/problems/add-bold-tag-in-string/
# 前缀树 + 区间合并、Mark Bold Characters
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0616.Add%20Bold%20Tag%20in%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-bold-tag-in-string.md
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

# 解法 1 · 前缀树 + 区间合并
# 从字符串每个起点沿Trie匹配，收集所有命中区间。起点扫描使区间天然按左端点排序；重叠或首尾相邻都必须合并，再统一插入加粗标签。 相似题目： - 1065. 字符串的索引对 - 758. 字符串中的加粗单词
# 文本长n、词典总长S、最长词长L、命中区间数M：时间O(S+nL+M)，空间O(128S+M+n)，包含Trie定长孩子数组和输出；128为固定字符集。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0616.Add%20Bold%20Tag%20in%20String/README.md
class TrieV1:
    def __init__(self):
        self.children = [None] * 128
        self.is_end = False

    def insert(self, word):
        node = self
        for c in word:
            # 1. 样例 1 中的一步  c="a" → idx=97。
            idx = ord(c)
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True


class SolutionV1:
    def addBoldTag(self, s: str, words: list[str]) -> str:
        trie = TrieV1()
        for w in words:
            trie.insert(w)
        n = len(s)
        pairs = []
        for i in range(n):
            node = trie
            for j in range(i, n):
                idx = ord(s[j])
                if node.children[idx] is None:
                    break
                node = node.children[idx]
                if node.is_end:
                    pairs.append([i, j])
        if not pairs:
            return s
        st, ed = pairs[0]
        t = []
        for a, b in pairs[1:]:
            if ed + 1 < a:
                t.append([st, ed])
                st, ed = a, b
            else:
                # 2. ed 是滚动维护的历史最大值。新候选 b 不能改进时保留原值。
                ed = max(ed, b)
        t.append([st, ed])

        ans = []
        i = j = 0
        while i < n:
            if j == len(t):
                ans.append(s[i:])
                break
            st, ed = t[j]
            if i < st:
                ans.append(s[i:st])
            ans.append('<b>')
            ans.append(s[st : ed + 1])
            ans.append('</b>')
            j += 1
            i = ed + 1

        return ''.join(ans)

# 解法 2 · Mark Bold Characters
# The key insight is that we need to track which characters should be bold, not which substrings. If we find all occurrences of each word in the string and mark every character position that falls within any match, we can then merge overlapping or adjacent bold regions naturally. We use a boolean array where each index corresponds to a character in the string. For every word, we find all its occurrences and mark the correspon…
# 时间: O(m · (n^2 · k - n · k^2)) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-bold-tag-in-string.md
class SolutionV2:
    def addBoldTag(self, s: str, words: List[str]) -> str:
        n = len(s)
        bold = [False] * n

        for word in words:
            start = s.find(word)
            while start != -1:
                for i in range(start, start + len(word)):
                    bold[i] = True

                start = s.find(word, start + 1)

        open_tag = "<b>"
        close_tag = "</b>"
        ans = []

        for i in range(n):
            if bold[i] and (i == 0 or not bold[i - 1]):
                ans.append(open_tag)

            ans.append(s[i])

            if bold[i] and (i == n - 1 or not bold[i + 1]):
                ans.append(close_tag)

        return "".join(ans)

Solution = SolutionV1



# 解法 3 · 散列表实现
# 时间 O(n * d * l), l is the average string length，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/add-bold-tag-in-string.cpp
# Time:  O(n * d * l), l is the average string length
# Space: O(n)

import collections
import functools


# 59ms
class SolutionV3(object):
    def addBoldTag(self, s, dict):
        """
        :type s: str
        :type dict: List[str]
        :rtype: str
        """
        lookup = [0] * len(s)
        for d in dict:
            pos = s.find(d)
            while pos != -1:
                lookup[pos:pos+len(d)] = [1] * len(d)
                pos = s.find(d, pos + 1)

        result = []
        for i in range(len(s)):
            if lookup[i] and (i == 0 or not lookup[i-1]):
                result.append("<b>")
            result.append(s[i])
            if lookup[i] and (i == len(s)-1 or not lookup[i+1]):
                result.append("</b>")
        return "".join(result)


