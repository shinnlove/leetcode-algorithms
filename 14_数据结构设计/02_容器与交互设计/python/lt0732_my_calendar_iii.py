# LeetCode 732 · 我的日程安排表 III / My Calendar III · Hard
# 配套笔记  ../LT_0732_数据结构设计_我的日程安排表_III.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1912
# https://leetcode.cn/problems/my-calendar-iii/
# 线段树、有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0732.My%20Calendar%20III/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/732.%20My%20Calendar%20III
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

# 解法 1 · 线段树
# 每次预订后要返回当前最大重叠次数，调用不超过 $400$。差分扫描也能做，但每次仍需扫完全部关键点。 与「我的日程 II」相同，这是区间加一后的全局最大覆盖。动态开点线段树维护区间最大值，预订即修改，再查询整段即可。 节点存最大值与懒加标记，值域仍是 $10^9$。单次 $O(log n)$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示日程安排的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0732.My%20Calendar%20III/README.md
class NodeV1:
    def __init__(self, l, r):
        self.left = None
        self.right = None
        self.l = l
        self.r = r
        self.mid = (l + r) >> 1
        self.v = 0
        self.add = 0


class SegmentTreeV1:
    def __init__(self):
        self.root = NodeV1(1, int(1e9 + 1))

    def modify(self, l: int, r: int, v: int, node: NodeV1 = None):
        if l > r:
            return
        if node is None:
            node = self.root
        if node.l >= l and node.r <= r:
            node.v += v
            node.add += v
            return
        self.pushdown(node)
        if l <= node.mid:
            self.modify(l, r, v, node.left)
        if r > node.mid:
            self.modify(l, r, v, node.right)
        self.pushup(node)

    def query(self, l: int, r: int, node: NodeV1 = None) -> int:
        if l > r:
            return 0
        if node is None:
            node = self.root
        if node.l >= l and node.r <= r:
            return node.v
        self.pushdown(node)
        v = 0
        if l <= node.mid:
            # 1. v 是滚动维护的历史最大值。新候选 self.query(l, r, node.left) 不能改进时保留原值。
            v = max(v, self.query(l, r, node.left))
        if r > node.mid:
            # 2. v 是滚动维护的历史最大值。新候选 self.query(l, r, node.right) 不能改进时保留原值。
            v = max(v, self.query(l, r, node.right))
        return v

    def pushup(self, node: NodeV1):
        node.v = max(node.left.v, node.right.v)

    def pushdown(self, node: NodeV1):
        if node.left is None:
            node.left = NodeV1(node.l, node.mid)
        if node.right is None:
            node.right = NodeV1(node.mid + 1, node.r)
        if node.add:
            node.left.v += node.add
            node.right.v += node.add
            node.left.add += node.add
            node.right.add += node.add
            node.add = 0


class MyCalendarThreeV1:
    def __init__(self):
        self.tree = SegmentTreeV1()

    def book(self, start: int, end: int) -> int:
        self.tree.modify(start + 1, end, 1)
        return self.tree.query(1, int(1e9 + 1))


# Your MyCalendarThreeV1 object will be instantiated and called as such:
# obj = MyCalendarThreeV1()
# param_1 = obj.book(start,end)

# 解法 2 · 有序集合
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/732.%20My%20Calendar%20III
from sortedcontainers import SortedDict


class MyCalendarThreeV2:
  def __init__(self):
    self.line = SortedDict()

  def book(self, start: int, end: int) -> int:
    self.line[start] = self.line.get(start, 0) + 1
    self.line[end] = self.line.get(end, 0) - 1

    ans = 0
    activeEvents = 0

    for count in self.line.values():
      activeEvents += count
      # ans 是滚动维护的历史最大值。新候选 activeEvents 不能改进时保留原值。
      ans = max(ans, activeEvents)

    return ans

MyCalendarThree = MyCalendarThreeV1
