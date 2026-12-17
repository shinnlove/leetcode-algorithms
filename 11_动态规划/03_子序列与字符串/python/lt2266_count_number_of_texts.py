# LeetCode 2266 · 统计打字方案数 / Count Number of Texts · Medium
# 配套笔记  ../LT_2266_动态规划_统计打字方案数.md
# 手算样例 1（参数列表 → 参考结果）  ["22233"] → 8
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1628
# https://leetcode.cn/problems/count-number-of-texts/
# 分组 + 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2266.Count%20Number%20of%20Texts/README.md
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

# 解法 1 · 分组 + 动态规划
# 连续相同按键可分成若干长度不超过该键字母数的段，求解码方案数。 $n ≤ 10^5$，按整串搜索不可行。不同字符的段互相独立，方案数相乘。一段长度为 $m$ 的相同按键，等价于爬楼梯：普通键一步 $1..3$，键 $7$、 $9$ 一步 $1..4$。 预先打表 $f[i]$、 $g[i]$ 到 $10^5$，再按 $groupby$ 分段相乘取模。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 pressedKeys 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2266.Count%20Number%20of%20Texts/README.md
modV1 = 10**9 + 7
fV1 = [1, 1, 2, 4]
gV1 = [1, 1, 2, 4]
for _ in range(100000):
    fV1.append((fV1[-1] + fV1[-2] + fV1[-3]) % modV1)
    gV1.append((gV1[-1] + gV1[-2] + gV1[-3] + gV1[-4]) % modV1)


class SolutionV1:
    def countTexts(self, pressedKeys: str) -> int:
        ans = 1
        for c, s in groupby(pressedKeys):
            m = len(list(s))
            ans = ans * (gV1[m] if c in "79" else fV1[m]) % modV1
        return ans

Solution = SolutionV1



# 解法 2 · 动态规划
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2266.%20Count%20Number%20of%20Texts
class SolutionV2:
  def countTexts(self, pressedKeys: str) -> int:
    MOD = 1_000_000_007
    n = len(pressedKeys)
    # dp[i] := the number of possible text messages of pressedKeys[i..n)
    dp = [0] * n + [1]

    def isSame(s: str, i: int, k: int) -> bool:
      """Returns True if s[i..i + k) are the same digits."""
      if i + k > len(s):
        return False
      # 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
      for j in range(i + 1, i + k):
        if s[j] != s[i]:
          return False
      return True

    for i in reversed(range(n)):
      dp[i] = dp[i + 1]
      if isSame(pressedKeys, i, 2):
        dp[i] += dp[i + 2]
      if isSame(pressedKeys, i, 3):
        dp[i] += dp[i + 3]
      if ((pressedKeys[i] == '7' or pressedKeys[i] == '9') and
              isSame(pressedKeys, i, 4)):
        dp[i] += dp[i + 4]
      dp[i] %= MOD

    # 2. 需要交出的状态是 dp[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
    return dp[0]
