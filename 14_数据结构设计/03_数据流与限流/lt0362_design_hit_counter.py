# LeetCode 362 · 敲击计数器 / Design Hit Counter · Medium
# 14_数据结构设计 / 03_数据流与限流 · 全局 #404
# https://leetcode.cn/problems/design-hit-counter/
# 二分查找、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0362.Design%20Hit%20Counter/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/362.%20Design%20Hit%20Counter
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
# 统计最近 $300$ 秒的点击。时间戳递增。队列弹出过期击亦可，数组加二分更短。 `hit` 追加时间戳；`getHits` 二分第一个 $≥ timestamp-299$ 的位置，长度为右段元素个数。 由于 $timestamp$ 是单调递增的，我们可以使用一个数组 `ts` 来存储所有的 $timestamp$，然后在 `getHits` 方法中使用二分查找找到第一个大于等于 `timestamp - 300 + 1` 的位置，然后返回 `ts` 的长度减去这个位置即可。
# 时间复杂度方面， hit 方法的时间复杂度为 O(1)， getHits 方法的时间复杂度为 O(log n)。其中 n 为 ts 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0362.Design%20Hit%20Counter/README.md
class HitCounterV1:

    def __init__(self):
        self.ts = []

    def hit(self, timestamp: int) -> None:
        self.ts.append(timestamp)

    def getHits(self, timestamp: int) -> int:
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return len(self.ts) - bisect_left(self.ts, timestamp - 300 + 1)


# Your HitCounterV1 object will be instantiated and called as such:
# obj = HitCounterV1()
# obj.hit(timestamp)
# param_2 = obj.getHits(timestamp)

# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return sum(h for t, h in zip(self.timestamps, self.hits)` 给出了这一版最终取值的位置。
# 时间 Constructor: O(1) hit(timestamp: int): O(1) getHits(timestamp: int): O(1)，空间 O(300) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/362.%20Design%20Hit%20Counter
class HitCounterV2:
  def __init__(self):
    self.timestamps = [0] * 300
    self.hits = [0] * 300

  def hit(self, timestamp: int) -> None:
    i = timestamp % 300
    if self.timestamps[i] == timestamp:
      self.hits[i] += 1
    else:
      self.timestamps[i] = timestamp
      self.hits[i] = 1  # Reset the hit count to 1.

  def getHits(self, timestamp: int) -> int:
    return sum(h for t, h in zip(self.timestamps, self.hits)
               if timestamp - t < 300)

HitCounter = HitCounterV1
