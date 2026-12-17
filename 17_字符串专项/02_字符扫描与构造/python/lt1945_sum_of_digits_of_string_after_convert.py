# LeetCode 1945 · 字符串转化后的各位数字之和 / Sum of Digits of String After Convert · Easy
# 配套笔记  ../LT_1945_字符串专项_字符串转化后的各位数字之和.md
# 手算样例 1（参数列表 → 参考结果）  ["zbax",2] → 8
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1733
# https://leetcode.cn/problems/sum-of-digits-of-string-after-convert/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1945.Sum%20of%20Digits%20of%20String%20After%20Convert/README.md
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
# 先把字母换成位置数字再做 $k$ 次数位和。变换规则已给定，按描述模拟即可。 字母映射后字符串长度仍为 $O(n)$，随后每次数位和使值迅速变小，循环 $k$ 次后转回整数。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1945.Sum%20of%20Digits%20of%20String%20After%20Convert/README.md
class SolutionV1:
    def getLucky(self, s: str, k: int) -> int:
        s = ''.join(str(ord(c) - ord('a') + 1) for c in s)
        for _ in range(k):
            t = sum(int(c) for c in s)
            # 样例 1 中的一步  t=17 → s="17"。
            s = str(t)
        return int(s)

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1945.%20Sum%20of%20Digits%20of%20String%20After%20Convert
class SolutionV2:
  def getLucky(self, s: str, k: int) -> int:
    ans = self._convert(s)
    for _ in range(k):
      ans = self._getDigitSum(ans)
    return ans

  def _convert(self, s: str) -> int:
    return int(''.join(str(ord(c) - ord('a') + 1) for c in s))

  def _getDigitSum(self, num: int) -> int:
    return sum(int(digit) for digit in str(num))
