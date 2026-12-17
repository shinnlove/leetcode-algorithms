# LeetCode 1751 · 最多可以参加的会议数目 II / Maximum Number of Events That Can Be Attended II · Hard
# 配套笔记  ../LT_1751_二分查找_最多可以参加的会议数目_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,4],[3,4,3],[2,3,1]],2] → 7
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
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
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, k: int) -> int:
            if i >= len(events):
                return 0
            # 2. 样例 1 中的一步  events[0]=[1,2,4], i=0 → ed=2, val=4。
            _, ed, val = events[i]
            ans = dfs(i + 1, k)
            if k:
                # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                j = bisect_right(events, ed, lo=i + 1, key=lambda x: x[0])
                # 3. ans 是滚动维护的历史最大值。新候选 dfs(j, k - 1) + val 不能改进时保留原值。
                ans = max(ans, dfs(j, k - 1) + val)
            return ans

        # 4. 先使 events 有序，后面的二分才能根据中点判断整侧元素。
        events.sort()
        return dfs(0, k)

# 解法 2 · 动态规划 + 二分查找
# 方法一按开始时间排序，并从末尾填一张后缀表。这里改按结束时间排序， $f[i][j]$ 为前 $i$ 个会议选 $j$ 个的最大价值，转移时二分最后一个不冲突的会议。
# 时间复杂度 O(n log n + nk)，空间复杂度 O(nk)。其中 n 为会议数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1751.Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II/README.md
class SolutionV2:
    def maxValue(self, events: list[list[int]], k: int) -> int:
        events.sort(key=lambda x: x[1])
        n = len(events)
        f = [[0] * (k + 1) for _ in range(n + 1)]
        for i, (st, _, val) in enumerate(events, 1):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            p = bisect_left(events, st, hi=i - 1, key=lambda x: x[1])
            for j in range(1, k + 1):
                # 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j] = max(f[i - 1][j], f[p][j - 1] + val)
        return f[n][k]

# 解法 3 · 记忆化、动态规划、排序
# 时间 O(nklog n)，空间 O(nk)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1751.%20Maximum%20Number%20of%20Events%20That%20Can%20Be%20Attended%20II
class SolutionV3:
  def maxValue(self, events: list[list[int]], k: int) -> int:
    # 先使 events 有序，后面的二分才能根据中点判断整侧元素。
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
