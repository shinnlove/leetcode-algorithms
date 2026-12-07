# LeetCode 3369 · 设计数组统计跟踪器 / Design an Array Statistics Tracker  · Hard
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1859
# https://leetcode.cn/problems/design-an-array-statistics-tracker/
# 队列 + 哈希表 + 有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3369.Design%20an%20Array%20Statistics%20Tracker/README.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 队列 + 哈希表 + 有序集合
# 需支持入队、删最早元素，以及 $O(log n)$ 查询均值、中位数与众数。操作次数至 $10^5$。 队列保序，总和 $s$ 支撑均值；有序表 $sl$ 按下标取中位数；另一有序表按 $(-cnt,value)$ 取众数。 更新频率时先删旧对再插新对，保证众数集合与计数一致。
# 在 addNumber 方法中，我们将数字添加到队列 q 中，将数字添加到有序集合 sl 中，然后先将数字及其出现次数从有序集合 sl2 中删除，再更新数字的出现次数，最后将数字及其出现次数添加到有序集合 sl2 中，并更新所有数字的和。时间复杂度为 O(log n)。 在 removeFirstAddedNumber 方法中，我们从队列 q 中删除最早添加的数字，从有序集合 sl 中删除数字，然后先将数字及其出现次数从有序集合 sl2 中删除，再更新数字的出现次数，最后将数字及其出现次数添加到有序集合 sl2 中，并更新所有数字的和。时间复杂度为 O(log n)。 在 getMean 方法中，我们返回所有数字的和除以数字的数量，时间复杂度为 O(1)。 在 getMedian 方法中，我们返回有序集合 sl 中的第 len(q) / 2 个数字，时间复杂度为 O(1) 或 O(log n)。 在 getMode 方法中，我们返回有序集合 sl2 中的第一个数字，时间复杂度 O(…
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3369.Design%20an%20Array%20Statistics%20Tracker/README.md
class StatisticsTrackerV1:
    def __init__(self):
        self.q = deque()
        self.s = 0
        self.cnt = defaultdict(int)
        self.sl = SortedList()
        self.sl2 = SortedList(key=lambda x: (-x[1], x[0]))

    def addNumber(self, number: int) -> None:
        self.q.append(number)
        self.sl.add(number)
        self.sl2.discard((number, self.cnt[number]))
        self.cnt[number] += 1
        self.sl2.add((number, self.cnt[number]))
        self.s += number

    def removeFirstAddedNumber(self) -> None:
        # 从队首取出待扩展状态；新发现的状态从队尾加入。
        number = self.q.popleft()
        self.sl.remove(number)
        self.sl2.discard((number, self.cnt[number]))
        self.cnt[number] -= 1
        self.sl2.add((number, self.cnt[number]))
        self.s -= number

    def getMean(self) -> int:
        return self.s // len(self.q)

    def getMedian(self) -> int:
        return self.sl[len(self.q) // 2]

    def getMode(self) -> int:
        return self.sl2[0][0]


# Your StatisticsTrackerV1 object will be instantiated and called as such:
# obj = StatisticsTrackerV1()
# obj.addNumber(number)
# obj.removeFirstAddedNumber()
# param_3 = obj.getMean()
# param_4 = obj.getMedian()
# param_5 = obj.getMode()

StatisticsTracker = StatisticsTrackerV1

from sortedcontainers import SortedDict, SortedSet, SortedList

# 解法 2 · 堆、广度优先搜索、哈希计数
# 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
# 时间 Constructor: O(n) addNumber(number: int): O(log addNumber()) removeFirstAddedNumber(): O(log addNumber(number: int)) getMean(): O(1) getMedian(): O(1) getMode(): O(addNumber(number: int))，空间 O(addNumber(number: int))
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3369.%20Design%20an%20Array%20Statistics%20Tracker
from sortedcontainers import SortedList


class StatisticsTrackerV2:
  def __init__(self):
    self.q = collections.deque()
    self.count = collections.Counter()
    self.sortedList = SortedList()
    self.modeMaxHeap = []  # (frequency, number)
    self.sum = 0

  def addNumber(self, number: int) -> None:
    self.q.append(number)
    self.count[number] += 1
    self.sortedList.add(number)
    heapq.heappush(self.modeMaxHeap, (-self.count[number], number))
    self.sum += number

  def removeFirstAddedNumber(self) -> None:
    # 从队首取出待扩展状态；新发现的状态从队尾加入。
    number = self.q.popleft()
    self.count[number] -= 1
    self.sortedList.remove(number)
    # Note: No need to update the heap now; we'll clean up stale entries when
    # getting the mode.
    self.sum -= number

  def getMean(self) -> int:
    return self.sum // len(self.q)

  def getMedian(self) -> int:
    return self.sortedList[len(self.sortedList) // 2]

  def getMode(self) -> int:
    # Removes stale heap entries where frequency no longer matches.
    while self.modeMaxHeap:
      frequency = -self.modeMaxHeap[0][0]
      number = self.modeMaxHeap[0][1]
      if self.count[number] == frequency:
        return number
      # 取出当前优先级最高的候选，后续更新可能产生新的候选。
      heapq.heappop(self.modeMaxHeap)
