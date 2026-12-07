# LeetCode 1751 · 最多可以参加的会议数目 II / Maximum Number of Events That Can Be Attended II · Hard
# 04_二分查找 / 02_答案二分 · 全局 #1245
# https://leetcode.cn/problems/maximum-number-of-events-that-can-be-attended-ii/
# 记忆化搜索 + 二分查找、动态规划 + 二分查找、记忆化、动态规划、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1751.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1751.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II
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
# 最多参加 $k$ 个不重叠会议，价值和最大。按开始时间排序后，选或不选当前会议，下一场可用二分定位。 $dfs(i,k)$ 表示从第 $i$ 场起还剩 $k$ 次机会。不选走 $i+1$；选则在结束日后二分第一个可参加的 $j$，并加上价值。记忆化避免重复状态。
# 时间复杂度 O(n log n + nk)，空间复杂度 O(nk)。其中 n 为会议数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1751.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II/README.md
class SolutionV1:
    def maxValue(self, events: list[list[int]], k: int) -> int:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(i: int, k: int) -> int:
            if i >= len(events):
                return 0
            _, ed, val = events[i]
            ans = dfs(i + 1, k)
            if k:
                # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                j = bisect_right(events, ed, lo=i + 1, key=lambda x: x[0])
                ans = max(ans, dfs(j, k - 1) + val)
            return ans

        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        events.sort()
        return dfs(0, k)

# 解法 2 · 动态规划 + 二分查找
# 方法一按开始时间排序，并从末尾填一张后缀表。这里改按结束时间排序， $f[i][j]$ 为前 $i$ 个会议选 $j$ 个的最大价值，转移时二分最后一个不冲突的会议。
# 时间复杂度 O(n log n + nk)，空间复杂度 O(nk)。其中 n 为会议数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1751.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II/README.md
class SolutionV2:
    def maxValue(self, events: list[list[int]], k: int) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        events.sort(key=lambda x: x[1])
        n = len(events)
        f = [[0] * (k + 1) for _ in range(n + 1)]
        for i, (st, _, val) in enumerate(events, 1):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            p = bisect_left(events, st, hi=i - 1, key=lambda x: x[1])
            for j in range(1, k + 1):
                f[i][j] = max(f[i - 1][j], f[p][j - 1] + val)
        return f[n][k]

# 解法 3 · 记忆化、动态规划、排序
# 同一组递归参数只展开一次；返回值保存在缓存中，后续命中时直接复用。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(nklog n)，空间 O(nk)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1751.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II
class SolutionV3:
  def maxValue(self, events: list[list[int]], k: int) -> int:
    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    events.sort()

    @functools.lru_cache(None)
    def dp(i: int, k: int) -> int:
      """
      Returns the maximum sum of values that you can receive by attending
      events[i..n), where k is the maximum number of attendance.
      """
      if k == 0 or i == len(events):
        return 0

      # Binary search `events` to find the first index j
      # s.t. events[j][0] > events[i][1].
      j = bisect.bisect(events, [events[i][1], math.inf, math.inf], i + 1)
      return max(events[i][2] + dp(j, k - 1), dp(i + 1, k))

    return dp(0, k)

Solution = SolutionV1
