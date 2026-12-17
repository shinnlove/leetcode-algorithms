# LeetCode 2034 · 股票价格波动 / Stock Price Fluctuation  · Medium
# 配套笔记  ../LT_2034_数据结构设计_股票价格波动.md
# 自测  先建立一个已有条目，再尝试访问不存在的分支。确认只读操作不会意外创建新条目。
# 14_数据结构设计 / 04_索引与文件系统 · 全局 #603
# https://leetcode.cn/problems/stock-price-fluctuation/
# 哈希表 + 有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2034.Stock%20Price%20Fluctuation/README.md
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

# 解法 1 · 哈希表 + 有序集合
# 需支持更正历史时刻的价格，并查询当前价、最高价、最低价，总操作 $10^5$。仅哈希表无法取最值；仅有序集合无法按时间点覆盖。 哈希表 $d$ 存时刻到价格，有序多重集 $ls$ 存当前所有价格。更新时若时刻已存在，先删旧价再插入新价，并维护最大时刻 $last$。 当前价为 $d[last]$，最值取 $ls$ 两端。 我们定义以下几个数据结构或变量，其中： - `d`：表示一个哈希表，用于存储时间戳和对应的价格； - `ls`：表示一个有序集合，用于存储所有的价格； - $last$：表示最后一次更新的时间戳。 那么，我们可以得到以下几个操作：
# - `update(timestamp, price)`：更新时间戳 timestamp 对应的价格为 price。如果 timestamp 已经存在，那么我们需要先将其对应的价格从有序集合中删除，再将其更新为 price。否则，我们直接将其更新为 price。然后，我们需要更新 last 为 `max(last, timestamp)`。时间复杂度为 O(log n)。 - `current()`：返回 last 对应的价格。时间复杂度为 O(1)。 - `maximum()`：返回有序集合中的最大值。时间复杂度为 O(log n)。 - `minimum()`：返回有序集合中的最小值。时间复杂度为 O(log n)。 空间复杂度 O(n)。其中 n 为 update 操作的次数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2034.Stock%20Price%20Fluctuation/README.md
class StockPriceV1:
    def __init__(self):
        self.d = {}
        self.ls = SortedList()
        self.last = 0

    def update(self, timestamp: int, price: int) -> None:
        if timestamp in self.d:
            self.ls.remove(self.d[timestamp])
        self.d[timestamp] = price
        self.ls.add(price)
        self.last = max(self.last, timestamp)

    def current(self) -> int:
        return self.d[self.last]

    def maximum(self) -> int:
        return self.ls[-1]

    def minimum(self) -> int:
        return self.ls[0]


# Your StockPriceV1 object will be instantiated and called as such:
# obj = StockPriceV1()
# obj.update(timestamp,price)
# param_2 = obj.current()
# param_3 = obj.maximum()
# param_4 = obj.minimum()

StockPrice = StockPriceV1
