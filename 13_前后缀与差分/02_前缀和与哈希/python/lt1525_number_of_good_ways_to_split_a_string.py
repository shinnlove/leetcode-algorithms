# LeetCode 1525 · 字符串的好分割数目 / Number of Good Ways to Split a String · Medium
# 配套笔记  ../LT_1525_前后缀与差分_字符串的好分割数目.md
# 手算样例 1（参数列表 → 参考结果）  ["aacaba"] → 2
# 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
# 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1222
# https://leetcode.cn/problems/number-of-good-ways-to-split-a-string/
# 哈希表、哈希集合、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1525.Number%20of%20Good%20Ways%20to%20Split%20a%20String/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1525.%20Number%20of%20Good%20Ways%20to%20Split%20a%20String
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
# 统计使左右两段不同字符种数相等的拆分位置。 $n≤ 10^5$，若对每个切点各扫一遍左右，总时间平方级。 右侧字符种数可由全局计数得到，左侧种数随指针单调增加。从左到右移动切点：把当前字符记入左侧集合，并从右侧计数中减一，计数归零则从右侧表删除。两侧键的个数相等时即可计入答案，一次遍历完成。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1525.Number%20of%20Good%20Ways%20to%20Split%20a%20String/README.md
class SolutionV1:
    def numSplits(self, s: str) -> int:
        # 1. 样例 1 中的一步  s="aacaba" → cnt={"a":4,"c":1,"b":1}。
        cnt = Counter(s)
        vis = set()
        ans = 0
        for c in s:
            vis.add(c)
            # 2. cnt 以 c 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[c] -= 1
            if cnt[c] == 0:
                cnt.pop(c)
            ans += len(vis) == len(cnt)
        return ans

# 解法 2 · 哈希集合、前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1525.%20Number%20of%20Good%20Ways%20to%20Split%20a%20String
class SolutionV2:
  def numSplits(self, s: str) -> int:
    n = len(s)
    ans = 0
    seen = set()
    prefix = [0] * n
    suffix = [0] * n

    for i in range(n):
      seen.add(s[i])
      prefix[i] = len(seen)

    seen.clear()

    for i in reversed(range(n)):
      seen.add(s[i])
      suffix[i] = len(seen)

    for i in range(n - 1):
      if prefix[i] == suffix[i + 1]:
        # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += 1

    return ans

Solution = SolutionV1



# 解法 3 · 哈希计数
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-good-ways-to-split-a-string.cpp
# Time:  O(n)
# Space: O(1)

import collections


class SolutionV3(object):
    def numSplits(self, s):
        """
        :type s: str
        :rtype: int
        """
        left_count, right_count = collections.Counter(), collections.Counter(s)
        result = 0
        for c in s:
            # left_count 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            left_count[c] += 1
            right_count[c] -= 1
            if not right_count[c]:
                del right_count[c]
            if len(left_count) == len(right_count):
                result += 1
        return result
