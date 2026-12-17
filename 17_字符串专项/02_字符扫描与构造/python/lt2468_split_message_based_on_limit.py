# LeetCode 2468 · 根据限制分割消息 / Split Message Based on Limit · Hard
# 配套笔记  ../LT_2468_字符串专项_根据限制分割消息.md
# 手算样例 2（参数列表 → 参考结果）  ["short message",15] → ["short mess<1/2>","age<2/2>"]
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1928
# https://leetcode.cn/problems/split-message-based-on-limit/
# 枚举分段数量 + 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2468.Split%20Message%20Based%20on%20Limit/README.md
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

# 解法 1 · 枚举分段数量 + 模拟
# 每段带后缀 $<j/k>$，总长度上限 $limit$。 $n ≤ 10^4$，从 $k=1$ 枚举段数：所有下标数字、总段数字与三个符号的长度可 $O(1)$ 累加。剩余容量 $≥ n$ 时按 $limit$ 切正文并接上后缀。
# 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为字符串 message 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2468.Split%20Message%20Based%20on%20Limit/README.md
class SolutionV1:
    def splitMessage(self, message: str, limit: int) -> list[str]:
        n = len(message)
        sa = 0
        for k in range(1, n + 1):
            # 样例 1 中的一步  sa=0, k=1 → sa=1。
            sa += len(str(k))
            sb = len(str(k)) * k
            sc = 3 * k
            if limit * k - (sa + sb + sc) >= n:
                ans = []
                i = 0
                for j in range(1, k + 1):
                    tail = f'<{j}/{k}>'
                    t = message[i : i + limit - len(tail)] + tail
                    ans.append(t)
                    i += limit - len(tail)
                return ans
        return []

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2468.%20Split%20Message%20Based%20on%20Limit
class SolutionV2:
  def splitMessage(self, message: str, limit: int) -> list[str]:
    MESSAGE_LENGTH = len(message)

    def sz(num: int):
      return len(str(num))

    b = 1
    # the total length of a: initialized with the length of "1"
    aLength = sz(1)

    # the total length of b := b * sz(b)
    # The total length of "</>" := b * 3
    while b * limit < b * (sz(b) + 3) + aLength + MESSAGE_LENGTH:
      # If the length of the last suffix "<b/b>" := sz(b) * 2 + 3 >= limit,
      # then it's impossible that the length of "*<b/b>" <= limit.
      if sz(b) * 2 + 3 >= limit:
        return []
      b += 1
      aLength += sz(b)

    ans = []

    i = 0
    for a in range(1, b + 1):
      # the length of "<a/b>" := sz(a) + sz(b) + 3
      j = limit - (sz(a) + sz(b) + 3)
      ans.append(f'{message[i:i + j]}<{a}/{b}>')
      i += j

    return ans
