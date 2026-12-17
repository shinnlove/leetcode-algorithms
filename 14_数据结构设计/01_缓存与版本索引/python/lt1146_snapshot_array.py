# LeetCode 1146 · 快照数组 / Snapshot Array · Medium
# 配套笔记  ../LT_1146_数据结构设计_快照数组.md
# 按下标保存版本变更记录，snap 只推进版本号。
# 手算样例 1（参数列表 → 参考结果）  [["SnapshotArray","set","snap","set","get"],[[3],[0,5],[],[0,6],[0,0]]] → [null,null,0,null,5]
# 自测  连续访问同一个键，再覆盖旧值，核对条目数量、访问顺序或历史版本是否仍符合接口约定。
# 14_数据结构设计 / 01_缓存与版本索引 · 全局 #294
# https://leetcode.cn/problems/snapshot-array/
# 数组 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1146.Snapshot%20Array/README.md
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

# 解法 1 · 数组 + 二分查找
# 每次 `snap` 若复制整个数组，空间与快照次数、长度之积成正比。每个下标只记录「快照编号 $\to$ 值」的变更历史，`set` 追加当前快照号与新值。`get` 在该下标的有序历史上二分到 $≤ snap\_id$ 的最后一次修改；若无修改则默认为 $0$。 我们维护一个长度为 $length$ 的数组，数组中的每个元素是一个列表，用来存储每次设置的值以及对应的快照 ID。
# 调用 set 方法时，将值和快照 ID 添加到对应索引的列表中。时间复杂度 O(1)。 调用 snap 方法时，我们先将快照 ID 加一，然后返回快照 ID 减一。时间复杂度 O(1)。 调用 get 方法时，我们使用二分查找找到对应位置的第一个快照 ID 大于 snap\_id 的值，然后返回前一个的值。如果找不到，则返回 0。时间复杂度 O(log n)。 空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1146.Snapshot%20Array/README.md
class SnapshotArrayV1:

    def __init__(self, length: int):
        self.arr = [[] for _ in range(length)]
        self.i = 0

    def set(self, index: int, val: int) -> None:
        self.arr[index].append((self.i, val))

    def snap(self) -> int:
        self.i += 1
        return self.i - 1

    def get(self, index: int, snap_id: int) -> int:
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        i = bisect_left(self.arr[index], (snap_id, inf)) - 1
        return 0 if i < 0 else self.arr[index][i][1]


# Your SnapshotArrayV1 object will be instantiated and called as such:
# obj = SnapshotArrayV1(length)
# obj.set(index,val)
# param_2 = obj.snap()
# param_3 = obj.get(index,snap_id)

SnapshotArray = SnapshotArrayV1
