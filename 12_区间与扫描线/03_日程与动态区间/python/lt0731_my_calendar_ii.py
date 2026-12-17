# LeetCode 731 · 我的日程安排表 II / My Calendar II · Medium
# 配套笔记  ../LT_0731_区间与扫描线_我的日程安排表_II.md
# 自测  试着先加入一个冲突区间，再提交一个合法区间。失败的更新是否会影响下一次决策？
# 12_区间与扫描线 / 03_日程与动态区间 · 全局 #1065
# https://leetcode.cn/problems/my-calendar-ii/
# 差分、线段树
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0731.My%20Calendar%20II/README.md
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

# 解法 1 · 差分
# 允许双重预订、禁止三重。端点仍到 $10^9$，调用 $1000$ 次。若维护每个已订区间再两两查重，需要额外记录双重区间，实现较碎。 覆盖次数随时间的变化可用差分数组描述：起点 $+1$、终点 $-1$。扫描有序时间点上的前缀和，一旦超过 $2$ 便拒绝并回滚本次差分。 值域大，用有序字典代替数组即可。每次预订扫描当前关键点，时间 $O(n)$，总 $O(n^2)$，在 $1000$ 次调用下可通过。 我们可以利用差分的思想，将每个时间点的预定情况记录下来，然后遍历所有时间点，统计当前时间点的预定情况，如果预定次数超过 $2$ 次，则返回 $false$。否则，返回 $true$。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 表示日程安排的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0731.My%20Calendar%20II/README.md
class MyCalendarTwoV1:
    def __init__(self):
        self.sd = SortedDict()

    def book(self, startTime: int, endTime: int) -> bool:
        self.sd[startTime] = self.sd.get(startTime, 0) + 1
        self.sd[endTime] = self.sd.get(endTime, 0) - 1
        s = 0
        for v in self.sd.values():
            # 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v
            if s > 2:
                self.sd[startTime] -= 1
                self.sd[endTime] += 1
                return False
        return True


# Your MyCalendarTwoV1 object will be instantiated and called as such:
# obj = MyCalendarTwoV1()
# param_1 = obj.book(startTime,endTime)

# 解法 2 · 线段树
# 方法一每次要扫完全部关键点。区间加一、查询区间最大覆盖，正是带懒标记的线段树。 值域 $10^9$，动态开点维护区间最大值。先查询 $[start,end)$ 的最大覆盖，若已为 $2$ 则拒绝，否则区间加一。单次 $O(log n)$。 线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 $log(width)$。更新某个元素的值，只需要更新 $log(width)$ 个区间，并且这些区间都包含在一个包含该元素的大区间内。区间修改时，需要使用懒标记保证效率。 - 线段树的每个节点代表一个区间； - 线段树具有唯一的根节点，代表的区间是整个统计范围，如 $[1,N]$； - 线段树的每个叶子节点代表一个长度为 $1$ 的元区间 $[x, x]$； - 对于每个内部节点 $[l,r]$，它的左儿子是 $[l,mid]$，右儿子是 $[mid+1,r]$, 其中 $mid = ⌊(l+r)/2⌋$ (即向下取整)。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示日程安排的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0731.My%20Calendar%20II/README.md
class NodeV2:
    def __init__(self, l: int, r: int):
        self.left = None
        self.right = None
        self.l = l
        self.r = r
        self.mid = (l + r) >> 1
        self.v = 0
        self.add = 0


class SegmentTreeV2:
    def __init__(self):
        self.root = NodeV2(1, 10**9 + 1)

    def modify(self, l: int, r: int, v: int, node: NodeV2 = None):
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

    def query(self, l: int, r: int, node: NodeV2 = None) -> int:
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

    def pushup(self, node: NodeV2):
        node.v = max(node.left.v, node.right.v)

    def pushdown(self, node: NodeV2):
        if node.left is None:
            node.left = NodeV2(node.l, node.mid)
        if node.right is None:
            node.right = NodeV2(node.mid + 1, node.r)
        if node.add:
            node.left.v += node.add
            node.right.v += node.add
            node.left.add += node.add
            node.right.add += node.add
            node.add = 0


class MyCalendarTwoV2:
    def __init__(self):
        self.tree = SegmentTreeV2()

    def book(self, startTime: int, endTime: int) -> bool:
        if self.tree.query(startTime + 1, endTime) >= 2:
            return False
        self.tree.modify(startTime + 1, endTime, 1)
        return True


# Your MyCalendarTwoV2 object will be instantiated and called as such:
# obj = MyCalendarTwoV2()
# param_1 = obj.book(startTime,endTime)

MyCalendarTwo = MyCalendarTwoV1
