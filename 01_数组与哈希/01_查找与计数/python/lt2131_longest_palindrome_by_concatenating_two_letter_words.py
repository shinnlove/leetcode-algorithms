# LeetCode 2131 · 连接两字母单词得到的最长回文串 / Longest Palindrome by Concatenating Two Letter Words · Medium
# 配套笔记  ../LT_2131_数组与哈希_连接两字母单词得到的最长回文串.md
# 手算样例 1（参数列表 → 参考结果）  [["lc","cl","gg"]] → 6
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1068
# https://leetcode.cn/problems/longest-palindrome-by-concatenating-two-letter-words/
# 贪心 + 哈希表、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2131.Longest%20Palindrome%20by%20Concatenating%20Two%20Letter%20Words/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2131.%20Longest%20Palindrome%20by%20Concatenating%20Two%20Letter%20Words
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

# 解法 1 · 贪心 + 哈希表
# 回文由若干单词及其反串对称拼接，中心至多放一个形如 `aa` 的单词。若搜索拼接顺序，状态过多。每种单词只关心出现次数与其反串是否可配对。 哈希表统计频次后，`ab` 与 `ba` 可配 $min$ 次，各贡献 $4$ 个字符；`aa` 类可先按对用掉偶数个，余下一个奇数留给中心。 遍历计数表累加配对长度，若存在未用的对称单词再加 $2$。为避免 `ab`/`ba` 被计两次，对异色单词每次仍按 $min$ 累加（两侧各走一次，恰好得到 $2min× 2$）。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为单词的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2131.Longest%20Palindrome%20by%20Concatenating%20Two%20Letter%20Words/README.md
class SolutionV1:
    def longestPalindrome(self, words: list[str]) -> int:
        # 1. 样例 1 中的一步  words=["lc","cl","gg"] → cnt={"lc":1,"cl":1,"gg":1}。
        cnt = Counter(words)
        ans = x = 0
        for k, v in cnt.items():
            if k[0] == k[1]:
                x += v & 1
                ans += v // 2 * 2 * 2
            else:
                ans += min(v, cnt[k[::-1]]) * 2
        # 2. 本轮对 ans 的贡献是 2 if x else 0。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += 2 if x else 0
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(26^2) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2131.%20Longest%20Palindrome%20by%20Concatenating%20Two%20Letter%20Words
class SolutionV2:
  def longestPalindrome(self, words: list[str]) -> int:
    ans = 0
    count = [[0] * 26 for _ in range(26)]

    for a, b in words:
      i = ord(a) - ord('a')
      j = ord(b) - ord('a')
      if count[j][i]:
        # 1. 本轮对 ans 的贡献是 4。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += 4
        count[j][i] -= 1
      else:
        # 2. count 以 i][j 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        count[i][j] += 1

    for i in range(26):
      if count[i][i]:
        return ans + 2

    return ans

Solution = SolutionV1
