# LeetCode 648 · 单词替换 / Replace Words · Medium
# 配套笔记  ../LT_0648_Trie与字典检索_单词替换.md
# 手算样例 1（参数列表 → 参考结果）  [["cat","bat","rat"],"the cattle was rattled by the battery"] → "the cat was rat by the bat"
# 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
# 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1227
# https://leetcode.cn/problems/replace-words/
# 前缀树、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0648.Replace%20Words/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/648.%20Replace%20Words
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
# 句子中每个词要用词典里最短词根替换。对每个词扫描全部词根是 $O(\sum|dict||word|)$。 词根插入字典树，沿单词往下走，第一次碰到 $is\_end$ 即最短词根。所有词共享前缀比较。 我们可以使用前缀树来存储词典中的所有词根。定义前缀树节点类 $Trie$，其中包含一个长度为 $26$ 的数组 $children$ 来存储子节点，以及一个布尔变量 $is\_end$ 来标记是否为一个完整的词根。 对于每个词根，我们将其插入前缀树中。对于句子中的每个单词，我们在前缀树中搜索其最短的词根，如果找到了，则替换该单词，否则保持不变。
# 时间复杂度 O(n／w／ + L)，空间复杂度 O(n／w／)。其中 n 和 ／w／ 分别是词典中词根的数量和平均长度，而 L 是句子中单词的总长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0648.Replace%20Words/README.md
class TrieV1:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, w: str) -> None:
        node = self
        for c in w:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True

    def search(self, w: str) -> str:
        node = self
        for i, c in enumerate(w, 1):
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                return w
            node = node.children[idx]
            if node.is_end:
                return w[:i]
        return w


class SolutionV1:
    def replaceWords(self, dictionary: list[str], sentence: str) -> str:
        trie = TrieV1()
        for w in dictionary:
            trie.insert(w)
        return " ".join(trie.search(w) for w in sentence.split())

# 解法 2 · 逐项维护状态
# 词根总长度 D，句中词总长 S。Trie 版期望 O(D+S) 时间、O(D) 辅助，答案占 O(S)；若为每词枚举全部前缀并切片，需另计复制。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/648.%20Replace%20Words
class SolutionV2:
  def __init__(self):
    self.root = {}

  def insert(self, word: str) -> None:
    node = self.root
    for c in word:
      if c not in node:
        node[c] = {}
      node = node[c]
    node['word'] = word

  def search(self, word: str) -> str:
    node = self.root
    for c in word:
      if 'word' in node:
        return node['word']
      if c not in node:
        return word
      node = node[c]
    return word

  def replaceWords(self, dictionary: list[str], sentence: str) -> str:
    for word in dictionary:
      self.insert(word)

    words = sentence.split(' ')
    return ' '.join([self.search(word) for word in words])

Solution = SolutionV1



# 解法 3 · set
# 看了下给出的Note，发现并没有特别长，普通的方法应该就能搞定，不会超时。 下面的方法叫做Prefix Hash，对于python而言就是用了set的意思。
# 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/600-699/648.%20Replace%20Words%20%E5%8D%95%E8%AF%8D%E6%9B%BF%E6%8D%A2.md
class SolutionV3(object):
    def replaceWords(self, dict, sentence):
        """
        :type dict: List[str]
        :type sentence: str
        :rtype: str
        """
        rootset = set(dict)
        def replace(word):
            for i in range(len(word)):
                if word[:i] in rootset:
                    return word[:i]
            return word
        return ' '.join(map(replace, sentence.split()))
