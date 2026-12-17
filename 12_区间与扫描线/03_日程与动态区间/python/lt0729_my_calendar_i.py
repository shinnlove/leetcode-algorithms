# LeetCode 729 · 我的日程安排表 I / My Calendar I · Medium
# 配套笔记  ../LT_0729_区间与扫描线_我的日程安排表_I.md
# 有序集合：日程不可重叠，端点可达 10^9，调用约 1000 次。每次与已预订区间线性比较可以通过，但查找插入点更适合有序结构。
# 手算样例 1（参数列表 → 参考结果）  [["MyCalendar","book","book","book"],[[],[10,20],[15,25],[20,30]]] → [null,true,false,true]
# 自测  试着先加入一个冲突区间，再提交一个合法区间。失败的更新是否会影响下一次决策？
# 12_区间与扫描线 / 03_日程与动态区间 · 全局 #530
# https://leetcode.cn/problems/my-calendar-i/
# 有序集合、Iteration、二分查找 Tree
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0729.My%20Calendar%20I/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/my-calendar-i.md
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

# 解法 1 · 有序集合
# 日程不可重叠，端点可达 $10^9$，调用约 $1000$ 次。每次与已预订区间线性比较可以通过，但查找插入点更适合有序结构。 将区间按结束时间排序后，与 $[start,end)$ 相交的只可能是「第一个结束时间大于 $start$」的那一段：若其开始时间仍小于 $end$，则冲突。 有序字典以 $end$ 为键、起点为值。 $bisect\_right(start)$ 定位后做一次相交判断，通过则写入。单次 $O(log n)$。 我们可以使用有序集合来存储日程安排，有序集合可以在 $O(log n)$ 的时间内完成插入、删除、查找操作。有序集合中的元素，按照日程安排的 $endTime$ 从小到大排序。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为日程安排的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0729.My%20Calendar%20I/README.md
class MyCalendarV1:
    def __init__(self):
        self.sd = SortedDict()

    def book(self, start: int, end: int) -> bool:
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        idx = self.sd.bisect_right(start)
        if idx < len(self.sd) and self.sd.values()[idx] < end:
            return False
        self.sd[end] = start
        return True


# Your MyCalendarV1 object will be instantiated and called as such:
# obj = MyCalendarV1()
# param_1 = obj.book(start,end)

# 解法 2 · 逐项维护状态
# Two events overlap if one starts before the other ends and vice versa. For each new booking request, we need to check whether it conflicts with any existing event. We can store all booked events in a list and iterate through them to detect overlaps. If no conflict is found, we add the new event to the list.
# 时间: O(n) for each book() function call. 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/my-calendar-i.md
class MyCalendarV2:

    def __init__(self):
        self.events = []

    def book(self, startTime: int, endTime: int) -> bool:
        for start, end in self.events:
            if startTime < end and start < endTime:
                return False

        self.events.append((startTime, endTime))
        return True

# 解法 3 · 二分查找 Tree
# We can organize events in a binary search tree where each node represents a booked interval. The tree is ordered by start times: intervals that end before a node's start time go to the left subtree, and intervals that start after a node's end time go to the right subtree. When inserting a new interval, we traverse the tree to find where it fits without overlapping any existing node. If it overlaps with a node during travers…
# 时间: O(log n) in average case, O(n) in worst case for each book() function call. 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/my-calendar-i.md
class TreeNodeV3:
    def __init__(self, start: int, end: int):
        self.start = start
        self.end = end
        self.left = None
        self.right = None

class MyCalendarV3:

    def __init__(self):
        self.root = None

    def _insert(self, node: TreeNodeV3, start: int, end: int) -> bool:
        if end <= node.start:
            if not node.left:
                node.left = TreeNodeV3(start, end)
                return True
            return self._insert(node.left, start, end)
        elif start >= node.end:
            if not node.right:
                node.right = TreeNodeV3(start, end)
                return True
            return self._insert(node.right, start, end)
        else:
            return False

    def book(self, startTime: int, endTime: int) -> bool:
        if not self.root:
            self.root = TreeNodeV3(startTime, endTime)
            return True
        return self._insert(self.root, startTime, endTime)

MyCalendar = MyCalendarV1
