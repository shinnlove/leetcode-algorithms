# LeetCode 2008 · 出租车的最大盈利 / Maximum Earnings From Taxi · Medium
# 配套笔记  ../LT_2008_二分查找_出租车的最大盈利.md
# 手算样例 1（参数列表 → 参考结果）  [5,[[2,5,4],[1,5,1]]] → 7
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1839
# https://leetcode.cn/problems/maximum-earnings-from-taxi/
# 记忆化搜索 + 二分查找、动态规划 + 二分查找、Iterate start
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2008.Maximum%20Earnings%20From%20Taxi/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2008.%20Maximum%20Earnings%20From%20Taxi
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

# 解法 1 · 记忆化搜索 + 二分查找
# 乘客按起点排序后，第 $i$ 单只与「起点 $≥ end_i$」的后续乘客相容。 $m ≤ 3 × 10^4$，枚举子集不可行；状态只需「从第 $i$ 单开始的最大收益」。 不接则转移到 $i+1$，接则二分找到第一个 $start ≥ end_i$ 的下标 $j$，收益为路程加小费再加 $dfs(j)$。 记忆化后每个 $i$ 计算一次，总时间 $O(m log m)$。
# 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为 rides 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2008.Maximum%20Earnings%20From%20Taxi/README.md
class SolutionV1:
    def maxTaxiEarnings(self, n: int, rides: list[list[int]]) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int) -> int:
            if i >= len(rides):
                return 0
            # 2. 样例 1 中的一步  rides[0]=[1,5,1], i=0 → st=1, ed=5, tip=1。
            st, ed, tip = rides[i]
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(rides, ed, lo=i + 1, key=lambda x: x[0])
            return max(dfs(i + 1), dfs(j) + ed - st + tip)

        # 3. 先使 rides 有序，后面的二分才能根据中点判断整侧元素。
        rides.sort()
        return dfs(0)

# 解法 2 · 动态规划 + 二分查找
# 方法一按起点排序，并从末尾填一张后缀表。这里改按终点排序， $f[i]$ 表示考虑前 $i$ 单的最大收益，转移无后效。 不接为 $f[i-1]$；接则二分最后一个终点 $≤ start_i$ 的位置 $j$。
# 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为 rides 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2008.Maximum%20Earnings%20From%20Taxi/README.md
class SolutionV2:
    def maxTaxiEarnings(self, n: int, rides: list[list[int]]) -> int:
        rides.sort(key=lambda x: x[1])
        f = [0] * (len(rides) + 1)
        for i, (st, ed, tip) in enumerate(rides, 1):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(rides, st + 1, hi=i, key=lambda x: x[1])
            # 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i] = max(f[i - 1], f[j] + ed - st + tip)
        return f[-1]

# 解法 3 · Iterate start
# 时间 O(n + ／rides／)，空间 O(n + ／rides／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2008.%20Maximum%20Earnings%20From%20Taxi
class SolutionV3:
  def maxTaxiEarnings(self, n: int, rides: list[list[int]]) -> int:
    endToStartAndEarns = [[] for _ in range(n + 1)]
    # dp[i] := the maximum dollars you can earn starting at i
    dp = [0] * (n + 1)

    for start, end, tip in rides:
      earn = end - start + tip
      endToStartAndEarns[end].append((start, earn))

    for i in range(1, n + 1):
      dp[i] = dp[i - 1]
      for start, earn in endToStartAndEarns[i]:
        # 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
        dp[i] = max(dp[i], dp[start] + earn)

    return dp[n]

Solution = SolutionV1
