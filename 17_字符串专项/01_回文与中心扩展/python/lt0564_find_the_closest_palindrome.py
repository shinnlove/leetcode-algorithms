# LeetCode 564 · 寻找最近的回文数 / Find the Closest Palindrome · Hard
# 配套笔记  ../LT_0564_字符串专项_寻找最近的回文数.md
# 手算样例 1（参数列表 → 参考结果）  ["123"] → "121"
# 自测  分别以单个字符和两个字符之间为中心，检查奇偶长度的回文边界。
# 17_字符串专项 / 01_回文与中心扩展 · 全局 #1612
# https://leetcode.cn/problems/find-the-closest-palindrome/
# 题解实现、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0564.Find%20the%20Closest%20Palindrome/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/564.%20Find%20the%20Closest%20Palindrome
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

# 解法 1 · 位运算
# 要找与 $n$ 数值最接近且不等于 $n$ 的回文数。在附近枚举整数再判断回文，范围漫无边界。 最近回文只可能来自「镜像前半」及其 $\pm 1$，再加上位数变化的 $99\ldots9$ 与 $100\ldots001$。对前半加减一后按长度镜像，丢掉 $n$ 本身，再按距离、再按数值选取。候选只有常数个。
# 对 d 位数生成常数个镜像候选；按字符生成 O(d) 时间、O(d) 空间。任意精度整数转换和比较另计。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0564.Find%20the%20Closest%20Palindrome/README.md
class SolutionV1:
    def nearestPalindromic(self, n: str) -> str:
        x = int(n)
        l = len(n)
        res = {10 ** (l - 1) - 1, 10**l + 1}
        left = int(n[: (l + 1) >> 1])
        for i in range(left - 1, left + 2):
            # 1. 样例 1 中的一步  l=3, i=11 → j=1。
            j = i if l % 2 == 0 else i // 10
            while j:
                # 2. i 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                i = i * 10 + j % 10
                j //= 10
            res.add(i)
        res.discard(x)

        ans = -1
        for t in res:
            if (
                ans == -1
                or abs(t - x) < abs(ans - x)
                or (abs(t - x) == abs(ans - x) and t < ans)
            ):
                ans = t
        return str(ans)

# 解法 2 · 逐项维护状态
# 时间 O(log n)，空间 O(log n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/564.%20Find%20the%20Closest%20Palindrome
class SolutionV2:
  def nearestPalindromic(self, n: str) -> str:
    prevPalindrome, nextPalindrome = self._getPalindromes(n)
    return (str(prevPalindrome)
            if abs(prevPalindrome - int(n)) <= abs(nextPalindrome - int(n))
            else str(nextPalindrome))

  def _getPalindromes(self, s: str) -> tuple[str, str]:
    """Returns the two closest palindromes to the given number."""
    num = int(s)
    sz = len(s)
    palindromes = []
    half = s[0:(sz + 1) // 2]
    reversedHalf = half[:sz // 2][::-1]
    candidate = int(half + reversedHalf)

    # 边界自测  令 candidate 恰好等于 num，不会进入这一分支。若改变比较符号，最小反例是什么？
    if candidate < num:
      palindromes.append(candidate)
    else:
      prevHalf = str(int(half) - 1)
      reversedPrevHalf = prevHalf[:sz // 2][::-1]
      if sz % 2 == 0 and int(prevHalf) == 0:
        palindromes.append(9)
      elif sz % 2 == 0 and prevHalf == '9':
        palindromes.append(int(prevHalf + '9' + reversedPrevHalf))
      else:
        palindromes.append(int(prevHalf + reversedPrevHalf))

    if candidate > num:
      palindromes.append(candidate)
    else:
      nextHalf = str(int(half) + 1)
      reversedNextHalf = nextHalf[:sz // 2][::-1]
      palindromes.append(int(nextHalf + reversedNextHalf))

    return palindromes

Solution = SolutionV1



# 解法 3 · 哈希集合、前缀和
# 时间 O(l)，空间 O(l)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-closest-palindrome.cpp
# Time:  O(l)
# Space: O(l)

class SolutionV3(object):
    def nearestPalindromic(self, n):
        """
        :type n: str
        :rtype: str
        """
        l = len(n)
        candidates = set((str(10**l + 1), str(10**(l - 1) - 1)))
        prefix = int(n[:(l + 1)//2])
        for i in map(str, (prefix-1, prefix, prefix+1)):
            candidates.add(i + [i, i[:-1]][l%2][::-1])
        candidates.discard(n)
        return min(candidates, key=lambda x: (abs(int(x) - int(n)), int(x)))

