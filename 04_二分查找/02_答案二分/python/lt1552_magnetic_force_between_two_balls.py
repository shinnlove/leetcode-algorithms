# LeetCode 1552 · 两球之间的磁力 / Magnetic Force Between Two Balls · Medium
# 配套笔记  ../LT_1552_二分查找_两球之间的磁力.md
# 间距越大越难放满，求最大可行间距。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,7],3] → 3
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #498
# https://leetcode.cn/problems/magnetic-force-between-two-balls/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1552.Magnetic%20Force%20Between%20Two%20Balls/README.md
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

# 解法 1 · 二分查找
# 在篮子上放 $m$ 个球，最大化任意两球间距的最小值。位置坐标达 $10^9$，不能按间距枚举所有放法； $n≤ 10^5$，需要更快的判定。 间距越大能放下的球越少，存在单调性。排序后二分间距 $f$，从左到右贪心：与上一球距离至少为 $f$ 才放入。用「无法放下 $m$ 个」作为二分键，第一个失败的 $f$ 的前驱即为最大可行间距。 我们注意到，任意两球间的最小磁力越大，能够放入的球的数量就越少，这存在着单调性。我们可以使用二分查找，找到最大的最小磁力，使得能够放入的球的数量不小于 $m$。 我们首先对篮子的位置进行排序，然后使用二分查找的方法，定义二分查找的左边界 $l = 1$，右边界 $r = position[n - 1]$，其中 $n$ 为篮子的数量。在每次二分查找的过程中，我们计算取中值 $m = (l + r + 1) / 2$，然后判断是否存在一种放置球的方法，使得能够放入的球的数量不小于 $m$。
# 时间复杂度 O(n log n + n log M)，空间复杂度 O(log n)。其中 n 和 M 分别为篮子的数量和篮子的位置的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1552.Magnetic%20Force%20Between%20Two%20Balls/README.md
class SolutionV1:
    def maxDistance(self, position: list[int], m: int) -> int:
        def check(f: int) -> bool:
            prev = -inf
            cnt = 0
            for curr in position:
                if curr - prev >= f:
                    prev = curr
                    # 1. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += 1
            return cnt < m

        # 2. 先使 position 有序，后面的二分才能根据中点判断整侧元素。
        position.sort()
        l, r = 1, position[-1]
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(l, r + 1), True, key=check)

Solution = SolutionV1



# 解法 2 · 二分查找、排序、双指针
# 时间 O(sort + nlog (max - min))，空间 O(sort)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1552.%20Magnetic%20Force%20Between%20Two%20Balls
class SolutionV2:
  def maxDistance(self, position: list[int], m: int) -> int:
    # 1. 先把 position 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
    position.sort()

    l = 1
    r = position[-1] - position[0]

    def numBalls(force: int) -> int:
      balls = 0
      prevPosition = -force
      for pos in position:
        if pos - prevPosition >= force:
          balls += 1
          prevPosition = pos
      return balls

    while l < r:
      # 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
      mid = r - (r - l) // 2
      if numBalls(mid) >= m:
        l = mid
      else:
        r = mid - 1

    return l



# 解法 3 · 二分查找、排序
# 时间 O(nlogn + nlogr), r is the range of positions，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/magnetic-force-between-two-balls.cpp
# Time:  O(nlogn + nlogr), r is the range of positions
# Space: O(1)

class SolutionV3(object):
    def maxDistance(self, position, m):
        """
        :type position: List[int]
        :type m: int
        :rtype: int
        """
        def check(position, m, x):
            count, prev = 1, position[0]
            for i in range(1, len(position)):
                if position[i]-prev >= x:
                    # 1. 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    count += 1
                    prev = position[i]
            return count >= m
        
        # 2. 先使 position 有序，后面的二分才能根据中点判断整侧元素。
        position.sort()
        left, right = 1, position[-1]-position[0]
        while left <= right:
            # 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = left + (right-left)//2
            if not check(position, m, mid):
                right = mid-1
            else:
                left = mid+1
        return right
