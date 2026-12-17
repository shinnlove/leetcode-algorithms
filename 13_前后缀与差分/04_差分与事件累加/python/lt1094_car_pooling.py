# 学习笔记：../LT_1094_前后缀与差分_拼车.md
# LeetCode 1094 · 拼车 / Car Pooling · Medium
# 13_前后缀与差分 / 04_差分与事件累加 · 全局 #367
# https://leetcode.cn/problems/car-pooling/
# 差分数组、小顶堆、扫描线
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1094.Car%20Pooling/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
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
# 每趟车程只影响上车和下车两个地点的净变化。累加变化量后得到驶离各站时的车内人数。
# 时间 O(n + D)，空间 O(D)，D 为数组长度，至多 1001。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1094.Car%20Pooling/README.md
class SolutionV1:
    def carPooling(self, trips: list[list[int]], capacity: int) -> bool:
        mx = max(e[2] for e in trips)
        # 1. 站点编号可从 0 开始，末站也要能写入下车事件。
        d = [0] * (mx + 1)
        for x, f, t in trips:
            # 2. 从 f 到 t 前一段均占座。累计同站的多笔变化，直接赋值会覆盖前一笔。
            d[f] += x
            d[t] -= x
        # 3. s 是处理完本站所有上下车后的人数。满座仍合法，只有严格超过容量才失败。
        return all(s <= capacity for s in accumulate(d))

# 解法 2 · 小顶堆
# 按上车位置处理行程。堆顶是最先到达的下车位置，每次上车前先释放所有到站或过站的座位。
# 时间 O(n log n)，空间 O(n)。
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
class SolutionV2:
    def carPooling(self, trips: List[List[int]], capacity: int) -> bool:
        # 1. 将行程按上车站从小到大排序，才能确定哪些乘客已经离开。
        trips.sort(key=lambda t: t[1])

        minHeap = []  # pair of [end, numPassengers]
        curPass = 0

        for numPass, start, end in trips:
            # 2. 同站换乘可以复用座位。用循环处理所有已经到站的行程，不能只弹一次。
            while minHeap and minHeap[0][0] <= start:
                curPass -= heapq.heappop(minHeap)[1]

            # 3. 加上这一批乘客后检查容量。随后把他们的下车站和人数一起入堆。
            curPass += numPass
            if curPass > capacity:
                return False

            heapq.heappush(minHeap, [end, numPass])

        return True

# 解法 3 · 扫描线
# 保留每个位置的上车和下车事件。位置相同时负数排在正数前面，保证先下车再上车。
# 时间 O(n log n)，空间 O(n)。
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/car-pooling.md
class SolutionV3:
    def carPooling(self, trips: List[List[int]], capacity: int) -> bool:
        # 1. 每次乘车拆为起点的正事件和终点的负事件，共 2n 项。
        points = []
        for passengers, start, end in trips:
            points.append([start, passengers])
            points.append([end, -passengers])

        # 2. 先比位置，再比变化量。这样同一站先下后上，避免人数暂时虚高。
        points.sort()
        curPass = 0
        # 3. 两个相邻事件之间人数不变，跳过所有无事件的站点。
        for point, passengers in points:
            curPass += passengers
            if curPass > capacity:
                return False

        return True

Solution = SolutionV1
