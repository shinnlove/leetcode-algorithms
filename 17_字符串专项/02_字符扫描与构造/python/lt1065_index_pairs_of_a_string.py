# LeetCode 1065 · 字符串的索引对 / Index Pairs of a String · Easy
# 配套笔记  ../LT_1065_字符串专项_字符串的索引对.md
# 手算样例 1（参数列表 → 参考结果）  ["thestoryofleetcodeandme",["story","fleet","leetcode"]] → [[3,7],[9,13],[10,17]]
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1949
# https://leetcode.cn/problems/index-pairs-of-a-string/
# 暴力枚举、前缀树、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1065.Index%20Pairs%20of%20a%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/index-pairs-of-a-string.md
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

# 解法 1 · 暴力枚举
# 对 $text$ 每个子串查询是否落在单词表中。文本与单词都不长，把单词放入集合后枚举全部 $[i,j]$ 切片即可。 集合给出 $O(1)$ 平均查询，按下标序枚举自然有序。
# 文本长 n，词表总长 D，最长词 W。Trie 版 O(D+nW+输出数) 时间、O(D) 辅助；枚举子串切片核对最长 W 时最坏 O(nW²)，另计结果排序。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1065.Index%20Pairs%20of%20a%20String/README.md
class SolutionV1:
    def indexPairs(self, text: str, words: list[str]) -> list[list[int]]:
        words = set(words)
        # 样例 1 中的一步  text="thestoryofleetcodeandme" → n=23。
        n = len(text)
        return [
            [i, j] for i in range(n) for j in range(i, n) if text[i : j + 1] in words
        ]

# 解法 2 · 前缀树
# 枚举全部切片在文本较长时做许多失败查询。单词共享前缀时，从每个起点沿前缀树走，失配即可停止。 先把单词插入字典树，对每个 $i$ 从根向右延伸，遇到结束标记则记录 $[i,j]$。
# 文本长 n，词表总长 D，最长词 W。Trie 版 O(D+nW+输出数) 时间、O(D) 辅助；枚举子串切片核对最长 W 时最坏 O(nW²)，另计结果排序。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1065.Index%20Pairs%20of%20a%20String/README.md
class TrieV2:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, word):
        node = self
        for c in word:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV2()
            node = node.children[idx]
        node.is_end = True


class SolutionV2:
    def indexPairs(self, text: str, words: list[str]) -> list[list[int]]:
        trie = TrieV2()
        for w in words:
            trie.insert(w)
        n = len(text)
        ans = []
        for i in range(n):
            node = trie
            for j in range(i, n):
                idx = ord(text[j]) - ord('a')
                if node.children[idx] is None:
                    break
                node = node.children[idx]
                if node.is_end:
                    ans.append([i, j])
        return ans

# 解法 3 · 哈希集合
# 时间: O(m * k + n ^ 3) 空间: O(m * k)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/index-pairs-of-a-string.md
class SolutionV3:
    def indexPairs(self, text: str, words: List[str]) -> List[List[int]]:
        wordSet = set(words)
        n = len(text)
        res = []
        for i in range(n):
            for j in range(i, n):
                if text[i:j + 1] in wordSet:
                    res.append([i, j])
        return res

Solution = SolutionV1
