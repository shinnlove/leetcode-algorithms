# LeetCode 833 · 字符串中的查找与替换 / Find And Replace in String · Medium
# 配套笔记  ../LT_0833_字符串专项_字符串中的查找与替换.md
# 手算样例 1（参数列表 → 参考结果）  ["abcd",[0,2],["a","cd"],["eee","ffff"]] → "eeebffff"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1768
# https://leetcode.cn/problems/find-and-replace-in-string/
# 模拟、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0833.Find%20And%20Replace%20in%20String/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/833.%20Find%20And%20Replace%20in%20String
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

# 解法 1 · 模拟
# 多组替换同时生效，且只有 $source$ 与 $s$ 在给定下标精确匹配才替换。从左扫描时若立即改写，后续下标会错位。 先在原串下标上标记哪些位置匹配成功，再从左到右拼接：命中则写入 $target$ 并跳过 $source$ 长度，否则抄原字符。
# 时间复杂度 O(L)，空间复杂度 O(n)。其中 L 是所有字符串的长度之和，而 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0833.Find%20And%20Replace%20in%20String/README.md
class SolutionV1:
    def findReplaceString(
        self, s: str, indices: list[int], sources: list[str], targets: list[str]
    ) -> str:
        n = len(s)
        # 1. 样例 1 中的一步  n=4 → d=[-1,-1,-1,-1]。
        d = [-1] * n
        for k, (i, src) in enumerate(zip(indices, sources)):
            if s.startswith(src, i):
                d[i] = k
        ans = []
        i = 0
        # 2. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            if ~d[i]:
                ans.append(targets[d[i]])
                i += len(sources[d[i]])
            else:
                ans.append(s[i])
                i += 1
        return "".join(ans)

# 解法 2 · 排序
# 时间 O(nlog n + n／s／), 其中 n = ／indices／，空间 O(n + ／s／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/833.%20Find%20And%20Replace%20in%20String
class SolutionV2:
  def findReplaceString(
      self,
      s: str,
      indices: list[int],
      sources: list[str],
      targets: list[str]
  ) -> str:
    for index, source, target in sorted(zip(indices, sources, targets),
                                        reverse=True):
      if s[index:index + len(source)] == source:
        s = s[:index] + target + s[index + len(source):]
    return s

Solution = SolutionV1
