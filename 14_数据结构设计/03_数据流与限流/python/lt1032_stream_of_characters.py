# LeetCode 1032 · 字符流 / Stream of Characters · Hard
# 配套笔记  ../LT_1032_数据结构设计_字符流.md
# 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
# 14_数据结构设计 / 03_数据流与限流 · 全局 #1124
# https://leetcode.cn/problems/stream-of-characters/
# 前缀树
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1032.Stream%20of%20Characters/README.md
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

# 解法 1 · 前缀树
# 每次查询都对历史字符流做一次多模式匹配， $q≤ 4× 10^4$ 且模式总长可观，朴素扫描会重复读同一后缀。询问的是「当前流是否以某个单词结尾」，因此应按后缀匹配。 把每个单词反转后插入前缀树，查询时从流的末尾往前走树。单词最长 $200$，故只需回看有限界长。 构造时建反向前缀树，查询把新字母追加到缓冲并在树上走至多 $201$ 步，遇到结束标记即成功。
# 时间复杂度方面，构造函数的时间复杂度为 O(L)，而 query 函数的时间复杂度为 O(M)。其中 L 为字符串数组 words 中所有字符串的长度之和，而 M 为字符串数组 words 中字符串的最大长度。空间复杂度 O(L)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1032.Stream%20of%20Characters/README.md
class TrieV1:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, w: str):
        node = self
        for c in w[::-1]:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True

    def search(self, w: list[str]) -> bool:
        node = self
        for c in w[::-1]:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                return False
            node = node.children[idx]
            if node.is_end:
                return True
        return False


class StreamCheckerV1:
    def __init__(self, words: list[str]):
        self.trie = TrieV1()
        self.cs = []
        self.limit = 201
        for w in words:
            self.trie.insert(w)

    def query(self, letter: str) -> bool:
        self.cs.append(letter)
        return self.trie.search(self.cs[-self.limit :])


# Your StreamCheckerV1 object will be instantiated and called as such:
# obj = StreamCheckerV1(words)
# param_1 = obj.query(letter)

StreamChecker = StreamCheckerV1
