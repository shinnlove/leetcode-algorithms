# LeetCode 2663 · 字典序最小的美丽字符串 / Lexicographically Smallest Beautiful String · Hard
# 配套笔记  ../LT_2663_贪心_字典序最小的美丽字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["abcz",26] → "abda"
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1427
# https://leetcode.cn/problems/lexicographically-smallest-beautiful-string/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2663.Lexicographically%20Smallest%20Beautiful%20String/README.md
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

# 解法 1 · 贪心
# 美丽串不含长 $≥ 2$ 的回文，即每位与前两位都不同。要找比 $s$ 大的最小美丽串。从左修改会牵动后缀，字典序最小应尽量改最右侧。 自右向左找第一位还能升格到某个合法更大字母；其后各位放尽可能小的合法字母。若无人可升格则无解。字母表大小 $k ≤ 26$， $n ≤ 10^5$ 下每位尝试常数次。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2663.Lexicographically%20Smallest%20Beautiful%20String/README.md
class SolutionV1:
    def smallestBeautifulString(self, s: str, k: int) -> str:
        n = len(s)
        # 样例 1 中的一步  s="abcz" → cs=["a","b","c","z"]。
        cs = list(s)
        for i in range(n - 1, -1, -1):
            p = ord(cs[i]) - ord('a') + 1
            for j in range(p, k):
                c = chr(ord('a') + j)
                if (i > 0 and cs[i - 1] == c) or (i > 1 and cs[i - 2] == c):
                    continue
                cs[i] = c
                for l in range(i + 1, n):
                    for m in range(k):
                        c = chr(ord('a') + m)
                        if (l > 0 and cs[l - 1] == c) or (l > 1 and cs[l - 2] == c):
                            continue
                        cs[l] = c
                        break
                return ''.join(cs)
        return ''

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2663.%20Lexicographically%20Smallest%20Beautiful%20String
class SolutionV2:
  def smallestBeautifulString(self, s: str, k: int) -> str:
    chars = list(s)

    for i in reversed(range(len(chars))):
      chars[i] = chr(ord(chars[i]) + 1)
      while self._containsPalindrome(chars, i):
        chars[i] = chr(ord(chars[i]) + 1)
      if chars[i] < chr(ord('a') + k):
        # If s[i] is among the first k letters, then change the letters after
        # s[i] to the smallest ones that don't form any palindrome substring.
        return self._changeSuffix(chars, i + 1)

    return ''

  def _containsPalindrome(self, chars: list[str], i: int) -> bool:
    """Returns True if chars[0..i] contains palindrome."""
    return ((i > 0 and chars[i] == chars[i - 1]) or
            (i > 1 and chars[i] == chars[i - 2]))

  def _changeSuffix(self, chars: list[str], i: int) -> str:
    """
    Returns a string, where replacing sb[i..n) with the smallest possible
    letters don't form any palindrome substring.
    """
    for j in range(i, len(chars)):
      chars[j] = 'a'
      while self._containsPalindrome(chars, j):
        chars[j] = chr(ord(chars[j]) + 1)
    return ''.join(chars)
