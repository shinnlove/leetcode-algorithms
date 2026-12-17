# LeetCode 468 · 验证IP地址 / Validate IP Address · Medium
# 配套笔记  ../LT_0468_字符串专项_验证IP地址.md
# 手算样例 1（参数列表 → 参考结果）  ["172.16.254.1"] → "IPv4"
# 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
# 17_字符串专项 / 03_解析与编码 · 全局 #680
# https://leetcode.cn/problems/validate-ip-address/
# 模拟、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0468.Validate%20IP%20Address/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/468.%20Validate%20IP%20Address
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
# 要区分 IPv4、IPv6 与非法。正则可以写，但前导零、空段、字符集等边界更容易在拆分后逐段检查。 按 `.` 分成 $4$ 段判 IPv4：禁止前导零，必须是 $0$– $255$ 的数字。按 `:` 分成 $8$ 段判 IPv6：长度 $1$– $4$ 且均为十六进制。都不满足则 $Neither$。 先 IPv4 再 IPv6，两种格式的分隔符不同，不会同时成立。空段会在长度或 $isdigit$ 检查中失败。 我们可以定义两个函数 `isIPv4` 和 `isIPv6` 来判断一个字符串是否是有效的 IPv4 地址和 IPv6 地址。 函数 `isIPv4` 的实现如下： 1. 我们首先判断字符串 `s` 是否以 `.` 结尾，如果是的话，说明 `s` 不是一个有效的 IPv4 地址，直接返回 `false`。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 queryIP 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0468.Validate%20IP%20Address/README.md
class SolutionV1:
    def validIPAddress(self, queryIP: str) -> str:
        def is_ipv4(s: str) -> bool:
            ss = s.split(".")
            if len(ss) != 4:
                return False
            for t in ss:
                if len(t) > 1 and t[0] == "0":
                    return False
                if not t.isdigit() or not 0 <= int(t) <= 255:
                    return False
            return True

        def is_ipv6(s: str) -> bool:
            ss = s.split(":")
            if len(ss) != 8:
                return False
            for t in ss:
                if not 1 <= len(t) <= 4:
                    return False
                if not all(c in "0123456789abcdefABCDEF" for c in t):
                    return False
            return True

        if is_ipv4(queryIP):
            return "IPv4"
        if is_ipv6(queryIP):
            return "IPv6"
        return "Neither"

# 解法 2 · 哈希集合
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/468.%20Validate%20IP%20Address
class SolutionV2:
  def validIPAddress(self, queryIP: str) -> str:
    if queryIP.count('.') == 3:
      parts = queryIP.split('.')
      if len(parts) == 4 and all(self._isIPv4(part) for part in parts):
        return 'IPv4'

    if queryIP.count(':') == 7:
      parts = queryIP.split(':')
      if len(parts) == 8 and all(self._isIPv6(part) for part in parts):
        return 'IPv6'

    return 'Neither'

  def _isIPv4(self, digit: str) -> bool:
    if not digit or len(digit) > 3:
      return False
    if len(digit) > 1 and digit[0] == '0':
      return False
    if not all(c.isdigit() for c in digit):
      return False
    num = int(digit)
    return 0 <= num <= 255

  def _isIPv6(self, digit: str) -> bool:
    if not digit or len(digit) > 4:
      return False
    validChars = set('0123456789abcdefABCDEF')
    return all(c in validChars for c in digit)

Solution = SolutionV1
