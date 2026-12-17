# LeetCode 642 · 设计搜索自动补全系统 / Design Search Autocomplete System · Hard
# 配套笔记  ../LT_0642_数据结构设计_设计搜索自动补全系统.md
# 自测  先建立一个已有条目，再尝试访问不存在的分支。确认只读操作不会意外创建新条目。
# 14_数据结构设计 / 04_索引与文件系统 · 全局 #533
# https://leetcode.cn/problems/design-search-autocomplete-system/
# Trie、Optimize with 堆
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-search-autocomplete-system.md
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

# 解法 1 · Trie
# Autocomplete works by finding sentences that share a common prefix with what the user has typed so far. A trie is ideal for prefix-based lookups. We build a trie where each node stores all sentences that pass through it along with their frequencies. As the user types, we walk down the trie character by character. At any node, we have direct access to all matching sentences and can sort them by frequency (highest first) and …
# 时间: O(n · k + m · (n + \frac{m}{k}) · log(n + \frac{m}{k})) 空间: O(k · (n · k + m))
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-search-autocomplete-system.md
class TrieNodeV1:
    def __init__(self):
        self.children = {}
        self.sentences = defaultdict(int)

class AutocompleteSystemV1:
    def __init__(self, sentences: List[str], times: List[int]):
        self.root = TrieNodeV1()
        for sentence, count in zip(sentences, times):
            self.add_to_trie(sentence, count)

        self.curr_sentence = []
        self.curr_node = self.root
        self.dead = TrieNodeV1()

    def input(self, c: str) -> List[str]:
        if c == "#":
            curr_sentence = "".join(self.curr_sentence)
            self.add_to_trie(curr_sentence, 1)
            self.curr_sentence = []
            self.curr_node = self.root
            return []

        self.curr_sentence.append(c)
        if c not in self.curr_node.children:
            self.curr_node = self.dead
            return []

        self.curr_node = self.curr_node.children[c]
        sentences = self.curr_node.sentences
        sorted_sentences = sorted(sentences.items(), key = lambda x: (-x[1], x[0]))

        ans = []
        for i in range(min(3, len(sorted_sentences))):
            ans.append(sorted_sentences[i][0])

        return ans

    def add_to_trie(self, sentence, count):
        node = self.root
        for c in sentence:
            if c not in node.children:
                node.children[c] = TrieNodeV1()
            node = node.children[c]
            node.sentences[sentence] += count

# 解法 2 · Optimize with 堆
# Sorting all matching sentences every time is expensive when there are many matches. Since we only need the top 3 results, we can use a heap to find them more efficiently. By building a min-heap of size 3, we process each sentence once and keep only the best candidates. In languages with linear-time heapify (like Python's `heapq.nsmallest`), this gives a performance boost over full sorting.
# 时间: O(n · k + m · (n + \frac{m}{k})) 空间: O(k · (n · k + m))
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-search-autocomplete-system.md
class TrieNodeV2:
    def __init__(self):
        self.children = {}
        self.sentences = defaultdict(int)

class AutocompleteSystemV2:
    def __init__(self, sentences: List[str], times: List[int]):
        self.root = TrieNodeV2()
        for sentence, count in zip(sentences, times):
            self.add_to_trie(sentence, count)

        self.curr_sentence = []
        self.curr_node = self.root
        self.dead = TrieNodeV2()

    def input(self, c: str) -> List[str]:
        if c == "#":
            curr_sentence = "".join(self.curr_sentence)
            self.add_to_trie(curr_sentence, 1)
            self.curr_sentence = []
            self.curr_node = self.root
            return []

        self.curr_sentence.append(c)
        if c not in self.curr_node.children:
            self.curr_node = self.dead
            return []

        self.curr_node = self.curr_node.children[c]
        items = [(val, key) for key, val in self.curr_node.sentences.items()]
        ans = heapq.nsmallest(3, items)
        return [item[1] for item in ans]

    def add_to_trie(self, sentence, count):
        node = self.root
        for c in sentence:
            if c not in node.children:
                node.children[c] = TrieNodeV2()
            node = node.children[c]
            node.sentences[sentence] -= count

AutocompleteSystem = AutocompleteSystemV1



# 解法 3 · 前缀树 + 排序/优先队列
# 以 dfs(node) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 每次输入一个字符，要返回当前前缀下热度最高的三句。对全部句子做前缀扫描，句子数与长度都会让延迟变大。 字典树节点记下句子与热度；`input` 沿当前前缀走到节点后 DFS 收集子树，按 $(-\text{热度}, \text{字典序})$ 排序取前三。`#` 把刚输入的句子写回树中。
# 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0642.Design%20Search%20Autocomplete%20System/README.md
class TrieV3:
    def __init__(self):
        self.children = [None] * 27
        self.v = 0
        self.w = ''

    def insert(self, w, t):
        node = self
        for c in w:
            idx = 26 if c == ' ' else ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV3()
            node = node.children[idx]
        node.v += t
        node.w = w

    def search(self, pref):
        node = self
        for c in pref:
            idx = 26 if c == ' ' else ord(c) - ord('a')
            if node.children[idx] is None:
                return None
            node = node.children[idx]
        return node


class AutocompleteSystemV3:
    def __init__(self, sentences: list[str], times: list[int]):
        self.trie = TrieV3()
        for a, b in zip(sentences, times):
            self.trie.insert(a, b)
        self.t = []

    def input(self, c: str) -> list[str]:
        def dfs(node):
            if node is None:
                return
            if node.v:
                res.append((node.v, node.w))
            for nxt in node.children:
                dfs(nxt)

        if c == '#':
            s = ''.join(self.t)
            self.trie.insert(s, 1)
            self.t = []
            return []

        res = []
        self.t.append(c)
        node = self.trie.search(''.join(self.t))
        if node is None:
            return res
        dfs(node)
        res.sort(key=lambda x: (-x[0], x[1]))
        return [v[1] for v in res[:3]]


# Your AutocompleteSystemV3 object will be instantiated and called as such:
# obj = AutocompleteSystemV3(sentences, times)
# param_1 = obj.input(c)
