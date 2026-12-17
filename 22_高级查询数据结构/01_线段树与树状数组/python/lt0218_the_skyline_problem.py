# LeetCode 218 · 天际线问题 / The Skyline Problem · Hard
# 配套笔记  ../LT_0218_高级查询数据结构_天际线问题.md
# 扫描横坐标事件，维护当前活动建筑最高高度。
# 手算样例 2（参数列表 → 参考结果）  [[[0,2,3],[2,5,3]]] → [[0,3],[5,0]]
# 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
# 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #446
# https://leetcode.cn/problems/the-skyline-problem/
# Merge 排序
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/218.%20The%20Skyline%20Problem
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

# 解法 1 · Merge 排序
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/218.%20The%20Skyline%20Problem
class SolutionV1:
  def getSkyline(self, buildings: list[list[int]]) -> list[list[int]]:
    n = len(buildings)
    if n == 0:
      return []
    if n == 1:
      left, right, height = buildings[0]
      return [[left, height], [right, 0]]

    left = self.getSkyline(buildings[:n // 2])
    right = self.getSkyline(buildings[n // 2:])
    return self._merge(left, right)

  def _merge(self, left: list[list[int]],
             right: list[list[int]]) -> list[list[int]]:
    ans = []
    i = 0  # left's index
    j = 0  # right's index
    leftY = 0
    rightY = 0

    while i < len(left) and j < len(right):
      # Choose the powith smaller x
      if left[i][0] < right[j][0]:
        leftY = left[i][1]  # Update the ongoing `leftY`.
        self._addPoint(ans, left[i][0], max(left[i][1], rightY))
        i += 1
      else:
        rightY = right[j][1]  # Update the ongoing `rightY`.
        self._addPoint(ans, right[j][0], max(right[j][1], leftY))
        j += 1

    while i < len(left):
      self._addPoint(ans, left[i][0], left[i][1])
      i += 1

    while j < len(right):
      self._addPoint(ans, right[j][0], right[j][1])
      j += 1

    return ans

  def _addPoint(self, ans: list[list[int]], x: int, y: int) -> None:
    if ans and ans[-1][0] == x:
      ans[-1][1] = y
      return
    if ans and ans[-1][1] == y:
      return
    # 样例 1 中的一步  x=2, y=10, ans=[] → ans=[[2,10]]。
    ans.append([x, y])

Solution = SolutionV1



# 解法 2 · 扫描线+优先队列
# 建筑互相遮挡，按每个横坐标比较全部高度不可行。轮廓只在左右边界处可能变化，可将这些竖线作为扫描事件。 按横坐标排序后扫描，用优先队列维护当前仍覆盖该线的最高建筑；高度变化处输出关键点，相邻同高则合并。
# 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0218.The%20Skyline%20Problem/README.md
from queue import PriorityQueue


class SolutionV2:
    def getSkyline(self, buildings: list[list[int]]) -> list[list[int]]:
        skys, lines, pq = [], [], PriorityQueue()
        for build in buildings:
            lines.extend([build[0], build[1]])
        # 直接重排 lines 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        lines.sort()
        city, n = 0, len(buildings)
        for line in lines:
            while city < n and buildings[city][0] <= line:
                pq.put([-buildings[city][2], buildings[city][0], buildings[city][1]])
                city += 1
            while not pq.empty() and pq.queue[0][2] <= line:
                pq.get()
            high = 0
            if not pq.empty():
                high = -pq.queue[0][0]
            if len(skys) > 0 and skys[-1][1] == high:
                continue
            skys.append([line, high])
        return skys
