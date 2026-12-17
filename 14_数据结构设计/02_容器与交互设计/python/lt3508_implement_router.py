# LeetCode 3508 · 设计路由器 / Implement Router · Medium
# 配套笔记  ../LT_3508_数据结构设计_设计路由器.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1485
# https://leetcode.cn/problems/implement-router/
# 哈希表 + 队列 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3508.Implement%20Router/README.md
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

# 解法 1 · 哈希表 + 队列 + 二分查找
# 路由器需同时去重、按到达顺序淘汰最旧包，以及按目的地与时间窗口计数。源地址与目的地不超过 $2× 10^5$，时间戳不超过 $10^9$，三元组需要 $18+18+30$ 位，无法装进一个 $64$ 位整数，因此集合直接保存三元组。队列保存当前缓存，长度达到上限时弹出队首。 同一目的地的时间戳单调追加，转发只移动该目的地的左端指针，故 $getCount$ 可在未转发的后缀上二分。三者合用即可满足所有操作的复杂度要求。
# 对于 addPacket 方法，我们计算数据包的哈希值，如果已经存在于 vis 中，则返回 false；否则将其添加到 vis 中，并检查当前队列的大小是否超过内存限制，如果超过则调用 forwardPacket 方法移除最旧的数据包，然后将新数据包添加到队列中，并将时间戳添加到对应目标地址的时间戳列表中，最后返回 true。时间复杂度为 O(1)。 对于 forwardPacket 方法，如果队列为空则返回空数组；否则移除队列头部的数据包，并从 vis 中删除其哈希值，更新对应目标地址的已转发数据包数量，最后返回该数据包。时间复杂度为 O(1)。 对于 getCount 方法，我们获取对应目标地址的时间戳列表和已转发数据包数量，然后使用二分查找找到时间戳在指定范围内的数量，最后返回该数量。时间复杂度为 O(log n)，其中 n 是时间戳列表的长度。 空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3508.Implement%20Router/README.md
class RouterV1:

    def __init__(self, memoryLimit: int):
        self.lim = memoryLimit
        self.vis = set()
        self.q = deque()
        self.idx = defaultdict(int)
        self.d = defaultdict(list)

    def addPacket(self, source: int, destination: int, timestamp: int) -> bool:
        x = self.f(source, destination, timestamp)
        if x in self.vis:
            return False
        self.vis.add(x)
        if len(self.q) >= self.lim:
            self.forwardPacket()
        self.q.append((source, destination, timestamp))
        self.d[destination].append(timestamp)
        return True

    def forwardPacket(self) -> list[int]:
        if not self.q:
            return []
        s, d, t = self.q.popleft()
        self.vis.remove(self.f(s, d, t))
        self.idx[d] += 1
        return [s, d, t]

    def f(self, a: int, b: int, c: int) -> tuple:
        return (a, b, c)

    def getCount(self, destination: int, startTime: int, endTime: int) -> int:
        ls = self.d[destination]
        k = self.idx[destination]
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        i = bisect_left(ls, startTime, k)
        # 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
        j = bisect_left(ls, endTime + 1, k)
        return j - i


# Your RouterV1 object will be instantiated and called as such:
# obj = RouterV1(memoryLimit)
# param_1 = obj.addPacket(source,destination,timestamp)
# param_2 = obj.forwardPacket()
# param_3 = obj.getCount(destination,startTime,endTime)

Router = RouterV1
