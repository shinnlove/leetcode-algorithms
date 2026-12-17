# LeetCode 804 · 唯一摩尔斯密码词 / Unique Morse Code Words · Easy
# 配套笔记  ../LT_0804_数组与哈希_唯一摩尔斯密码词.md
# 手算样例 1（参数列表 → 参考结果）  [["gin","zen","gig","msg"]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1647
# https://leetcode.cn/problems/unique-morse-code-words/
# 哈希表、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0804.Unique%20Morse%20Code%20Words/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/804.%20Unique%20Morse%20Code%20Words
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
# 每个单词按字母表映射成摩尔斯串后，需要统计有多少种不同编码。 $words$ 至多 $100$ 个、长度不超过 $12$，直接变换即可。 用集合存放变换结果，最后取集合大小。无需比较原词，编码相同即视为同一种变换。
# 时间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0804.Unique%20Morse%20Code%20Words/README.md
class SolutionV1:
    def uniqueMorseRepresentations(self, words: list[str]) -> int:
        codes = [
            ".-",
            "-...",
            "-.-.",
            "-..",
            ".",
            "..-.",
            "--.",
            "....",
            "..",
            ".---",
            "-.-",
            ".-..",
            "--",
            "-.",
            "---",
            ".--.",
            "--.-",
            ".-.",
            "...",
            "-",
            "..-",
            "...-",
            ".--",
            "-..-",
            "-.--",
            "--..",
        ]
        # 样例 1 中的一步  words=["gin","zen","gig","msg"] → s={"--...-.","--...--."}。
        s = {''.join([codes[ord(c) - ord('a')] for c in word]) for word in words}
        return len(s)

# 解法 2 · 哈希集合
# 时间 O(\Sigma ／words[i]／)，空间 O(／words／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/804.%20Unique%20Morse%20Code%20Words
class SolutionV2:
  def uniqueMorseRepresentations(self, words: list[str]) -> int:
    morse = [".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..",
             ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.",
             "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--.."]
    transformations = set()

    for word in words:
      transformation = ''.join(
          morse[ord(c) - ord('a')] for c in word)
      transformations.add(transformation)

    return len(transformations)

Solution = SolutionV1
