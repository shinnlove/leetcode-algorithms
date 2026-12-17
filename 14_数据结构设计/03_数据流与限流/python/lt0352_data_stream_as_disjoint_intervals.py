# LeetCode 352 · 将数据流变为多个不相交区间 / Data Stream as Disjoint Intervals · Hard
# 配套笔记  ../LT_0352_数据结构设计_将数据流变为多个不相交区间.md
# 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
# 14_数据结构设计 / 03_数据流与限流 · 全局 #1574
# https://leetcode.cn/problems/data-stream-as-disjoint-intervals/
# 题解实现、哈希集合 + 排序、Ordered Map
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0352.Data%20Stream%20as%20Disjoint%20Intervals/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/data-stream-as-disjoint-intervals.md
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

# 解法 1 · 维护互不重叠的有序区间
# 数据流中的整数要动态合并成不相交区间。每次全排序再合并偏慢。有序映射按左端点维护区间，插入只影响左右邻居。 用 `bisect` 找到后继与前驱：若正好填上两边空隙则合并三段；只贴一侧则扩展该段；否则新建单点。`getIntervals` 直接列出有序值。
# 设 s 为不相交区间数。平衡树插入、查邻居和合并 O(log(s+1))，getIntervals 输出 O(s)，索引 O(s)。使用数组插入时移动可为 O(s)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0352.Data%20Stream%20as%20Disjoint%20Intervals/README.md
class SummaryRangesV1:
    def __init__(self):
        self.mp = SortedDict()

    def addNum(self, val: int) -> None:
        n = len(self.mp)
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        ridx = self.mp.bisect_right(val)
        lidx = n if ridx == 0 else ridx - 1
        keys = self.mp.keys()
        values = self.mp.values()
        if (
            lidx != n
            and ridx != n
            and values[lidx][1] + 1 == val
            and values[ridx][0] - 1 == val
        ):
            self.mp[keys[lidx]][1] = self.mp[keys[ridx]][1]
            self.mp.pop(keys[ridx])
        elif lidx != n and val <= values[lidx][1] + 1:
            self.mp[keys[lidx]][1] = max(val, self.mp[keys[lidx]][1])
        elif ridx != n and val >= values[ridx][0] - 1:
            self.mp[keys[ridx]][0] = min(val, self.mp[keys[ridx]][0])
        else:
            self.mp[val] = [val, val]

    def getIntervals(self) -> list[list[int]]:
        return list(self.mp.values())


# # Your SummaryRangesV1 object will be instantiated and called as such:
# # obj = SummaryRangesV1()
# # obj.addNum(val)
# # param_2 = obj.getIntervals()

# 解法 2 · 哈希集合 + 排序
# The brute force approach stores duplicates, which wastes space and processing time during sorting. By using a hash set instead of a list, we automatically eliminate duplicates. This makes the interval computation cleaner since we only deal with unique values.
# 时间: 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/data-stream-as-disjoint-intervals.md
class SummaryRangesV2:

    def __init__(self):
        self.arr = set()

    def addNum(self, value: int) -> None:
        self.arr.add(value)

    def getIntervals(self) -> List[List[int]]:
        if not self.arr:
            return []

        lst = sorted(list(self.arr))
        n = len(lst)
        start = lst[0]
        res = []
        for i in range(1, n):
            if lst[i] - lst[i - 1] > 1:
                res.append([start, lst[i - 1]])
                start = lst[i]

        res.append([start, lst[n - 1]])
        return res

# 解法 3 · Ordered Map
# Using an ordered map (like TreeMap or SortedDict), we can maintain elements in sorted order as they are inserted. This eliminates the need to sort during `getIntervals()`. We simply iterate through the keys in order and merge consecutive numbers into intervals on the fly.
# 时间: 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/data-stream-as-disjoint-intervals.md
from sortedcontainers import SortedDict

class SummaryRangesV3:
    def __init__(self):
        self.treeMap = SortedDict()

    def addNum(self, value: int) -> None:
        self.treeMap[value] = True

    def getIntervals(self) -> List[List[int]]:
        res = []
        for n in self.treeMap:
            if res and res[-1][1] + 1 == n:
                res[-1][1] = n
            else:
                res.append([n, n])
        return res

SummaryRanges = SummaryRangesV1
