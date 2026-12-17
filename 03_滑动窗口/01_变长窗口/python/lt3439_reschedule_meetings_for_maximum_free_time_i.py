# LeetCode 3439 · 重新安排会议得到最多空余时间 I / Reschedule Meetings for Maximum Free Time I · Medium
# 配套笔记  ../LT_3439_滑动窗口_重新安排会议得到最多空余时间_I.md
# 手算样例 1（参数列表 → 参考结果）  [5,1,[1,3],[2,5]] → 2
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #773
# https://leetcode.cn/problems/reschedule-meetings-for-maximum-free-time-i/
# 滑动窗口、滑动窗口（空间优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3439.Reschedule%20Meetings%20for%20Maximum%20Free%20Time%20I/README.md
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

# 解法 1 · 滑动窗口
# 会议已按时间排好且互不重叠。重排至多 $k$ 个会议，等价于把它们挤到一边，从而合并两侧的空闲段。 $n≤ 10^5$，不能枚举被移动的子集。相邻空闲段有 $n+1$ 个，移动 $k$ 个会议最多把连续 $k+1$ 段空闲拼在一起。 先算出各空闲长度放入 $nums$，再对长度为 $k+1$ 的窗口求和取最大。窗口和即一次合法重排能得到的最长空闲。 题目相当于把相邻的空闲时间段合并成一个更长的空闲时间段。一共有 $n + 1$ 个空闲时间段，分别是： - 第一个空闲时间段是从活动开始到第一个会议开始的时间段； - 中间的 $n - 1$ 个空闲时间段是相邻两个会议之间的时间段； - 最后一个空闲时间段是最后一个会议结束到活动结束的时间段。 题目最多可以重新安排 $k$ 个会议，等价于最多可以合并 $k + 1$ 个空闲时间段。我们需要找到这 $k + 1$ 个空闲时间段的最大长度。 我们可以将这些空闲时间段的长度存储在一个数组中 $nums$ 中。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是会议的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3439.Reschedule%20Meetings%20for%20Maximum%20Free%20Time%20I/README.md
class SolutionV1:
    def maxFreeTime(
        self, eventTime: int, k: int, startTime: list[int], endTime: list[int]
    ) -> int:
        # 1. 样例 1 中的一步  startTime[0]=1 → nums=[1]。
        nums = [startTime[0]]
        for i in range(1, len(endTime)):
            nums.append(startTime[i] - endTime[i - 1])
        nums.append(eventTime - endTime[-1])
        ans = s = 0
        for i, x in enumerate(nums):
            # 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x
            if i >= k:
                # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s)
                s -= nums[i - k]
        return ans

# 解法 2 · 滑动窗口（空间优化）
# 方法一已经在线性时间内得到正确窗口和，但额外数组保存了全部空闲长度。 第 $i$ 段空闲由端点公式直接算出，不必预先存下。 用 $f(i)$ 在滑动窗口中即时取值，空间降为 $O(1)$，时间和结论与方法一相同。 在方法一中，我们使用了一个数组来存储空闲时间段的长度。实际上，我们不需要存储整个数组，可以用一个函数 $f(i)$ 来表示第 $i$ 个空闲时间段的长度。这样可以节省空间。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是会议的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3439.Reschedule%20Meetings%20for%20Maximum%20Free%20Time%20I/README.md
class SolutionV2:
    def maxFreeTime(
        self, eventTime: int, k: int, startTime: list[int], endTime: list[int]
    ) -> int:
        def f(i: int) -> int:
            if i == 0:
                return startTime[0]
            if i == len(endTime):
                return eventTime - endTime[-1]
            return startTime[i] - endTime[i - 1]

        ans = s = 0
        for i in range(len(endTime) + 1):
            # 1. 本轮对 s 的贡献是 f(i)。手推时保留累加前后的两个值，检查是否多算了一次。
            s += f(i)
            if i >= k:
                # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s)
                s -= f(i - k)
        return ans

Solution = SolutionV1
