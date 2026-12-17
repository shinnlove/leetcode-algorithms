# LeetCode 500 · 键盘行 / Keyboard Row · Easy
# 配套笔记  ../LT_0500_字符串专项_键盘行.md
# 手算样例 1（参数列表 → 参考结果）  [["Hello","Alaska","Dad","Peace"]] → ["Alaska","Dad"]
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1369
# https://leetcode.cn/problems/keyboard-row/
# 字符映射、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0500.Keyboard%20Row/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/500.%20Keyboard%20Row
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

# 解法 1 · 字符映射
# 集合判断已经是线性扫描，但每个单词都要新建集合并做三次子集比较，常数偏大。 将二十六字母预先映射到行号后，只需核对单词内所有字母是否与首字母同行。映射表长度为字符集大小，判断仍是一遍扫描，实现更直接。
# 时间复杂度 O(L)，空间复杂度 O(C)。其中 L 为所有字符串的长度之和；而 C 为字符集的大小，本题中 C = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0500.Keyboard%20Row/README.md
class SolutionV1:
    def findWords(self, words: list[str]) -> list[str]:
        ans = []
        s = "12210111011122000010020202"
        for w in words:
            # 样例 1 中的一步  s="12210111011122000010020202", w[0]="H" → x="1"。
            x = s[ord(w[0].lower()) - ord('a')]
            if all(s[ord(c.lower()) - ord('a')] == x for c in w):
                ans.append(w)
        return ans

# 解法 2 · 哈希集合
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/500.%20Keyboard%20Row
class SolutionV2:
  def findWords(self, words: list[str]) -> list[str]:
    ans = []
    rows = [set('qwertyuiop'), set('asdfghjkl'), set('zxcvbnm')]

    for word in words:
      lowerWord = set(word.lower())
      if any(lowerWord <= row for row in rows):
        ans.append(word)

    return ans

Solution = SolutionV1
