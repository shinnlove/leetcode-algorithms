# LeetCode 351 · 安卓系统手势解锁 / Android Unlock Patterns · Medium
# 配套笔记  ../LT_0351_动态规划_安卓系统手势解锁.md
# 手算样例 1（参数列表 → 参考结果）  [1,1] → 9
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1515
# https://leetcode.cn/problems/android-unlock-patterns/
# DFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0351.Android%20Unlock%20Patterns/README.md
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

# 解法 1 · DFS
# 以 dfs(j, cnt + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 安卓九键解锁，长度在 $[m,n]$ 且骑士跳过的中间键必须已用。 $9$ 个键，状态 $9× 2^9$，可 DFS。 `cross[i][j]` 记下 $i$ 与 $j$ 之间必须经过的键。从当前键尝试未访问的 $j$，中间键为空或已用才合法。长度落入 $[m,n]$ 则计数。利用对称： $1$ 与 $2$ 各乘 $4$，再加中心 $5$。
# 时间复杂度 O(n!)，空间复杂度 O(n)。其中 n 是手势的最大长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0351.Android%20Unlock%20Patterns/README.md
class SolutionV1:
    def numberOfPatterns(self, m: int, n: int) -> int:
        def dfs(i: int, cnt: int = 1) -> int:
            if cnt > n:
                return 0
            vis[i] = True
            ans = int(cnt >= m)
            for j in range(1, 10):
                x = cross[i][j]
                if not vis[j] and (x == 0 or vis[x]):
                    # 样例 1 中的一步  ans=1, j=2, cnt=1 → ans=1。
                    ans += dfs(j, cnt + 1)
            vis[i] = False
            return ans

        cross = [[0] * 10 for _ in range(10)]
        cross[1][3] = cross[3][1] = 2
        cross[1][7] = cross[7][1] = 4
        cross[1][9] = cross[9][1] = 5
        cross[2][8] = cross[8][2] = 5
        cross[3][7] = cross[7][3] = 5
        cross[3][9] = cross[9][3] = 6
        cross[4][6] = cross[6][4] = 5
        cross[7][9] = cross[9][7] = 8
        vis = [False] * 10
        return dfs(1) * 4 + dfs(2) * 4 + dfs(5)

Solution = SolutionV1



# 解法 2 · 深度优先搜索、哈希集合
# 以 dfs(v, depth + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(n!)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/351.%20Android%20Unlock%20Patterns
class SolutionV2:
  def numberOfPatterns(self, m: int, n: int) -> int:
    seen = set()
    accross = [[0] * 10 for _ in range(10)]

    accross[1][3] = accross[3][1] = 2
    accross[1][7] = accross[7][1] = 4
    accross[3][9] = accross[9][3] = 6
    accross[7][9] = accross[9][7] = 8
    accross[1][9] = accross[9][1] = accross[2][8] = accross[8][2] = \
        accross[3][7] = accross[7][3] = accross[4][6] = accross[6][4] = 5

    def dfs(u: int, depth: int) -> int:
      if depth > n:
        return 0

      seen.add(u)
      ans = 1 if depth >= m else 0

      for v in range(1, 10):
        if v == u or v in seen:
          continue
        accrossed = accross[u][v]
        if not accrossed or accrossed in seen:
          ans += dfs(v, depth + 1)

      seen.remove(u)
      return ans

    # 1, 3, 7, 9 are symmetric
    # 2, 4, 6, 8 are symmetric
    return dfs(1, 1) * 4 + dfs(2, 1) * 4 + dfs(5, 1)

# 解法 3 · 动态规划、位运算
# 时间 O(9^2 * 2^9)，空间 O(9 * 2^9)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/android-unlock-patterns.cpp
# Time:  O(9^2 * 2^9)
# Space: O(9 * 2^9)


# DP solution.
class SolutionV3(object):
    def numberOfPatterns(self, m, n):
        """
        :type m: int
        :type n: int
        :rtype: int
        """
        def merge(used, i):
            # 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
            return used | (1 << i)

        def number_of_keys(i):
            number = 0
            while i > 0:
                # 2. 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
                i &= i - 1
                number += 1
            return number

        def contain(used, i):
            return bool(used & (1 << i))

        def convert(i, j):
            return 3 * i + j

        # dp[i][j]: i is the set of the numbers in binary representation,
        #           dp[i][j] is the number of ways ending with the number j.
        dp = [[0] * 9 for _ in range(1 << 9)]
        for i in range(9):
            dp[merge(0, i)][i] = 1

        res = 0
        for used in range(len(dp)):
            number = number_of_keys(used)
            if number > n:
                continue

            for i in range(9):
                if not contain(used, i):
                    continue

                if m <= number <= n:
                    # 3. 本轮对 res 的贡献是 dp[used][i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += dp[used][i]

                x1, y1 = divmod(i, 3)
                for j in range(9):
                    if contain(used, j):
                        continue

                    x2, y2 = divmod(j, 3)
                    if ((x1 == x2 and abs(y1 - y2) == 2) or
                        (y1 == y2 and abs(x1 - x2) == 2) or
                        (abs(x1 - x2) == 2 and abs(y1 - y2) == 2)) and \
                       not contain(used,
                                   convert((x1 + x2) // 2, (y1 + y2) // 2)):
                            continue

                    dp[merge(used, j)][j] += dp[used][i]

        return res


