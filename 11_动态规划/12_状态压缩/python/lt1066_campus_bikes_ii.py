# LeetCode 1066 · 校园自行车分配 II / Campus Bikes II · Medium
# 配套笔记  ../LT_1066_动态规划_校园自行车分配_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,0],[2,1]],[[1,2],[3,3]]] → 6
# 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
# 11_动态规划 / 12_状态压缩 · 全局 #1785
# https://leetcode.cn/problems/campus-bikes-ii/
# 状态压缩动态规划、记忆化、动态规划、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1066.Campus%20Bikes%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1066.%20Campus%20Bikes%20II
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

# 解法 1 · 状态压缩动态规划
# 工人与自行车至多 $10$ 个，全排列分配为 $m!\,P(m,n)$，偏大。已分配的自行车集合可用 $m$ 位掩码表示，状态数 $n· 2^m$ 可接受。 $f[i][j]$ 为前 $i$ 个工人使用集合 $j$ 的最小总距离。枚举 $j$ 中为 $1$ 的第 $k$ 辆车，从 $f[i-1][j\oplus 2^k]$ 加上这对曼哈顿距离转移。 答案为第 $n$ 行的最小值。
# 时间复杂度 O(nm 2^m)，空间复杂度 O(n 2^m)。其中 n 和 m 分别是工人和自行车的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1066.Campus%20Bikes%20II/README.md
class SolutionV1:
    def assignBikes(self, workers: list[list[int]], bikes: list[list[int]]) -> int:
        n, m = len(workers), len(bikes)
        f = [[inf] * (1 << m) for _ in range(n + 1)]
        f[0][0] = 0
        for i, (x1, y1) in enumerate(workers, 1):
            for j in range(1 << m):
                for k, (x2, y2) in enumerate(bikes):
                    if j >> k & 1:
                        # 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j] = min(
                            f[i][j],
                            # 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                            f[i - 1][j ^ (1 << k)] + abs(x1 - x2) + abs(y1 - y2),
                        )
        return min(f[n])

# 解法 2 · 记忆化、动态规划、位运算
# 时间 O(m · 2^m)，空间 O(2^m)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1066.%20Campus%20Bikes%20II
class SolutionV2:
  def assignBikes(
      self,
      workers: list[list[int]],
      bikes: list[list[int]],
  ) -> int:
    def dist(p1: list[int], p2: list[int]) -> int:
      return abs(p1[0] - p2[0]) + abs(p1[1] - p2[1])

    @functools.lru_cache(None)
    def dp(workerIndex: int, used: int) -> int:
      """
      Returns the minimum Manhattan distances to assign bikes to
      workers[workerIndex..n), where `used` is the bitmask of the used bikes.
      """
      if workerIndex == len(workers):
        return 0
      return min(
          (dist(workers[workerIndex],
                # 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                bike) + dp(workerIndex + 1, used | 1 << i) for i,
           bike in enumerate(bikes) if not used >> i & 1),
          default=math.inf)

    return dp(0, 0)

Solution = SolutionV1



# 解法 3 · 堆、动态规划、位运算
# 时间 O(w * b * 2^b)，空间 O(w * b * 2^b)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/campus-bikes-ii.cpp
# Time:  O(w * b * 2^b)
# Space: O(b * 2^b)

# if w = b, we can even apply Hungarian algorithm (see https://en.wikipedia.org/wiki/Hungarian_algorithm),
# it can be improved to O(w^3), see https://github.com/t3nsor/codebook/blob/master/bipartite-mincost.cpp
class SolutionV3(object):  # this is slower than Solution2 in python
    def assignBikes(self, workers, bikes):
        """
        :type workers: List[List[int]]
        :type bikes: List[List[int]]
        :rtype: int
        """
        def manhattan(p1, p2):
            return abs(p1[0] - p2[0]) + abs(p1[1] - p2[1])
        
        dp = [[float("inf")]*((1<<len(bikes))) for _ in range(2)]
        dp[0][0] = 0
        for i in range(len(workers)):
            dp[(i+1)%2] = [float("inf")] * ((1<<len(bikes)))
            for j in range(len(bikes)):
                for taken in range((1<<len(bikes))):
                    # 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                    if taken & (1<<j):
                        continue
                    dp[(i+1)%2][taken|(1<<j)] = \
                        min(dp[(i+1)%2][taken|(1<<j)],
                            dp[i%2][taken] +
                            manhattan(workers[i], bikes[j]))
        return min(dp[len(workers)%2])


# Time:  O((w * b * 2^b) * log(w * b * 2^b))
# Space: O(w * b * 2^b)
import heapq


