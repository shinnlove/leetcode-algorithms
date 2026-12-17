# LeetCode 933 · 最近的请求次数 / Number of Recent Calls · Easy
# 配套笔记  ../LT_0933_数据结构设计_最近的请求次数.md
# 时间递增时队列删除窗口外请求。
# 手算样例 1（参数列表 → 参考结果）  [["RecentCounter","ping","ping","ping","ping"],[[],[1],[100],[3001],[3002]]] → [null,1,2,3,3]
# 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
# 14_数据结构设计 / 03_数据流与限流 · 全局 #173
# https://leetcode.cn/problems/number-of-recent-calls/
# 队列、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0933.Number%20of%20Recent%20Calls/README.md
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

# 解法 1 · 队列
# $t$ 严格递增，过期请求（小于 $t-3000$）以后也不会再回来。用队列存请求时间，队头过期则弹出，队的大小即窗口内次数。 由题得知，`t` 是严格递增的，当一个元素不满足 `[t - 3000, t]` 条件时，在后续的请求当中，它也不可能满足。 对此，需要将其从记录容器中移除，减少无意义的比较。 可以使用队列。每次将 `t` 进入队尾，同时从队头开始，依次移除小于 `t - 3000` 的元素。然后返回队列的大小（`q.size()`）即可。
# 单次最坏 O(w)、均摊 O(1)，空间 O(w)，w 为当前 3000ms 时间窗内请求数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0933.Number%20of%20Recent%20Calls/README.md
class RecentCounterV1:
    def __init__(self):
        self.q = deque()

    def ping(self, t: int) -> int:
        self.q.append(t)
        while self.q[0] < t - 3000:
            self.q.popleft()
        return len(self.q)


# Your RecentCounterV1 object will be instantiated and called as such:
# obj = RecentCounterV1()
# param_1 = obj.ping(t)

# 解法 2 · 二分查找
# 队列均摊线性，若希望按历史数组查询，因 $t$ 有序，二分定位 $t-3000$ 的左端，答案为后缀长度。空间仍线性，单次查询多一次对数。 `t` 严格单调递增，非常适合用二分查找来定位 `[t-3000, t]` 的左右边界。
# 单次 O(log q)，空间 O(q)；当前固定数组容量按题面最多调用次数分配，q 为累计请求数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0933.Number%20of%20Recent%20Calls/README.md
class RecentCounterV2:
    def __init__(self):
        self.s = []

    def ping(self, t: int) -> int:
        self.s.append(t)
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return len(self.s) - bisect_left(self.s, t - 3000)


# Your RecentCounterV2 object will be instantiated and called as such:
# obj = RecentCounterV2()
# param_1 = obj.ping(t)

RecentCounter = RecentCounterV1
