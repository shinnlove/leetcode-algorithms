# LeetCode 5 · 最长回文子串 / Longest Palindromic Substring · Medium
# 配套笔记  ../LT_0005_字符串专项_最长回文子串.md
# 手算样例 1（参数列表 → 参考结果）  ["babad"] → "bab"
# 自测  检查 aba 和 abba 两种中心。长度为 2 的子串没有内部字符，只比较两端即可。
# 17_字符串专项 / 01_回文与中心扩展 · 全局 #7
# https://leetcode.cn/problems/longest-palindromic-substring/
# 动态规划、枚举回文中间点、Manacher 镜像复用回文半径
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0005.Longest%20Palindromic%20Substring/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/5.%20Longest%20Palindromic%20Substring
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 动态规划
# 若枚举所有子串 $s[i..j]$ 再逐一判断是否回文，时间复杂度为 $O(n^3)$。 $n ≤ 10^3$，无法通过。 每个子串若都从两端重新比较，内层更短的区间会被反复判断。回文具有最优子结构： $s[i..j]$ 为回文，当且仅当两端字符相同且 $s[i+1..j-1]$ 已是回文；长度为 $1$ 的区间显然成立。 因此可以按区间依赖填表，而不必反复扫描。 $f[i][j]$ 依赖于更短的内层，枚举顺序须保证内层先算完；填表过程中记录当前最长回文的起点与长度即可。 我们定义 $f[i][j]$ 表示字符串 $s[i..j]$ 是否为回文串，初始时 $f[i][j] = true$。 接下来，我们定义变量 $k$ 和 $mx$，其中 $k$ 表示最长回文串的起始位置， $mx$ 表示最长回文串的长度。初始时 $k = 0$, $mx = 1$。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0005.Longest%20Palindromic%20Substring/README.md
class SolutionV1:
    def longestPalindrome(self, s: str) -> str:
        n = len(s)
        f = [[True] * n for _ in range(n)]
        k, mx = 0, 1
        for i in range(n - 2, -1, -1):
            for j in range(i + 1, n):
                f[i][j] = False
                if s[i] == s[j]:
                    # 1. 两端相等时只看内层。先算较大的左端 i+1，才能在这里复用已知结论。
                    f[i][j] = f[i + 1][j - 1]
                    # 2. 区间包括两个端点。只有长度刷新纪录时才需要替换起点。
                    if f[i][j] and mx < j - i + 1:
                        k, mx = i, j - i + 1
        return s[k : k + mx]

# 解法 2 · 枚举回文中间点
# 方法一的时间复杂度已是 $O(n^2)$，但仍需 $O(n^2)$ 的二维表。判断某一区间是否回文时，实际只依赖内一层是否回文，不必保存整张表。 注意到回文关于中心对称：固定中心向两侧扩展，直到字符不等，即可得到该中心对应的最长回文。奇数长度与偶数长度的中心不同，需要同时枚举 $(i,i)$ 与 $(i,i+1)$，否则会遗漏形如 `"bb"` 的子串。扩展得到长度 $t$ 后，可由中心下标 $i$ 反推起点，额外空间降至 $O(1)$。 我们可以枚举回文中间点，向两边扩散，找到最长的回文串。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0005.Longest%20Palindromic%20Substring/README.md
class SolutionV2:
    def longestPalindrome(self, s: str) -> str:
        def f(l, r):
            while l >= 0 and r < n and s[l] == s[r]:
                l, r = l - 1, r + 1
            return r - l - 1

        n = len(s)
        start, mx = 0, 1
        for i in range(n):
            a = f(i, i)
            b = f(i, i + 1)
            t = max(a, b)
            # 边界自测  令 mx 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
            if mx < t:
                mx = t
                start = i - ((t - 1) >> 1)
        return s[start : start + mx]

# 解法 3 · Manacher 镜像复用回文半径
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/5.%20Longest%20Palindromic%20Substring
class SolutionV3:
  def longestPalindrome(self, s: str) -> str:
    if not s:
      return ''

    # (start, end) indices of the longest palindrome in s
    indices = [0, 0]

    def extend(s: str, i: int, j: int) -> tuple[int, int]:
      """
      Returns the (start, end) indices of the longest palindrome extended from
      the substring s[i..j].
      """
      while i >= 0 and j < len(s):
        if s[i] != s[j]:
          break
        i -= 1
        j += 1
      return i + 1, j - 1

    for i in range(len(s)):
      l1, r1 = extend(s, i, i)
      if r1 - l1 > indices[1] - indices[0]:
        indices = l1, r1
      if i + 1 < len(s) and s[i] == s[i + 1]:
        l2, r2 = extend(s, i, i + 1)
        if r2 - l2 > indices[1] - indices[0]:
          indices = l2, r2

    return s[indices[0]:indices[1] + 1]

Solution = SolutionV1
