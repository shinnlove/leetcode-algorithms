# LeetCode 745 · 前缀和后缀搜索 / Prefix and Suffix Search · Hard
# 配套笔记  ../LT_0745_数据结构设计_前缀和后缀搜索.md
# 手算样例 1（参数列表 → 参考结果）  [["WordFilter","f"],[[["apple"]],["a","e"]]] → [null,0]
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1728
# https://leetcode.cn/problems/prefix-and-suffix-search/
# 暴力哈希、哈希表、Trie
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0745.Prefix%20and%20Suffix%20Search/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/prefix-and-suffix-search.md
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

# 解法 1 · 暴力哈希
# 询问同时匹配前缀与后缀的最大下标。词长不超过 $7$，词数与询问均为 $10^4$，把每个词的全部前缀–后缀对预先存起来，询问即可 $O(1)$。 后出现的词下标更大，按顺序覆盖哈希表即可保留最大下标。空前缀、空后缀也要存，以支持整词匹配的边界。 键为 $(pref,suff)$，值为下标。 $f$ 查表，缺失返回 $-1$。
# N 个词，最大词长 L。枚举前后缀对有 O(NL²) 个键，计入构造与保存字符串，预处理时间与空间上界 O(NL³)。查询按键长 O(前缀长+后缀长)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0745.Prefix%20and%20Suffix%20Search/README.md
class WordFilterV1:
    def __init__(self, words: list[str]):
        self.d = {}
        for k, w in enumerate(words):
            n = len(w)
            for i in range(n + 1):
                a = w[:i]
                for j in range(n + 1):
                    b = w[j:]
                    self.d[(a, b)] = k

    def f(self, pref: str, suff: str) -> int:
        return self.d.get((pref, suff), -1)


# Your WordFilterV1 object will be instantiated and called as such:
# obj = WordFilterV1(words)
# param_1 = obj.f(pref,suff)

# 解法 2 · 哈希表
# We can precompute all possible prefix-suffix combinations for each word during initialization. By concatenating every prefix with every suffix using a special delimiter (like `$`), we store the word's index in a hash map. During queries, we simply look up the combined key. This trades space for speed, making queries extremely fast.
# 时间: 空间: O(n * m ^ 3)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/prefix-and-suffix-search.md
class WordFilterV2:

    def __init__(self, words: List[str]):
        self.mp = {}
        for i, w in enumerate(words):
            for j in range(len(w)):
                pref = w[:j + 1]
                for k in range(len(w)):
                    cur = pref + "$" + w[k:]
                    self.mp[cur] = i

    def f(self, pref: str, suff: str) -> int:
        s = pref + "$" + suff
        if s not in self.mp:
            return -1

        return self.mp[s]

# 解法 3 · Trie
# A Trie is ideal for prefix matching, but we also need suffix matching. The trick is to insert modified strings that encode both. For each word, we insert all rotations of the form `suffix + "{" + prefix` into the Trie. The character `{` is chosen because it comes right after `z` in ASCII, giving us a unique separator. When querying, we search for `suff + "{" + pref`, which finds words matching both conditions simultaneously.
# 时间: 空间: O(n * m ^ 3)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/prefix-and-suffix-search.md
class TrieNodeV3:
    def __init__(self):
        self.children = [None] * 27
        self.index = -1

class TrieV3:
    def __init__(self):
        self.root = TrieNodeV3()

    def addWord(self, w, i):
        cur = self.root
        for ch in w:
            c = ord(ch) - ord('a')
            if not cur.children[c]:
                cur.children[c] = TrieNodeV3()
            cur = cur.children[c]
        cur.index = i

    def search(self, w):
        cur = self.root
        for ch in w:
            c = ord(ch) - ord('a')
            if not cur.children[c]:
                return -1
            cur = cur.children[c]
        return cur.index

class WordFilterV3:
    def __init__(self, words: List[str]):
        self.trie = TrieV3()
        self.CHAR = '{'
        for i, w in enumerate(words):
            w_len = len(w)
            for j in range(w_len):
                suffix = w[j:]
                for k in range(w_len + 1):
                    prefix = w[:k]
                    self.trie.addWord(suffix + self.CHAR + prefix, i)

    def f(self, pref: str, suff: str) -> int:
        return self.trie.search(suff + self.CHAR + pref)

WordFilter = WordFilterV1
