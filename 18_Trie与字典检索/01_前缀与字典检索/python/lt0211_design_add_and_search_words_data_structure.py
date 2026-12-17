# LeetCode 211 · 添加与搜索单词 - 数据结构设计 / Design Add and Search Words Data Structure · Medium
# 配套笔记  ../LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md
# 点可以匹配任意字母，需要分支 DFS。
# 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
# 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #136
# https://leetcode.cn/problems/design-add-and-search-words-data-structure/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0211.Design%20Add%20and%20Search%20Words%20Data%20Structure/README.md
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

# 解法 1 · Trie 分支搜索通配符
# 精确匹配可用哈希表，但模式中的 $.$ 可代表任一字母，按词枚举无法高效处理通配。单词由小写字母构成，适合前缀树。 添加时沿 $26$ 叉路径建结点；搜索遇到普通字符则走固定边，遇到 $.$ 则对所有非空孩子分支，终点需为词尾。
# 长度 L 的单词插入 O(L)，一次搜索访问的 Trie 节点数记 Vq，时间 O(26Vq)，递归栈 O(L)。整树空间与所有单词的总长度成正比。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0211.Design%20Add%20and%20Search%20Words%20Data%20Structure/README.md
class TrieV1:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False


class WordDictionaryV1:
    def __init__(self):
        self.trie = TrieV1()

    def addWord(self, word: str) -> None:
        node = self.trie
        for c in word:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True

    def search(self, word: str) -> bool:
        def search(word, node):
            for i in range(len(word)):
                c = word[i]
                idx = ord(c) - ord('a')
                if c != '.' and node.children[idx] is None:
                    return False
                if c == '.':
                    for child in node.children:
                        if child is not None and search(word[i + 1 :], child):
                            return True
                    return False
                node = node.children[idx]
            return node.is_end

        return search(word, self.trie)


# Your WordDictionaryV1 object will be instantiated and called as such:
# obj = WordDictionaryV1()
# obj.addWord(word)
# param_2 = obj.search(word)

WordDictionary = WordDictionaryV1
