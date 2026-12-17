# LeetCode 2478 · 完美分割的方案数 / Number of Beautiful Partitions · Hard
# 配套笔记  ../LT_2478_动态规划_完美分割的方案数.md
# 手算样例 1（参数列表 → 参考结果）  ["23542185131",3,2] → 3
# 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
# 11_动态规划 / 08_区间选择与分段 · 全局 #1993
# https://leetcode.cn/problems/number-of-beautiful-partitions/
# 动态规划、记忆化、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2478.Number%20of%20Beautiful%20Partitions/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2478.%20Number%20of%20Beautiful%20Partitions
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

# 解法 1 · 动态规划
# 每段必须以质数数字开头、非质数结尾，长度至少 $minLength$，共 $k$ 段。 $n ≤ 1000$，令 $f[i][j]$ 为前 $i$ 个字符分成 $j$ 段的方案。仅当 $s[i-1]$ 可作段尾时， $f[i][j]$ 等于此前合法段尾的 $f[·][j-1]$ 之和。 用前缀和 $g$ 把求和变成 $g[i-minLength][j-1]$。首字符非质数或末字符为质数则无解。
# 时间复杂度 O(nk)，空间复杂度 O(nk)。其中 n 和 k 分别是字符串 s 的长度和分割的段数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2478.Number%20of%20Beautiful%20Partitions/README.md
class SolutionV1:
    def beautifulPartitions(self, s: str, k: int, minLength: int) -> int:
        primes = '2357'
        if s[0] not in primes or s[-1] in primes:
            return 0
        mod = 10**9 + 7
        n = len(s)
        f = [[0] * (k + 1) for _ in range(n + 1)]
        g = [[0] * (k + 1) for _ in range(n + 1)]
        f[0][0] = g[0][0] = 1
        for i, c in enumerate(s, 1):
            if i >= minLength and c not in primes and (i == n or s[i] in primes):
                for j in range(1, k + 1):
                    # 1. 样例 1 中的一步  j=1, g[2][0]=1, i=4 → f[4][1]=1。
                    f[i][j] = g[i - minLength][j - 1]
            for j in range(k + 1):
                g[i][j] = (g[i - 1][j] + f[i][j]) % mod
        # 2. 需要交出的状态是 f[n][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n][k]

# 解法 2 · 记忆化、动态规划
# 时间 O(nk)，空间 O(nk)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2478.%20Number%20of%20Beautiful%20Partitions
class SolutionV2:
  def beautifulPartitions(self, s: str, k: int, minLength: int) -> int:
    def isPrime(c: str) -> bool:
      return c in '2357'

    if not isPrime(s[0]) or isPrime(s[-1]):
      return 0

    MOD = 1_000_000_007

    # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
    @lru_cache(None)
    def dp(i: int, k: int) -> int:
      """
      Returns the number of beautiful partitions of s[i..n) with k bars (|)
      left.
      """
      if i <= len(s) and k == 0:
        return 1
      if i >= len(s):
        return 0

      # Don't split between s[i - 1] and s[i].
      ans = dp(i + 1, k) % MOD

      # Split between s[i - 1] and s[i].
      if isPrime(s[i]) and not isPrime(s[i - 1]):
        ans += dp(i + minLength, k - 1)

      return ans % MOD

    return dp(minLength, k - 1)

Solution = SolutionV1



# 解法 3 · 递归调用实现
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# --- 定义 $f[i][j]$ 表示把 $s$ 的前 $j$ 个字符分割成 $i$ 段的方案数（每段需要满足题目的后两个要求）。 定义 $j$ 为分割点，等价于 $s[j]$ 不是质数且 $s[j+1]$ 是质数。 如果 $j$ 是分割点，那么可以考虑枚举第 $i-1$ 段与第 $i$ 段的分割点 $j'$，需满足 $j-j'≥ minLength$。 累加所有 $f[i-1][j']$，记作 $sum$，那么 $f[i][j]=sum$。 每个 $f[i][j]$ 都要这样累加就太慢了，需要优化。 我们可以从小到大同时遍历 $j'$ 和 $j$，一边更新 $sum$，一边计算 $f[i][j]$，具体见代码。 为方便计算，定义初始值 $f[0][0] = 1$，表示空串的 $0$ 个分割算作一种方案。因为这个原因，要把所有下标 $j$ 向后移动一位。 答案为 $f[k][n]$，这里 $n$ 为 $s$ 的长度。
# 时间复杂度：O(k(n-kl))，其中 n 为 s 的长度。 空间复杂度：O(kn)。注：也可以用滚动数组优化至 O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/320/d/README.md
class SolutionV3:
    def beautifulPartitions(self, s: str, k: int, l: int) -> int:
        MOD = 10 ** 9 + 7
        def is_prime(c: str) -> bool:
            return c in "2357"
        # 判断是否可以在 j-1 和 j 之间分割（开头和末尾也算）
        def can_partition(j: int) -> bool:
            return j == 0 or j == n or not is_prime(s[j - 1]) and is_prime(s[j])

        n = len(s)
        if k * l > n or not is_prime(s[0]) or is_prime(s[-1]):  # 剪枝
            return 0
        f = [[0] * (n + 1) for _ in range(k + 1)]
        f[0][0] = 1
        for i in range(1, k + 1):
            sum = 0
            # 优化：枚举的起点和终点需要给前后的子串预留出足够的长度
            for j in range(i * l, n - (k - i) * l + 1):
                if can_partition(j - l): sum = (sum + f[i - 1][j - l]) % MOD  # j'=j-l 双指针
                if can_partition(j): f[i][j] = sum
        # 需要交出的状态是 f[k][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[k][n]
