# LeetCode 3043 · 最长公共前缀的长度 / Find the Length of the Longest Common Prefix · Medium
# 配套笔记  ../LT_3043_数组与哈希_最长公共前缀的长度.md
# 整数十进制前缀转为集合或 Trie。
# 手算样例 1（参数列表 → 参考结果）  [[1,10,100],[1000]] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #347
# https://leetcode.cn/problems/find-the-length-of-the-longest-common-prefix/
# 哈希表、字典树
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3043.Find%20the%20Length%20of%20the%20Longest%20Common%20Prefix/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3043.%20Find%20the%20Length%20of%20the%20Longest%20Common%20Prefix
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

# 解法 1 · 哈希表
# 把整数看作十进制串，求两数组间最长公共前缀长度。 $n ≤ 5 × 10^4$，对每对数字比前缀过慢。 一个数的全部前缀即不断整除 $10$ 得到的值。把 $arr_1$ 的前缀放进哈希集合后，对 $arr_2$ 的每个数从自身向短前缀查找。 命中的最大数值即最长前缀对应的整数，其十进制位数为答案。 我们可以使用哈希表来存储 `arr1` 中的所有数字的前缀，然后遍历 `arr2` 中的所有数字 $x$，对于每个数字 $x$，我们从最高位开始逐渐减小，判断是否存在于哈希表中，如果存在，那么我们就找到了一个公共前缀，此时更新答案即可。
# 时间复杂度 O(m log M + n log N)，空间复杂度 O(m log M)。其中 m 和 n 分别是 arr1 和 arr2 的长度，而 M 和 N 分别是 arr1 和 arr2 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3043.Find%20the%20Length%20of%20the%20Longest%20Common%20Prefix/README.md
class SolutionV1:
    def longestCommonPrefix(self, arr1: list[int], arr2: list[int]) -> int:
        s = set()
        for x in arr1:
            while x:
                # 1. 样例 1 中的一步  x=1, s=set() → s={1}。
                s.add(x)
                x //= 10
        mx = 0
        for x in arr2:
            while x:
                if x in s:
                    # 2. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    mx = max(mx, x)
                    break
                x //= 10
        return len(str(mx)) if mx else 0

# 解法 2 · 字典树
# 时间 O(／arr1／ + ／arr2／)，空间 O(／arr1／ + ／arr2／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3043.%20Find%20the%20Length%20of%20the%20Longest%20Common%20Prefix
class TrieNodeV2:
  def __init__(self):
    self.children: dict[str, TrieNodeV2] = {}


class TrieV2:
  def __init__(self):
    self.root = TrieNodeV2()

  def insert(self, word: str) -> None:
    node: TrieNodeV2 = self.root
    for c in word:
      node = node.children.setdefault(c, TrieNodeV2())
    node.isWord = True

  def search(self, word: str) -> int:
    prefixLength = 0
    node = self.root
    for c in word:
      if c not in node.children:
        break
      node = node.children[c]
      prefixLength += 1
    return prefixLength


class SolutionV2:
  def longestCommonPrefix(self, arr1: list[int], arr2: list[int]) -> int:
    trie = TrieV2()

    for num in arr1:
      trie.insert(str(num))

    return max(trie.search(str(num)) for num in arr2)

Solution = SolutionV1
