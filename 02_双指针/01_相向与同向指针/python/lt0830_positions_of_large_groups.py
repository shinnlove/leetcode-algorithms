# LeetCode 830 · 较大分组的位置 / Positions of Large Groups · Easy
# 配套笔记  ../LT_0830_双指针_较大分组的位置.md
# 手算样例 1（参数列表 → 参考结果）  ["abbxxxxzzy"] → [[3,6]]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1978
# https://leetcode.cn/problems/positions-of-large-groups/
# 双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0830.Positions%20of%20Large%20Groups/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/830.%20Positions%20of%20Large%20Groups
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

# 解法 1 · 双指针
# 大分组是长度至少为 $3$ 的连续相同字母段。串由小写字母组成，一次扫描找出所有这样的区间即可。 双指针圈定每一段，长度达到 $3$ 则记下起止下标，然后跳到下一段。
# 时间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0830.Positions%20of%20Large%20Groups/README.md
class SolutionV1:
    def largeGroupPositions(self, s: str) -> list[list[int]]:
        i, n = 0, len(s)
        ans = []
        # 1. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            j = i
            while j < n and s[j] == s[i]:
                # 2. 样例 1 中的一步  j=0 → j=1。
                j += 1
            if j - i >= 3:
                ans.append([i, j - 1])
            i = j
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/830.%20Positions%20of%20Large%20Groups
class SolutionV2:
  def largeGroupPositions(self, s: str) -> list[list[int]]:
    n = len(s)
    ans = []
    i = 0
    j = 0

    # 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
    while i < n:
      while j < n and s[j] == s[i]:
        j += 1
      if j - i >= 3:
        ans.append([i, j - 1])
      i = j

    return ans

Solution = SolutionV1
