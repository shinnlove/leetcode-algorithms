# LeetCode 2781 · 最长合法子字符串的长度 / Length of the Longest Valid Substring · Hard
# 配套笔记  ../LT_2781_滑动窗口_最长合法子字符串的长度.md
# 手算样例 1（参数列表 → 参考结果）  ["cbaaaabc",["aaa","cb"]] → 4
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1085
# https://leetcode.cn/problems/length-of-the-longest-valid-substring/
# 哈希表 + 双指针、哈希集合、字典树
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2781.Length%20of%20the%20Longest%20Valid%20Substring/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2781.%20Length%20of%20the%20Longest%20Valid%20Substring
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

# 解法 1 · 哈希表 + 双指针
# 合法子串不含 $forbidden$ 中的任一串为子串，求最长长度。禁用串长度不超过 $10$，但 $word$ 长达 $10^5$，枚举全部子串不可行。 右端点 $j$ 向右时，只需检查以 $j$ 结尾、长度不超过 $10$ 且仍落在当前左端右侧的后缀是否落在禁用集合中；一旦命中就把左端收到禁串之后。窗口长度的最大值即为答案。
# 时间复杂度 O(n max(／forbidden[i]／^2) + m)，空间复杂度 O(m)。其中 n 和 m 分别表示字符串 word 和 forbidden 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2781.Length%20of%20the%20Longest%20Valid%20Substring/README.md
class SolutionV1:
    def longestValidSubstring(self, word: str, forbidden: list[str]) -> int:
        # 1. 样例 1 中的一步  forbidden=["aaa","cb"] → s={"aaa","cb"}。
        s = set(forbidden)
        ans = i = 0
        for j in range(len(word)):
            for k in range(j, max(j - 10, i - 1), -1):
                if word[k : j + 1] in s:
                    i = k + 1
                    break
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, j - i + 1)
        return ans

# 解法 2 · 哈希集合
# 时间 O(100n) = O(n)，空间 O(／forbidden)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2781.%20Length%20of%20the%20Longest%20Valid%20Substring
class TrieNodeV2:
  def __init__(self):
    self.children: dict[str, TrieNodeV2] = {}
    self.isWord = False


class TrieV2:
  def __init__(self):
    self.root = TrieNodeV2()

  def insert(self, word: str) -> None:
    node: TrieNodeV2 = self.root
    for c in word:
      node = node.children.setdefault(c, TrieNodeV2())
    node.isWord = True

  def search(self, word: str, l: int, r: int) -> bool:
    node: TrieNodeV2 = self.root
    for i in range(l, r):
      if word[i] not in node.children:
        return False
      node = node.children[word[i]]
    return node.isWord


class SolutionV2:
  def longestValidSubstring(self, word: str, forbidden: list[str]) -> int:
    ans = 0
    trie = TrieV2()

    for s in forbidden:
      trie.insert(s)

    # r is the rightmost index to make word[l..r] a valid substring.
    r = len(word) - 1
    for l in range(len(word) - 1, -1, -1):
      for end in range(l, min(l + 10, r + 1)):
        if trie.search(word, l, end + 1):
          r = end - 1
          break
      # 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      ans = max(ans, r - l + 1)

    return ans

# 解法 3 · 字典树
# 时间 O(10n) = O(n)，空间 O(／forbidden)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2781.%20Length%20of%20the%20Longest%20Valid%20Substring
class SolutionV3:
  def longestValidSubstring(self, word: str, forbidden: list[str]) -> int:
    forbiddenSet = set(forbidden)
    ans = 0
    r = len(word) - 1  # rightmost index of the valid substring

    for l in range(len(word) - 1, -1, -1):
      for end in range(l, min(l + 10, r + 1)):
        if word[l:end + 1] in forbiddenSet:
          r = end - 1
          break
      # 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      ans = max(ans, r - l + 1)

    return ans

Solution = SolutionV1
