# LeetCode 676 · 实现一个魔法字典 / Implement Magic Dictionary · Medium
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1609
# https://leetcode.cn/problems/implement-magic-dictionary/
# 前缀树 + DFS、哈希表、字典树
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0676.Implement%20Magic%20Dictionary/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/676.%20Implement%20Magic%20Dictionary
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

# 解法 1 · 前缀树 + DFS
# 查询须与词典中某词恰好差一个字母。对每个查询扫全部词，词数与长度乘积在多次查询时偏大。 词插入字典树。搜索时 DFS：能沿原字母走则先走；尚未改过则可改走别的孩子并把 $diff$ 置 $1$。结束时 $diff$ 必须恰为 $1$ 且在词尾。
# 时间复杂度 O(nl + ql／\Sigma／)，空间复杂度 O(nl)。其中 n 和 l 分别是字典中的单词数量和单词的平均长度，而 q 是搜索的单词数量。另外 ／\Sigma／ 表示字符集的大小，这里字符集为小写英文字母，因此 ／\Sigma／=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0676.Implement%20Magic%20Dictionary/README.md
class TrieV1:
    __slots__ = "children", "is_end"

    def __init__(self):
        self.children: list[Optional[TrieV1]] = [None] * 26
        self.is_end = False

    def insert(self, w: str) -> None:
        node = self
        for c in w:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True

    def search(self, w: str) -> bool:
        def dfs(i: int, node: Optional[TrieV1], diff: int) -> bool:
            if i == len(w):
                return diff == 1 and node.is_end
            j = ord(w[i]) - ord("a")
            if node.children[j] and dfs(i + 1, node.children[j], diff):
                return True
            return diff == 0 and any(
                node.children[k] and dfs(i + 1, node.children[k], 1)
                for k in range(26)
                if k != j
            )

        return dfs(0, self, 0)


class MagicDictionaryV1:
    def __init__(self):
        self.trie = TrieV1()

    def buildDict(self, dictionary: list[str]) -> None:
        for w in dictionary:
            self.trie.insert(w)

    def search(self, searchWord: str) -> bool:
        return self.trie.search(searchWord)


# Your MagicDictionaryV1 object will be instantiated and called as such:
# obj = MagicDictionaryV1()
# obj.buildDict(dictionary)
# param_2 = obj.search(searchWord)

# 解法 2 · 哈希表
# 沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。
# 时间 Constructor: O(1) buildDict(dictionary: list[str]): O(\Sigma ／dictionary[i]／^2) search(searchWord: str): O(／searchWord／^2)，空间 O(\Sigma ／dictionary[i]／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/676.%20Implement%20Magic%20Dictionary
class TrieNodeV2:
  def __init__(self):
    self.children: dict[str, TrieNodeV2] = {}
    self.isWord = False


class MagicDictionaryV2:
  def __init__(self):
    self.root = TrieNodeV2()

  def buildDict(self, dictionary: list[str]) -> None:
    for word in dictionary:
      self._insert(word)

  def search(self, searchWord: str) -> bool:
    node: TrieNodeV2 = self.root
    for i, c in enumerate(searchWord):
      for letter in string.ascii_lowercase:
        if letter == c:
          continue
        if letter not in node.children:
          continue
        child = node.children[letter]
        # Replace the searchWord[i] with `letter`, then check if
        # searchWord[i + 1..n) matches `child`.
        if self._find(child, searchWord, i + 1):
          return True
      if c not in node.children:
        return False
      node = node.children[c]
    return False

  def _insert(self, word: str) -> None:
    node: TrieNodeV2 = self.root
    for c in word:
      node = node.children.setdefault(c, TrieNodeV2())
    node.isWord = True

  def _find(self, node: TrieNodeV2, word: str, i: int) -> bool:
    for c in word[i:]:
      if c not in node.children:
        return False
      node = node.children[c]
    return node.isWord

# 解法 3 · 字典树
# 完整实现位于本题的 Python 文件。返回处 `return s[:i] + '*' + s[i + 1:]` 给出了这一版最终取值的位置。
# 时间 Constructor: O(1) buildDict(dictionary: list[str]): O(\Sigma ／dictionary[i]／) search(searchWord: str): O(26／searchWord／ · k), 其中 k is average number of children a node has，空间 O(\Sigma ／dictionary[i]／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/676.%20Implement%20Magic%20Dictionary
class MagicDictionaryV3:
  def __init__(self):
    self.dict = {}

  def buildDict(self, dictionary: list[str]) -> None:
    for word in dictionary:
      for i, c in enumerate(word):
        replaced = self._getReplaced(word, i)
        self.dict[replaced] = '*' if replaced in self.dict else c

  def search(self, searchWord: str) -> bool:
    for i, c in enumerate(searchWord):
      replaced = self._getReplaced(searchWord, i)
      if self.dict.get(replaced, c) != c:
        return True
    return False

  def _getReplaced(self, s: str, i: int) -> str:
    return s[:i] + '*' + s[i + 1:]

MagicDictionary = MagicDictionaryV1
