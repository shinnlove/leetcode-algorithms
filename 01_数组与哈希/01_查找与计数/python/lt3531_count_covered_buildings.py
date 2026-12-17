# LeetCode 3531 · 统计被覆盖的建筑 / Count Covered Buildings · Medium
# 配套笔记  ../LT_3531_数组与哈希_统计被覆盖的建筑.md
# 手算样例 1（参数列表 → 参考结果）  [3,[[1,2],[2,2],[3,2],[2,1],[2,3]]] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1293
# https://leetcode.cn/problems/count-covered-buildings/
# 哈希表 + 排序、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3531.Count%20Covered%20Buildings/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3531.%20Count%20Covered%20Buildings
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

# 解法 1 · 哈希表 + 排序
# 覆盖条件是同一行左右、同一列上下都有建筑。若对每个点扫描整行整列，在点数较大时偏慢。 按横坐标、纵坐标分组并排序，则 $(x,y)$ 被覆盖当且仅当 $y$ 严格夹在该列最值之间且 $x$ 严格夹在该行最值之间。一次分组加线性检查即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是建筑物的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3531.Count%20Covered%20Buildings/README.md
class SolutionV1:
    def countCoveredBuildings(self, n: int, buildings: list[list[int]]) -> int:
        g1 = defaultdict(list)
        g2 = defaultdict(list)
        for x, y in buildings:
            # 1. 样例 1 中的一步  y=2, g1={}, x=1 → g1[1]=[2]。
            g1[x].append(y)
            g2[y].append(x)
        for x in g1:
            g1[x].sort()
        for y in g2:
            g2[y].sort()
        ans = 0
        for x, y in buildings:
            l1 = g1[x]
            l2 = g2[y]
            if l2[0] < x < l2[-1] and l1[0] < y < l1[-1]:
                # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(／buildings／)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3531.%20Count%20Covered%20Buildings
class SolutionV2:
  def countCoveredBuildings(self, n: int, buildings: list[list[int]]) -> int:
    northernmost = [math.inf] * (n + 1)
    southernmost = [0] * (n + 1)
    westernmost = [math.inf] * (n + 1)
    easternmost = [0] * (n + 1)

    for x, y in buildings:
      northernmost[x] = min(northernmost[x], y)
      southernmost[x] = max(southernmost[x], y)
      westernmost[y] = min(westernmost[y], x)
      easternmost[y] = max(easternmost[y], x)

    return sum(northernmost[x] < y < southernmost[x]
               and westernmost[y] < x < easternmost[y]
               for x, y in buildings)

Solution = SolutionV1
