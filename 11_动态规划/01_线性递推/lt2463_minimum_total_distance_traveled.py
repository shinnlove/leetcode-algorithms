# LeetCode 2463 · 最小移动总距离 / Minimum Total Distance Traveled · Hard
# 11_动态规划 / 01_线性递推 · 全局 #1895
# https://leetcode.cn/problems/minimum-total-distance-traveled/
# 记忆化搜索、记忆化、动态规划、排序、递推
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2463.Minimum%20Total%20Distance%20Traveled/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2463.%20Minimum%20Total%20Distance%20Traveled
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/318/d/README.md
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

# 解法 1 · 记忆化搜索
# 机器人与工厂各至多 $100$，需把机器人分配到工厂且不超容量。排序后相邻机器人应分给相邻工厂，否则交叉只会更差。 令 $dfs(i,j)$ 为从第 $i$ 个机器人、第 $j$ 个工厂起的最小路程：跳过该厂，或让该厂修连续 $0..limit$ 个机器人。记忆化后状态 $O(mn)$，转移乘上容量。
# 时间复杂度 O(m^2n)，空间复杂度 O(mn)。其中 m 和 n 分别为机器人数量和工厂数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2463.Minimum%20Total%20Distance%20Traveled/README.md
class SolutionV1:
    def minimumTotalDistance(self, robot: list[int], factory: list[list[int]]) -> int:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(i, j):
            if i == len(robot):
                return 0
            if j == len(factory):
                return inf
            ans = dfs(i, j + 1)
            t = 0
            for k in range(factory[j][1]):
                if i + k == len(robot):
                    break
                t += abs(robot[i + k] - factory[j][0])
                ans = min(ans, t + dfs(i + k + 1, j + 1))
            return ans

        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        robot.sort()
        factory.sort()
        ans = dfs(0, 0)
        dfs.cache_clear()
        return ans

# 解法 2 · 记忆化、动态规划、排序
# 同一组递归参数只展开一次；返回值保存在缓存中，后续命中时直接复用。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(／robot／^2／factory／)，空间 O(／robot／^2／factory／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2463.%20Minimum%20Total%20Distance%20Traveled
class SolutionV2:
  def minimumTotalDistance(
      self,
      robot: list[int],
      factory: list[list[int]],
  ) -> int:
    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    robot.sort()
    factory.sort()

    @functools.lru_cache(None)
    def dp(i: int, j: int, k: int) -> int:
      """
      Returns the minimum distance to fix robot[i..n) with factory[j..n), where
      factory[j] already fixed k robots.
      """
      if i == len(robot):
        return 0
      if j == len(factory):
        return math.inf
      skipFactory = dp(i, j + 1, 0)
      position, limit = factory[j]
      useFactory = (dp(i + 1, j, k + 1) + abs(robot[i] - position)
                    if limit > k else math.inf)
      return min(skipFactory, useFactory)

    return dp(0, 0, 0)

# 解法 3 · 递推
# - 时间复杂度：$O(nm^2)$，其中 $n$ 为 $factory$ 的长度，$m$ 为 $robot$ 的长度。 - 空间复杂度：$O(nm)$。 根据方法一，排序后，定义 $f[i][j]$ 表示前 $i$ 个工厂修复前 $j$ 个机器人的最小移动总距离。 枚举第 $i$ 个工厂修了 $k$ 个机器人，则有 $$ f[i][j] = min\limits_{k=0}^{min(j, limit[i])} f[i-1][j-k] + \sum_{p=j-k+1}^{j} |robot[p]-position[i]| $$ 代码实现时，第一个维度可以像 01 背包那样优化掉。
# 时间复杂度：O(nm^2)，其中 n 为 factory 的长度，m 为 robot 的长度。 空间复杂度：O(m)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/318/d/README.md
class SolutionV3:
    def minimumTotalDistance(self, robot: List[int], factory: List[List[int]]) -> int:
        m = len(robot)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        factory.sort(key=lambda f: f[0])
        robot.sort()

        f = [0] + [inf] * m
        for pos, limit in factory:
            for j in range(m, 0, -1):
                cost = 0
                for k in range(1, min(j, limit) + 1):
                    cost += abs(robot[j - k] - pos)
                    f[j] = min(f[j], f[j - k] + cost)
        return f[m]

Solution = SolutionV1
