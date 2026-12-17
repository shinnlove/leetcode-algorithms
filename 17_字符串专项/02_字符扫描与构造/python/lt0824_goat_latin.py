# LeetCode 824 · 山羊拉丁文 / Goat Latin · Easy
# 配套笔记  ../LT_0824_字符串专项_山羊拉丁文.md
# 手算样例 1（参数列表 → 参考结果）  ["I speak Goat Latin"] → "Imaa peaksmaaa oatGmaaaa atinLmaaaaa"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1619
# https://leetcode.cn/problems/goat-latin/
# 逐项迭代、哈希集合
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/824.%20Goat%20Latin
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/goat-latin.cpp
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

# 解法 1 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/824.%20Goat%20Latin
class SolutionV1:
  def toGoatLatin(self, sentence: str) -> str:
    ans = []
    VOWELS = 'aeiouAEIOU'

    i = 1
    for word in sentence.split():
      # 1. 边界自测  令 i 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
      if i > 1:
        ans.append(' ')
      if word[0] in VOWELS:
        # 2. 样例 1 中的一步  word="I", ans=[] → ans=["I"]。
        ans.append(word)
      else:
        ans.append(word[1:] + word[0])
      ans.append('ma' + 'a' * i)
      i += 1

    return ''.join(ans)

# 解法 2 · 哈希集合
# 时间 O(n + w^2), n = w * l,，空间 O(l)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/goat-latin.cpp
# Time:  O(n + w^2), n = w * l,
#                    n is the length of S,
#                    w is the number of word,
#                    l is the average length of word
# Space: O(n)

class SolutionV2(object):
    def toGoatLatin(self, S):
        """
        :type S: str
        :rtype: str
        """
        def convert(S):
            vowel = set('aeiouAEIOU')
            for i, word in enumerate(S.split(), 1):
                if word[0] not in vowel:
                    word = word[1:] + word[:1]
                yield word + 'ma' + 'a'*i
        return " ".join(convert(S))

Solution = SolutionV1
