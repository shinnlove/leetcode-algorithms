# LeetCode 465 · 最优账单平衡 / Optimal Account Balancing · Hard
# 配套笔记  ../LT_0465_动态规划_最优账单平衡.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1,10],[2,0,5]]] → 2
# 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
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
            # 1. 样例 1 中的一步  f=0, x=10 → g[0]=-10。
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
                    # 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x
            if s == 0:
                f[i] = i.bit_count() - 1
                j = (i - 1) & i
                while j > 0:
                    # 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = min(f[i], f[j] + f[i ^ j])
                    j = (j - 1) & i
        # 4. 需要交出的状态是 f[-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[-1]

# 解法 2 · DFS、回溯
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
        # 1. 本轮对 s 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
        s += 1
      if s == len(debts):
        return 0

      ans = math.inf

      for i in range(s + 1, len(debts)):
        if debts[i] * debts[s] < 0:
          debts[i] += debts[s]  # `debts[s]` is settled.
          # 2. ans 是滚动维护的历史最小值。新候选 1 + dfs(s + 1) 不能改进时保留原值。
          ans = min(ans, 1 + dfs(s + 1))
          debts[i] -= debts[s]  # Backtrack.

      return ans

    return dfs(0)

Solution = SolutionV1



# 解法 3 · 动态规划、哈希计数、位运算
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
                        # 写入 dp[nxt] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        dp[nxt] = max(dp[nxt], dp[i]+1)
                    else:
                        dp[nxt] = max(dp[nxt], dp[i])
                bit <<= 1
        return len(debts)-dp[-1]
