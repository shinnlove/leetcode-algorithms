# LeetCode 253 · 会议室 II / Meeting Rooms II · Medium
# 配套笔记  ../LT_0253_区间与扫描线_会议室_II.md
# 要同时满足的会议数，用最小堆或事件扫描。
# 手算样例 1（参数列表 → 参考结果）  [[[0,30],[5,10],[15,20]]] → 2
# 自测  先确认同一时刻的结束和开始能否共用资源，等号决定两段能否视为兼容。
# 12_区间与扫描线 / 02_调度与资源占用 · 全局 #131
# https://leetcode.cn/problems/meeting-rooms-ii/
# 差分数组、差分（哈希表）、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0253.Meeting%20Rooms%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/253.%20Meeting%20Rooms%20II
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

# 解法 1 · 差分数组
# 所需会议室数等于同一时刻正在进行的会议数的最大值。在开始处 $+1$、结束处 $-1$，前缀和即当前占用。 用差分数组覆盖到最大结束时间，再扫一遍取前缀和的峰值。 我们可以用差分数组来实现。 我们首先找到所有会议的最大结束时间，记为 $m$，然后创建一个长度为 $m + 1$ 的差分数组 $d$，将每个会议的开始时间和结束时间分别加到差分数组的对应位置上，即 $d[l] = d[l] + 1$，而 $d[r] = d[r] - 1$。 然后，我们计算差分数组的前缀和，找出前缀和的最大值，即为所需会议室的最小数量。
# 时间复杂度 O(n + m)，空间复杂度 O(m)。其中 n 和 m 分别为会议数量和最大结束时间。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0253.Meeting%20Rooms%20II/README.md
class SolutionV1:
    def minMeetingRooms(self, intervals: list[list[int]]) -> int:
        m = max(e[1] for e in intervals)
        d = [0] * (m + 1)
        for l, r in intervals:
            # 1. 样例 1 中的一步  d[0]=0, l=0 → d[0]=1。
            d[l] += 1
            d[r] -= 1
        ans = s = 0
        for v in d:
            # 2. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v
            ans = max(ans, s)
        return ans

# 解法 2 · 差分（哈希表）
# 结束时间很大时，长度为 $m$ 的数组浪费空间。改用哈希表只在出现过的端点上加减，按键排序后同样求前缀和最大值。 如果题目中的会议时间跨度很大，那么我们可以使用哈希表来代替差分数组。 我们首先创建一个哈希表 $d$，将每个会议的开始时间和结束时间分别加到哈希表的对应位置上，即 $d[l] = d[l] + 1$，而 $d[r] = d[r] - 1$。 然后，我们将哈希表按照键进行排序，计算哈希表的前缀和，找出前缀和的最大值，即为所需会议室的最小数量。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为会议数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0253.Meeting%20Rooms%20II/README.md
class SolutionV2:
    def minMeetingRooms(self, intervals: list[list[int]]) -> int:
        d = defaultdict(int)
        for l, r in intervals:
            d[l] += 1
            d[r] -= 1
        ans = s = 0
        for _, v in sorted(d.items()):
            # 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v
            ans = max(ans, s)
        return ans

# 解法 3 · 排序
# 时间 O(sort)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/253.%20Meeting%20Rooms%20II
class SolutionV3:
  def minMeetingRooms(self, intervals: list[list[int]]) -> int:
    minHeap = []  # Store the end times of each room.

    for start, end in sorted(intervals):
      # There's no overlap, so we can reuse the same room.
      if minHeap and start >= minHeap[0]:
        heapq.heappop(minHeap)
      heapq.heappush(minHeap, end)

    return len(minHeap)

Solution = SolutionV1
