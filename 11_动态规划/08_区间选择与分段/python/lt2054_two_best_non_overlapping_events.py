# LeetCode 2054 · 两个最好的不重叠活动 / Two Best Non-Overlapping Events · Medium
# 配套笔记  ../LT_2054_动态规划_两个最好的不重叠活动.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,3,2],[4,5,2],[2,4,3]]] → 4
# 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
# 11_动态规划 / 08_区间选择与分段 · 全局 #728
# https://leetcode.cn/problems/two-best-non-overlapping-events/
# 排序 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2054.Two%20Best%20Non-Overlapping%20Events/README.md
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

# 解法 1 · 排序 + 二分查找
# 至多选两个不相交活动，价值最大。 $n ≤ 10^5$，枚举对会平方。按开始时间排序后，某个活动之后能接的活动构成后缀，其最大价值可预处理。 $f[i]$ 为从 $i$ 起选一个活动的最大价值。枚举第一个活动，二分第一个开始时间大于其结束时间的下标，加上 $f[idx]$（也可只选一个）。 排序加二分， $O(n log n)$。 我们可以讲活动按照开始排序，然后预处理出以每个活动为作为开始的最大价值，即 $f[i]$ 表示从第 $i$ 个活动开始，到最后一个活动结束，选择其中一个活动的最大价值。 然后我们枚举每个活动，对于每个活动，我们使用二分查找找到第一个开始时间大于当前活动结束时间的活动，下标记为 $idx$，那么以当前活动为开始的最大价值就是 $f[idx]$，加上当前活动的价值，即为以当前活动为第一个活动，最终能获得的最大价值。求最大值即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为活动的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2054.Two%20Best%20Non-Overlapping%20Events/README.md
class SolutionV1:
    def maxTwoEvents(self, events: list[list[int]]) -> int:
        # 1. 先使 events 有序，后面的二分才能根据中点判断整侧元素。
        events.sort()
        n = len(events)
        # 2. 样例 1 中的一步  events[-1][2]=2, n=3 → f=[2,2,2]。
        f = [events[-1][2]] * n
        for i in range(n - 2, -1, -1):
            # 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i] = max(f[i + 1], events[i][2])
        ans = 0
        for _, e, v in events:
            # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            idx = bisect_right(events, e, key=lambda x: x[0])
            if idx < n:
                v += f[idx]
            # 4. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, v)
        return ans

Solution = SolutionV1



# 解法 2 · 排序
# 时间 O(sort)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2054.%20Two%20Best%20Non-Overlapping%20Events
class SolutionV2:
  def maxTwoEvents(self, events: list[list[int]]) -> int:
    ans = 0
    maxValue = 0
    evts = []  # (time, isStart, value)

    for s, e, v in events:
      evts.append((s, 1, v))
      evts.append((e + 1, 0, v))

    # When two events have the same time, the one is not start will be in the front
    # 1. 直接重排 evts 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    evts.sort()

    for _, isStart, value in evts:
      if isStart:
        # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        ans = max(ans, value + maxValue)
      else:
        # 3. maxValue 是滚动维护的历史最大值。新候选 value 不能改进时保留原值。
        maxValue = max(maxValue, value)

    return ans

# 解法 3 · 堆、排序
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/two-best-non-overlapping-events.cpp
# Time:  O(nlogn)
# Space: O(n)

import heapq


class SolutionV3(object):
    def maxTwoEvents(self, events):
        """
        :type events: List[List[int]]
        :rtype: int
        """
        # 1. 直接重排 events 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        events.sort()
        result = best = 0
        min_heap = []
        for left, right, v in events:
            heapq.heappush(min_heap, (right, v))
            while min_heap and min_heap[0][0] < left:
                # 2. best 是滚动维护的历史最大值。新候选 heapq.heappop(min_heap)[1] 不能改进时保留原值。
                best = max(best, heapq.heappop(min_heap)[1])
            result = max(result, best+v)
        return result
