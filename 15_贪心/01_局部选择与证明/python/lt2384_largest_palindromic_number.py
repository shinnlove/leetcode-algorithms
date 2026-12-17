# LeetCode 2384 · 最大回文数字 / Largest Palindromic Number · Medium
# 配套笔记  ../LT_2384_贪心_最大回文数字.md
# 手算样例 1（参数列表 → 参考结果）  ["444947137"] → "7449447"
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1846
# https://leetcode.cn/problems/largest-palindromic-number/
# 统计 + 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2384.Largest%20Palindromic%20Number/README.md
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

# 解法 1 · 统计 + 贪心
# 用给定数字重排成最大回文，可丢弃部分数字。 $n ≤ 10^5$，应按数位贪心而非搜索排列。 统计频次后，最大的奇数次数字做中心并留偶数次。再从 $0$ 到 $9$ 把一半贴到两侧。去掉两端的 $0$；若空则答案为 $0$。
# 时间复杂度 O(n)。其中 n 为 num 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2384.Largest%20Palindromic%20Number/README.md
class SolutionV1:
    def largestPalindromic(self, num: str) -> str:
        cnt = Counter(num)
        ans = ''
        for i in range(9, -1, -1):
            v = str(i)
            if cnt[v] % 2:
                ans = v
                # 1. cnt 以 v 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt[v] -= 1
                break
        for i in range(10):
            v = str(i)
            if cnt[v]:
                cnt[v] //= 2
                # 2. 样例 1 中的一步  cnt["1"]=0, v="1" → s=""。
                s = cnt[v] * v
                ans = s + ans + s
        return ans.strip('0') or '0'

Solution = SolutionV1



# 解法 2 · 哈希计数
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2384.%20Largest%20Palindromic%20Number
class SolutionV2:
  def largestPalindromic(self, num: str) -> str:
    count = collections.Counter(num)
    firstHalf = ''.join(count[i] // 2 * i for i in '9876543210').lstrip('0')
    mid = self._getMid(count)
    return (firstHalf + mid + firstHalf[::-1]) or '0'

  def _getMid(self, count: dict[str, int]) -> str:
    for c in '9876543210':
      if count[c] & 1:
        return c
    return ''
