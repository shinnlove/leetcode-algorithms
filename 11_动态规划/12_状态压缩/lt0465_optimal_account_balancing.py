# LeetCode 465 · 最优账单平衡 / Optimal Account Balancing · Hard
# 11_动态规划 / 12_状态压缩 · 全局 #1105
# https://leetcode.cn/problems/optimal-account-balancing/
# 状态压缩动态规划 + 子集枚举、DFS、回溯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0465.Optimal%20Account%20Balancing/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/465.%20Optimal%20Account%20Balancing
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

# 解法 1 · 状态压缩动态规划 + 子集枚举
# 把债务清零的最少转账次数。余额为 $0$ 的人可以忽略。对剩余 $m$ 个人枚举转账顺序， $m≤ 12$ 仍偏大，但可以按子集划分。 一个和为 $0$ 的子集最少需要 $|S|-1$ 次转账。令 $f[i]$ 为集合 $i$ 清零的最少次数：仅当收支和为 $0$ 时， $f[i]$ 不超过 $|i|-1$，再与所有非空真子集之和取最小。 子集枚举是 $O(3^m)$。先把交易收成余额数组，再只对和为零的集合做转移。
# 时间复杂度 O(3^n)，空间复杂度 O(2^n)。其中 n 是人的数量，本题中 n ≤ 12。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0465.Optimal%20Account%20Balancing/README.md
class SolutionV1:
    def minTransfers(self, transactions: list[list[int]]) -> int:
        g = defaultdict(int)
        for f, t, x in transactions:
            g[f] -= x
            g[t] += x
        nums = [x for x in g.values() if x]
        m = len(nums)
        f = [inf] * (1 << m)
        f[0] = 0
        for i in range(1, 1 << m):
            s = 0
            for j, x in enumerate(nums):
                if i >> j & 1:
                    s += x
            if s == 0:
                f[i] = i.bit_count() - 1
                j = (i - 1) & i
                while j > 0:
                    f[i] = min(f[i], f[j] + f[i ^ j])
                    j = (j - 1) & i
        return f[-1]

# 解法 2 · DFS、回溯
# 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
# 时间 O(n!)，空间 O(n!)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/465.%20Optimal%20Account%20Balancing
class SolutionV2:
  def minTransfers(self, transactions: list[list[int]]) -> int:
    balance = [0] * 21

    for u, v, amount in transactions:
      balance[u] -= amount
      balance[v] += amount

    debts = [b for b in balance if b]

    def dfs(s: int) -> int:
      while s < len(debts) and not debts[s]:
        s += 1
      if s == len(debts):
        return 0

      ans = math.inf

      for i in range(s + 1, len(debts)):
        if debts[i] * debts[s] < 0:
          debts[i] += debts[s]  # `debts[s]` is settled.
          ans = min(ans, 1 + dfs(s + 1))
          debts[i] -= debts[s]  # Backtrack.

      return ans

    return dfs(0)

Solution = SolutionV1



# 解法 3 · 动态规划、哈希计数、位运算
# 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n * 2^n), n is the size of debts.，空间 O(2^n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/optimal-account-balancing.cpp
# Time:  O(n * 2^n), n is the size of the debt.
# Space: O(2^n)

import collections


class SolutionV3(object):
    def minTransfers(self, transactions):
        """
        :type transactions: List[List[int]]
        :rtype: int
        """
        accounts = collections.defaultdict(int)
        for src, dst, amount in transactions:
            accounts[src] += amount
            accounts[dst] -= amount

        debts = [account for account in accounts.values() if account]

        dp = [0]*(2**len(debts))
        sums = [0]*(2**len(debts))
        for i in range(len(dp)):
            bit = 1
            for j in range(len(debts)):
                if (i & bit) == 0:
                    nxt = i | bit
                    sums[nxt] = sums[i]+debts[j]
                    if sums[nxt] == 0:
                        # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                        dp[nxt] = max(dp[nxt], dp[i]+1)
                    else:
                        dp[nxt] = max(dp[nxt], dp[i])
                bit <<= 1
        return len(debts)-dp[-1]
