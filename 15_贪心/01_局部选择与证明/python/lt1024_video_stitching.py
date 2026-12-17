# LeetCode 1024 · 视频拼接 / Video Stitching · Medium
# 配套笔记  ../LT_1024_贪心_视频拼接.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,2],[4,6],[8,10],[1,9],[1,5],[5,9]],10] → 3
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1230
# https://leetcode.cn/problems/video-stitching/
# 贪心、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1024.Video%20Stitching/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1024.%20Video%20Stitching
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

# 解法 1 · 贪心
# 区间数量与时间上界均不超过 $100$，枚举子集可以覆盖 $[0,time]$，但子集数为指数。同一起点只需保留右端最远的片段，问题化成「从当前位置能跳到的最远覆盖」。 这与跳跃游戏相同：记下每个起点的最远终点 $last[i]$，从左扫描维护当前可达 $mx$；若 $mx$ 停在 $i$，则无法前进。每越过上一段的右端 $pre$ 就增加一段。 一遍扫描得到最少片段数，或在断开时返回 $-1$。
# 时间复杂度 O(n+m)，空间复杂度 O(m)。其中 n 和 m 分别是数组 clips 的长度和 time 的值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1024.Video%20Stitching/README.md
class SolutionV1:
    def videoStitching(self, clips: list[list[int]], time: int) -> int:
        last = [0] * time
        for a, b in clips:
            if a < time:
                # 1. 样例 1 中的一步  a=0, last[0]=0, b=2 → last[0]=2。
                last[a] = max(last[a], b)
        ans = mx = pre = 0
        for i, v in enumerate(last):
            # 2. mx 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
            mx = max(mx, v)
            if mx <= i:
                return -1
            if pre == i:
                # 3. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
                pre = mx
        return ans

# 解法 2 · 排序
# 时间 O(nlog n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1024.%20Video%20Stitching
class SolutionV2:
  def videoStitching(self, clips: list[list[int]], time: int) -> int:
    ans = 0
    end = 0
    farthest = 0

    # 1. 直接重排 clips 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    clips.sort()

    i = 0
    while farthest < time:
      while i < len(clips) and clips[i][0] <= end:
        # 2. farthest 是滚动维护的历史最大值。新候选 clips[i][1] 不能改进时保留原值。
        farthest = max(farthest, clips[i][1])
        i += 1
      if end == farthest:
        return -1
      # 3. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += 1
      end = farthest

    return ans

Solution = SolutionV1
