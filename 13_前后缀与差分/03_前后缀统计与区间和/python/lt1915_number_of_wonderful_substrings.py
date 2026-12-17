# LeetCode 1915 · 最美子字符串的数目 / Number of Wonderful Substrings · Medium
# 配套笔记  ../LT_1915_前后缀与差分_最美子字符串的数目.md
# 手算样例 1（参数列表 → 参考结果）  ["aba"] → 4
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1686
# https://leetcode.cn/problems/number-of-wonderful-substrings/
# 前缀异或 + 计数、前缀和、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1915.Number%20of%20Wonderful%20Substrings/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1915.%20Number%20of%20Wonderful%20Substrings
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

# 解法 1 · 前缀异或 + 计数
# 「至多一个字母出现奇数次」若对每个子串统计频次，时间为 $O(n^2\Sigma)$， $n≤ 10^5$ 不可行。 字母仅 $10$ 个，奇偶可用 $10$ 位掩码表示。前缀异或相等则区间全部为偶；相差恰好一位则恰有一个字母为奇。 扫到位置 $i$ 时，答案累加历史中与当前掩码相同或只差一位的前缀个数，再把当前掩码计入哈希。
# 时间复杂度 O(n\Sigma)，空间复杂度 O(2^{\Sigma})。其中 \Sigma = 10，而 n 为字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1915.Number%20of%20Wonderful%20Substrings/README.md
class SolutionV1:
    def wonderfulSubstrings(self, word: str) -> int:
        cnt = defaultdict(int)
        cnt[0] = 1
        ans = st = 0
        for c in word:
            st ^= 1 << (ord(c) - ord("a"))
            # 1. 本轮对 ans 的贡献是 cnt[st]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cnt[st]
            ans += sum(cnt[st ^ (1 << i)] for i in range(10))
            # 2. cnt 以 st 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[st] += 1
        return ans

# 解法 2 · 前缀和、位运算
# 时间 O(10n) = O(n)，空间 O(1024) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1915.%20Number%20of%20Wonderful%20Substrings
class SolutionV2:
  def wonderfulSubstrings(self, word: str) -> int:
    ans = 0
    prefix = 0  # the binary prefix
    count = [0] * 1024  # the binary prefix count
    count[0] = 1  # the empty string ""

    for c in word:
      prefix ^= 1 << ord(c) - ord('a')
      # All the letters occur even number of times.
      ans += count[prefix]
      # `c` occurs odd number of times.
      ans += sum(count[prefix ^ 1 << i] for i in range(10))
      # count 以 prefix 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      count[prefix] += 1

    return ans

Solution = SolutionV1
