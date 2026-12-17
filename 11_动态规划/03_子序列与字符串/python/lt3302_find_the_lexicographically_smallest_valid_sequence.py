# LeetCode 3302 · 字典序最小的合法序列 / Find the Lexicographically Smallest Valid Sequence · Medium
# 配套笔记  ../LT_3302_动态规划_字典序最小的合法序列.md
# 手算样例 1（参数列表 → 参考结果）  ["vbcca","abc"] → [0,1,2]
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #787
# https://leetcode.cn/problems/find-the-lexicographically-smallest-valid-sequence/
# 贪心 + 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3302.Find%20the%20Lexicographically%20Smallest%20Valid%20Sequence/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3302.%20Find%20the%20Lexicographically%20Smallest%20Valid%20Sequence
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

# 解法 1 · 贪心 + 双指针
# 需在 $word1$ 中选出下标序列匹配 $word2$，至多改一处，且字典序最小。 $|word1| ≤ 3 × 10^5$，枚举修改位置再做子序列匹配代价过高。 字典序最小意味着能匹配则应立刻取更靠左的下标。难点在于：当前失配时，是否应消耗唯一的修改机会。 为此先从右往左算出 $suf[i]$，表示从 $i$ 出发还能匹配 $word2$ 的起始位置。从左扫描时，相等则收下标；否则仅当尚未修改且 $suf[i+1] ≤ j+1$ 时才改这一位，保证后缀仍能补齐。 我们先用双指针从右到左预处理出一个后缀数组 $suf$，其中 $suf[i]$ 表示 $word2$ 的一个起始下标，使得 $word2[suf[i]:]$ 是 $word1[i:]$ 的子序列。具体地，我们用指针 $j$ 指向 $word2$ 中待匹配的最前一个字符，初始时 $j = n - 1$，并且 $suf[m] = n$。
# 时间复杂度 O(m + n)，空间复杂度 O(m)。其中 m 和 n 分别是字符串 word1 和 word2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3302.Find%20the%20Lexicographically%20Smallest%20Valid%20Sequence/README.md
class SolutionV1:
    def validSequence(self, word1: str, word2: str) -> list[int]:
        m, n = len(word1), len(word2)
        # 样例 1 中的一步  m=5 → suf=[0,0,0,0,0,0]。
        suf = [0] * (m + 1)
        suf[m] = n
        j = n - 1
        for i in range(m - 1, -1, -1):
            if j >= 0 and word1[i] == word2[j]:
                j -= 1
            suf[i] = j + 1

        ans = []
        changed = False
        j = 0
        for i, c in enumerate(word1):
            if c == word2[j] or (not changed and suf[i + 1] <= j + 1):
                if c != word2[j]:
                    changed = True
                ans.append(i)
                j += 1
                if j == n:
                    return ans
        return []

# 解法 2 · 状态递推
# 时间 O(／word1／ + ／word2／)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3302.%20Find%20the%20Lexicographically%20Smallest%20Valid%20Sequence
class SolutionV2:
  def validSequence(self, word1: str, word2: str) -> list[int]:
    ans = []
    # last[j] := the index i of the last occurrence in word1, where
    # word1[i] == word2[j]
    last = [-1] * len(word2)

    i = len(word1) - 1
    j = len(word2) - 1
    while i >= 0 and j >= 0:
      if word1[i] == word2[j]:
        last[j] = i
        j -= 1
      i -= 1

    canSkip = True
    j = 0
    for i, c in enumerate(word1):
      if j == len(word2):
        break
      if c == word2[j]:
        ans.append(i)
        j += 1
      elif canSkip and (j == len(word2) - 1 or i < last[j + 1]):
        canSkip = False
        ans.append(i)
        j += 1

    return ans if j == len(word2) else []

Solution = SolutionV1
