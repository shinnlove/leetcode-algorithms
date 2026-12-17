# LeetCode 3333 · 找到初始输入字符串 II / Find the Original Typed String II · Hard
# 配套笔记  ../LT_3333_动态规划_找到初始输入字符串_II.md
# 手算样例 1（参数列表 → 参考结果）  ["aabbccdd",7] → 5
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1300
# https://leetcode.cn/problems/find-the-original-typed-string-ii/
# 动态规划 + 前缀和、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3333.Find%20the%20Original%20Typed%20String%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3333.%20Find%20the%20Original%20Typed%20String%20II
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

# 解法 1 · 动态规划 + 前缀和
# 每组连续相同字符至少保留 $1$ 个，总长至少为 $k$。 $n ≤ 5 × 10^5$ 且 $k ≤ 2000$，不能枚举每组取值，宜把「长度 $≥ k$」拆成「无限制方案 $a$」减去「长度 $< k$ 的方案 $b$」。 每组先强制选 $1$ 个， $a$ 为各组长度之积；剩余可选个数写入 $nums$，并把 $k$ 减去组数。若此时 $k < 1$，则 $a$ 即为答案。 $f[i][j]$ 表示前 $i$ 组额外再选 $j$ 个的方案。转移是一段连续和，用前缀和优化到 $O(k)$。 $b$ 为最后一行不足 $k$ 的和， $a-b$ 即所求。
# 时间复杂度 O(n + k^2)，空间复杂度 O(k^2)。其中 n 为字符串 word 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3333.Find%20the%20Original%20Typed%20String%20II/README.md
class SolutionV1:
    def possibleStringCount(self, word: str, k: int) -> int:
        mod = 10**9 + 7
        nums = []
        ans = 1
        cur = 0
        for i, c in enumerate(word):
            # 1. 本轮对 cur 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            cur += 1
            if i == len(word) - 1 or c != word[i + 1]:
                if cur > 1:
                    if k > 0:
                        nums.append(cur - 1)
                    ans = ans * cur % mod
                cur = 0
                # 2. 样例 1 中的一步  k=7 → k=6。
                k -= 1
        if k < 1:
            return ans
        m = len(nums)
        f = [[0] * k for _ in range(m + 1)]
        f[0][0] = 1
        for i, x in enumerate(nums, 1):
            s = list(accumulate(f[i - 1], initial=0))
            for j in range(k):
                # 3. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j] = (s[j + 1] - s[j - min(x, j)] + mod) % mod
        return (ans - sum(f[m][j] for j in range(k))) % mod

# 解法 2 · 动态规划
# 时间 O(n + k^2)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3333.%20Find%20the%20Original%20Typed%20String%20II
class SolutionV2:
  def possibleStringCount(self, word: str, k: int) -> int:
    MOD = 1_000_000_007
    groups = self._getConsecutiveLetters(word)
    totalCombinations = functools.reduce(lambda subtotal, group:
                                         subtotal * group % MOD, groups)
    if k <= len(groups):
      return totalCombinations

    # dp[j] := the number of ways to form strings of length j using groups[0..i]
    dp = [0] * k
    dp[0] = 1  # Base case: empty string

    for i, group in enumerate(groups):
      newDp = [0] * k
      windowSum = 0
      for j in range(i, k):
        newDp[j] = (newDp[j] + windowSum) % MOD
        windowSum = (windowSum + dp[j]) % MOD
        # 边界自测  令 j 恰好等于 group，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if j >= group:
          windowSum = (windowSum - dp[j - group] + MOD) % MOD
      dp = newDp

    return (totalCombinations - sum(dp)) % MOD

  def _getConsecutiveLetters(self, word: str) -> list[int]:
    """
    Returns consecutive identical letters in the input string.
    e.g. "aabbbc" -> [2, 3, 1].
    """
    groups = []
    group = 1
    for i in range(1, len(word)):
      if word[i] == word[i - 1]:
        group += 1
      else:
        groups.append(group)
        group = 1
    groups.append(group)
    return groups


Solution = SolutionV1
