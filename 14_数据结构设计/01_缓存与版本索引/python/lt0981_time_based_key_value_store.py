# LeetCode 981 · 基于时间的键值存储 / Time Based Key-Value Store · Medium
# 配套笔记  ../LT_0981_数据结构设计_基于时间的键值存储.md
# 每个键保存按时间排序的历史，查找最后一个不晚于查询的值。
# 自测  连续访问同一个键，再覆盖旧值，核对条目数量、访问顺序或历史版本是否仍符合接口约定。
# 14_数据结构设计 / 01_缓存与版本索引 · 全局 #184
# https://leetcode.cn/problems/time-based-key-value-store/
# 哈希表 + 有序集合（或二分查找）、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0981.Time%20Based%20Key-Value%20Store/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-based-key-value-store.md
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

# 解法 1 · 哈希表 + 有序集合（或二分查找）
# $set$ 的时间戳严格递增，同一 key 的历史天然有序。 $get$ 要不超过给定时间戳的最近一次值，线性扫描在 $2× 10^5$ 次调用下偏慢。按 key 存 $(timestamp,value)$ 列表，查询时二分上界即可。 我们可以用哈希表 $kvt$ 记录键值对，其中键为字符串 $key$，值为一个有序集合，集合中的每个元素为一个二元组 $(timestamp, value)$，表示键 $key$ 在时间戳 $timestamp$ 时对应的值为 $value$。 当我们需要查询键 $key$ 在时间戳 $timestamp$ 时对应的值时，我们可以通过有序集合的方法找到最大的时间戳 $timestamp'$，使得 $timestamp' ≤ timestamp$，然后返回对应的值即可。
# 时间复杂度方面，对于 set 操作，由于哈希表的插入操作的时间复杂度为 O(1)，因此时间复杂度为 O(1)。对于 get 操作，由于哈希表的查找操作的时间复杂度为 O(1)，而有序集合的查找操作的时间复杂度为 O(log n)，因此时间复杂度为 O(log n)。空间复杂度为 O(n)，其中 n 为 set 操作的次数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0981.Time%20Based%20Key-Value%20Store/README.md
class TimeMapV1:
    def __init__(self):
        self.ktv = defaultdict(list)

    def set(self, key: str, value: str, timestamp: int) -> None:
        self.ktv[key].append((timestamp, value))

    def get(self, key: str, timestamp: int) -> str:
        if key not in self.ktv:
            return ''
        tv = self.ktv[key]
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        i = bisect_right(tv, (timestamp, chr(127)))
        return tv[i - 1][1] if i else ''


# Your TimeMapV1 object will be instantiated and called as such:
# obj = TimeMapV1()
# obj.set(key,value,timestamp)
# param_2 = obj.get(key,timestamp)

# 解法 2 · 枚举所有候选
# We want to store values for a key along with timestamps, and when someone asks for a value at a given time, we must return the latest value set at or before that timestamp. The brute-force idea is: store everything as-is, and while retrieving, look through all timestamps for that key and pick the best match. It's easy to implement, but slow because we scan all timestamps every time we call `get()`.
# 时间: O(1) for set() and O(n) for get(). 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-based-key-value-store.md
class TimeMapV2:

    def __init__(self):
        self.keyStore = {}

    def set(self, key: str, value: str, timestamp: int) -> None:
        if key not in self.keyStore:
            self.keyStore[key] = {}
        if timestamp not in self.keyStore[key]:
            self.keyStore[key][timestamp] = []
        self.keyStore[key][timestamp].append(value)

    def get(self, key: str, timestamp: int) -> str:
        if key not in self.keyStore:
            return ""
        seen = -1

        for time in self.keyStore[key]:
            if time <= timestamp:
                # seen 是滚动维护的历史最大值。新候选 time 不能改进时保留原值。
                seen = max(seen, time)
        return "" if seen == -1 else self.keyStore[key][seen][-1]

TimeMap = TimeMapV1
