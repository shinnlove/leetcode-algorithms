# LeetCode 2452 · 距离字典两次编辑以内的单词 / Words Within Two Edits of Dictionary · Medium
# 配套笔记  ../LT_2452_字符串专项_距离字典两次编辑以内的单词.md
# 手算样例 1（参数列表 → 参考结果）  [["word","note","ants","wood"],["wood","joke","moat"]] → ["word","note","wood"]
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #622
# https://leetcode.cn/problems/words-within-two-edits-of-dictionary/
# 暴力枚举、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2452.Words%20Within%20Two%20Edits%20of%20Dictionary/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2452.%20Words%20Within%20Two%20Edits%20of%20Dictionary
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
# 两组各至多 $100$、单词长至多 $100$，对每个查询扫描词典，统计对应位置不等的个数，小于 $3$ 即合法。找到一个匹配即可收入答案并跳出。 我们直接遍历数组 $queries$ 中的每个单词 $s$，再遍历数组 $dictionary$ 中的每个单词 $t$，如果存在一个单词 $t$ 与 $s$ 的编辑距离小于 $3$，则将 $s$ 加入答案数组中，然后退出内层循环的遍历。如果不存在这样的单词 $t$，则继续遍历下一个单词 $s$。
# 时间复杂度 O(mnl)。其中 m 和 n 分别是数组 queries 和 dictionary 的长度，而 l 是单词的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2452.Words%20Within%20Two%20Edits%20of%20Dictionary/README.md
class SolutionV1:
    def twoEditWords(self, queries: list[str], dictionary: list[str]) -> list[str]:
        ans = []
        for s in queries:
            for t in dictionary:
                if sum(a != b for a, b in zip(s, t)) < 3:
                    # 样例 1 中的一步  s="word", ans=[] → ans=["word"]。
                    ans.append(s)
                    break
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(q · ／dictionary／／dictionary[i]／)，空间 O(q)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2452.%20Words%20Within%20Two%20Edits%20of%20Dictionary
class SolutionV2:
  def twoEditWords(
      self,
      queries: list[str],
      dictionary: list[str],
  ) -> list[str]:
    return [query for query in queries
            if any(sum(a != b for a, b in zip(query, word)) < 3
                   for word in dictionary)]

Solution = SolutionV1



# 解法 3 · hash
# 时间 O(25 * l * (n + q))，空间 O(25 * l * n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/words-within-two-edits-of-dictionary.cpp
# Time:  O(25 * l * (n + q))
# Space: O(25 * l * n)

import string


# hash
class SolutionV3(object):
    def twoEditWords(self, queries, dictionary):
        """
        :type queries: List[str]
        :type dictionary: List[str]
        :rtype: List[str]
        """
        MOD = (1<<64)-59  # largest 64-bit prime
        BASE = 113
        POW = [1]
        def add(a, b):
            return (a+b)%MOD

        def mult(a, b):
            return (a*b)%MOD

        def pow(i):
            while not (i < len(POW)):
                POW.append(mult(POW[-1], BASE))
            return POW[i]
    
        lookup = set()
        for w in dictionary:
            h = functools.reduce(lambda h, i: add(h, mult(ord(w[i])-ord('a'), pow(i))), range(len(w)), 0)
            for i, c in enumerate(w):
                for x in string.ascii_lowercase:
                    if x == c:
                        continue
                    lookup.add(add(h, mult(ord(x)-ord(c), pow(i))))
        result = []
        for w in queries:
            h = functools.reduce(lambda h, i: add(h, mult(ord(w[i])-ord('a'), pow(i))), range(len(w)), 0)
            for i, c in enumerate(w):
                for x in string.ascii_lowercase:
                    if x == c:
                        continue
                    if add(h, mult(ord(x)-ord(c), pow(i))) in lookup:
                        break
                else:
                    continue
                result.append(w)
                break
        return result


# Time:  O(q * n * l)
# Space: O(1)
import itertools


# brute force
