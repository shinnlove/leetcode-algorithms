# LeetCode 403 · 青蛙过河 / Frog Jump · Hard
# 配套笔记  ../LT_0403_动态规划_青蛙过河.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,3,5,6,8,12,17]] → true
# 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
# 11_动态规划 / 06_多维状态与计数 · 全局 #549
# https://leetcode.cn/problems/frog-jump/
# 哈希表 + 记忆化搜索、动态规划、Jump to
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0403.Frog%20Jump/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/403.%20Frog%20Jump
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

# 解法 1 · 哈希表 + 记忆化搜索
# 从每个石子尝试步长 $k-1,k,k+1$，同一「石子 + 上一步距」会被反复走到。 $n≤ 1100$，状态 $(i,k)$ 至多 $O(n^2)$ 个。 用哈希表把坐标映射到下标，记忆化 $dfs(i,k)$，只向确实存在的下一石子扩展。先建 $pos$，落点查询才是常数时间。 我们用哈希表 $pos$ 记录每个石子的下标，接下来设计一个函数 $dfs(i, k)$，表示青蛙从第 $i$ 个石子跳跃且上一次跳跃距离为 $k$，如果青蛙能够到达终点，那么函数返回 `true`，否则返回 `false`。 函数 $dfs(i, k)$ 的计算过程如下： 如果 $i$ 是最后一个石子的下标，那么青蛙已经到达终点，返回 `true`； 否则，我们需要枚举青蛙接下来的跳跃距离 $j$，其中 $j \in [k-1, k, k+1]$。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是石子的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0403.Frog%20Jump/README.md
class SolutionV1:
    def canCross(self, stones: list[int]) -> bool:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i, k):
            if i == n - 1:
                return True
            for j in range(k - 1, k + 2):
                if j > 0 and stones[i] + j in pos and dfs(pos[stones[i] + j], j):
                    return True
            return False

        n = len(stones)
        # 2. 样例 1 中的一步  stones=[0,1,3,5,6,8,12,17] → pos={0:0,1:1,3:2,5:3,6:4,8:5,12:6,17:7}。
        pos = {s: i for i, s in enumerate(stones)}
        return dfs(0, 0)

# 解法 2 · 动态规划
# 推演 f[i][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一的递归深度随路径增长。改为 $f[i][k]$ 表示能否以步长 $k$ 落到第 $i$ 块石子，由更早的 $j$ 转移， $k=stones[i]-stones[j]$。 若 $k-1>j$，更远的 $j$ 步长更大而中间石子更少，可以提前结束内层循环。自底向上填表，避免递归栈。 我们定义 $f[i][k]$ 表示青蛙能否达到「现在所处的石子编号」为 $i$，「上一次跳跃距离」为 $k$ 的状态。初始时 $f[0][0] = true$，其余均为 `false`。 考虑 $f[i]$，我们可以枚举上一块石子的编号 $j$，那么上一次跳跃的距离 $k=stones[i]-stones[j]$。如果 $k-1 \gt j$，那么青蛙无法从第 $j$ 块石子跳跃到第 $i$ 块石子，我们可以直接跳过这种情况。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是石子的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0403.Frog%20Jump/README.md
class SolutionV2:
    def canCross(self, stones: list[int]) -> bool:
        n = len(stones)
        f = [[False] * n for _ in range(n)]
        f[0][0] = True
        for i in range(1, n):
            for j in range(i - 1, -1, -1):
                k = stones[i] - stones[j]
                if k - 1 > j:
                    break
                f[i][k] = f[j][k - 1] or f[j][k] or f[j][k + 1]
                if i == n - 1 and f[i][k]:
                    return True
        return False

# 解法 3 · Jump to
# 推演 dp[i][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 时间 O(n^2)，空间 O(n^2)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/403.%20Frog%20Jump
class SolutionV3:
  def canCross(self, stones: list[int]) -> bool:
    n = len(stones)
    # dp[i][j] := True if a frog can make a size j jump from stones[i]
    dp = [[False] * (n + 1) for _ in range(n)]
    dp[0][1] = True

    for i in range(1, n):
      for j in range(i):
        k = stones[i] - stones[j]
        if k <= n and dp[j][k]:
          dp[i][k - 1] = True
          dp[i][k] = True
          dp[i][k + 1] = True

    return any(dp[-1])

Solution = SolutionV1
