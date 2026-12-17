# LeetCode 2801 · 统计范围内的步进数字数目 / Count Stepping Numbers in Range · Hard
# 配套笔记  ../LT_2801_动态规划_统计范围内的步进数字数目.md
# 手算样例 1（参数列表 → 参考结果）  ["1","11"] → 10
# 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
# 11_动态规划 / 11_数位约束 · 全局 #1505
# https://leetcode.cn/problems/count-stepping-numbers-in-range/
# 数位 DP、记忆化、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2801.Count%20Stepping%20Numbers%20in%20Range/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2801.%20Count%20Stepping%20Numbers%20in%20Range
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

# 解法 1 · 数位 DP
# $low$ 与 $high$ 以数字串给出，直接枚举区间内每个整数并检查相邻数位之差是否为 $1$，在位数很大时不可行。区间计数可改为 $F(high)-F(low-1)$。步进数只约束相邻数位，与具体数值无关，适合数位 DP。按位置 $pos$、前一位 $pre$、前导零 $lead$ 与上界 $limit$ 记忆化：前导零不参与相邻比较，非前导零仅当尚无前一位或 $|i-pre|=1$ 时转移。
# 时间复杂度 O(／\Sigma／^2 log M)，空间复杂度 O(／\Sigma／ log M)。其中 M 表示 high 数字的大小，而 ／\Sigma／ 表示数字集合。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2801.Count%20Stepping%20Numbers%20in%20Range/README.md
class SolutionV1:
    def countSteppingNumbers(self, low: str, high: str) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(pos: int, pre: int, lead: bool, limit: bool) -> int:
            if pos >= len(num):
                return int(not lead)
            # 2. 样例 1 中的一步  limit=True, num[0]="1", pos=0 → up=1。
            up = int(num[pos]) if limit else 9
            ans = 0
            for i in range(up + 1):
                if i == 0 and lead:
                    ans += dfs(pos + 1, pre, True, limit and i == up)
                elif pre == -1 or abs(i - pre) == 1:
                    ans += dfs(pos + 1, i, False, limit and i == up)
            return ans % mod

        mod = 10**9 + 7
        num = high
        a = dfs(0, -1, True, True)
        dfs.cache_clear()
        num = str(int(low) - 1)
        b = dfs(0, -1, True, True)
        return (a - b) % mod

# 解法 2 · 记忆化、动态规划
# 时间 O(／high／ · 10 · 2^2 · 10)，空间 O(／high／ · 10 · 2^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2801.%20Count%20Stepping%20Numbers%20in%20Range
class SolutionV2:
  def countSteppingNumbers(self, low: str, high: str) -> int:
    MOD = 1_000_000_007
    low = '0' * (len(high) - len(low)) + low

    @functools.lru_cache(None)
    def dp(
        i: int,
        prevDigit: int,
        isLeadingZero: bool,
        tight1: bool,
        tight2: bool,
    ) -> int:
      """
      Returns the number of valid integers, considering the i-th digit, where
      `prevDigit` is the previous digit, `tight1` indicates if the current
      digit is tightly bound for `low`, and `tight2` indicates if the current
      digit is tightly bound for `high`.
      """
      if i == len(high):
        return 1

      res = 0
      minDigit = int(low[i]) if tight1 else 0
      maxDigit = int(high[i]) if tight2 else 9

      for d in range(minDigit, maxDigit + 1):
        nextTight1 = tight1 and (d == minDigit)
        nextTight2 = tight2 and (d == maxDigit)
        if isLeadingZero:
          # Can place any digit in [minDigit, maxDigit].
          res += dp(i + 1, d, isLeadingZero and d ==
                    0, nextTight1, nextTight2)
        elif abs(d - prevDigit) == 1:
          res += dp(i + 1, d, False, nextTight1, nextTight2)
        res %= MOD

      return res

    return dp(0, -1, True, True, True)

Solution = SolutionV1



# 解法 3 · 记忆化
# 见【基础算法精讲 17】。 定义 $\text{calc}(n)$ 表示不超过 $n$ 的步进数字数目。那么答案就是 $$ \begin{aligned} &\text{calc}(high) - \text{calc}(low-1)\\ =\ &\text{calc}(high) - \text{calc}(low) + \text{valid}(low) \end{aligned} $$ 由于 $low$ 是个很大的数字，不方便减一（Python 用户可以无视），所以用 $\text{valid}(low)$ 表示：如果 $low$ 是步进数字，那么多减了 $1$，再加 $1$ 补回来。
# 时间复杂度：O(nD^2)，其中 n 为 high 的长度，D=10。由于每个状态只会计算一次，因此动态规划的时间复杂度 = 状态个数 × 单个状态的计算时间。本题状态个数为 O(nD)，单个状态的计算时间为 O(D)，因此时间复杂度为 O(nD^2)。 空间复杂度：O(nD)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/356/d/README.md
class SolutionV3:
    def countSteppingNumbers(self, low: str, high: str) -> int:
        MOD = 10 ** 9 + 7
        def calc(s: str) -> int:
            # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
            @cache  # 记忆化搜索
            def f(i: int, pre: int, is_limit: bool, is_num: bool) -> int:
                if i == len(s):
                    return int(is_num)  # is_num 为 True 表示得到了一个合法数字
                res = 0
                if not is_num:  # 可以跳过当前数位
                    res = f(i + 1, pre, False, False)
                low = 0 if is_num else 1  # 如果前面没有填数字，必须从 1 开始（因为不能有前导零）
                up = int(s[i]) if is_limit else 9  # 如果前面填的数字都和 s 的一样，那么这一位至多填 s[i]（否则就超过 s 啦）
                for d in range(low, up + 1):  # 枚举要填入的数字 d
                    if not is_num or abs(d - pre) == 1:  # 第一位数字随便填，其余必须相差 1
                        res += f(i + 1, d, is_limit and d == up, True)
                return res % MOD
            return f(0, 0, True, False)
        return (calc(high) - calc(str(int(low) - 1))) % MOD
