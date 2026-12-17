# LeetCode 1876 · 长度为三且各字符不同的子字符串 / Substrings of Size Three with Distinct Characters · Easy
# 配套笔记  ../LT_1876_滑动窗口_长度为三且各字符不同的子字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["xyzzaz"] → 1
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #964
# https://leetcode.cn/problems/substrings-of-size-three-with-distinct-characters/
# 滑动窗口、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1876.Substrings%20of%20Size%20Three%20with%20Distinct%20Characters/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1876.%20Substrings%20of%20Size%20Three%20with%20Distinct%20Characters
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

# 解法 1 · 滑动窗口
# 统计长为 $3$ 且字符互不相同的子串。窗口很短，枚举每个起点检查三位即可；写成可扩展的滑动窗口则能推广到任意 $k$。 维护无重复字符的窗口： $mask$ 标记窗口内字母，右端遇重复则收缩左端。窗口长度至少为 $3$ 时，以右端结尾的长为 $3$ 的子串一定互异，计入答案。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1876.Substrings%20of%20Size%20Three%20with%20Distinct%20Characters/README.md
class SolutionV1:
    def countGoodSubstrings(self, s: str) -> int:
        ans = mask = l = 0
        for r, x in enumerate(map(lambda c: ord(c) - 97, s)):
            # 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while mask >> x & 1:
                y = ord(s[l]) - 97
                mask ^= 1 << y
                # 2. 样例 1 中的一步  l=0 → l=1。
                l += 1
            mask |= 1 << x
            # 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            ans += int(r - l + 1 >= 3)
        return ans

# 解法 2 · 逐项维护状态
# 固定长度窗口或固定模数，遍历 O(n)，额外状态数固定，辅助 O(1)。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1876.%20Substrings%20of%20Size%20Three%20with%20Distinct%20Characters
class SolutionV2:
  def countGoodSubstrings(self, s: str) -> int:
    ans = 0

    for a, b, c in zip(s, s[1:], s[2:]):
      if a == b or a == c or b == c:
        continue
      # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += 1

    return ans

Solution = SolutionV1



# 解法 3 · 哈希计数
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/substrings-of-size-three-with-distinct-characters.cpp
# Time:  O(n)
# Space: O(1)

import collections


class SolutionV3(object):
    def countGoodSubstrings(self, s):
        """
        :type s: str
        :rtype: int
        """
        K = 3

        result = 0
        count = collections.Counter()
        for i in range(len(s)):
            if i >= K:
                # 1. count 以 s[i-K] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                count[s[i-K]] -= 1
                if not count[s[i-K]]:
                    del count[s[i-K]]
            # 2. count 以 s[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[s[i]] += 1
            if len(count) == K:
                result += 1
        return result
