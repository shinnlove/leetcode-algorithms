# LeetCode 2262 · 字符串的总引力 / Total Appeal of A String · Hard
# 配套笔记  ../LT_2262_字符串专项_字符串的总引力.md
# 手算样例 1（参数列表 → 参考结果）  ["abbca"] → 28
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1324
# https://leetcode.cn/problems/total-appeal-of-a-string/
# 枚举、组合计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2262.Total%20Appeal%20of%20A%20String/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2262.%20Total%20Appeal%20of%20A%20String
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

# 解法 1 · 枚举
# 子串的引力是其中不同字符的个数，要求和。 $n ≤ 10^5$，枚举全部子串是平方级。考虑以 $s[i]$ 结尾的子串：新字符 $c$ 会让「上次 $c$ 出现之后」的那些子串各多一个不同字符。 记下每个字母上次出现位置 $pos[c]$（初始 $-1$）。走到 $i$ 时，增量 $t \mathrel{+}= i-pos[c]$，再把 $t$ 累入答案。 $t$ 始终等于以当前位置结尾的全部子串引力之和。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度；而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2262.Total%20Appeal%20of%20A%20String/README.md
class SolutionV1:
    def appealSum(self, s: str) -> int:
        ans = t = 0
        pos = [-1] * 26
        for i, c in enumerate(s):
            c = ord(c) - ord('a')
            # 样例 1 中的一步  t=0, i=0, pos[0]=-1 → t=1。
            t += i - pos[c]
            ans += t
            pos[c] = i
        return ans

# 解法 2 · 组合计数
# 时间 O(n)，空间 O(26) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2262.%20Total%20Appeal%20of%20A%20String
class SolutionV2:
  def appealSum(self, s: str) -> int:
    ans = 0
    # the total appeal of all substrings ending in the index so far
    dp = 0
    lastSeen = {}

    for i, c in enumerate(s):
      #   the total appeal of all substrings ending in s[i]
      # = the total appeal of all substrings ending in s[i - 1]
      # + the number of substrings ending in s[i] that contain only this s[i]
      dp += i - lastSeen.get(c, -1)
      ans += dp
      lastSeen[c] = i

    return ans

Solution = SolutionV1
