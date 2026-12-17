# LeetCode 2502 · 设计内存分配器 / Design Memory Allocator · Medium
# 配套笔记  ../LT_2502_数据结构设计_设计内存分配器.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #514
# https://leetcode.cn/problems/design-memory-allocator/
# 模拟、哈希表 + 有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2502.Design%20Memory%20Allocator/README.md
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

# 解法 1 · 模拟
# 分配需在下标最小的连续空闲段中放入 $size$ 个单元，释放则回收某一 $mID$ 占据的全部单元。 $n,q≤ 10^3$，即便每次扫描整段内存也只需 $O(nq)$。 为此用长度为 $n$ 的数组标记占用：空闲记 $0$，分配时累计连续 $0$ 的个数，凑满 $size$ 后写入 $mID$；释放时扫一遍把等于 $mID$ 的位置清零并计数。 题目数据范围不大，可以直接用数组模拟内存空间。 初始化时，将数组中的每个元素置为 $0$，表示空闲。 当调用 `allocate` 方法时，遍历数组，找到连续的 $size$ 个空闲内存单元，将其置为 $mID$，并返回第一个下标。 当调用 `free` 方法时，遍历数组，将所有等于 $mID$ 的内存单元置为 $0$，表示空闲。
# 时间复杂度 O(nq)，空间复杂度 O(n)。其中 n 和 q 分别为内存空间的大小和方法调用的次数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2502.Design%20Memory%20Allocator/README.md
class AllocatorV1:
    def __init__(self, n: int):
        self.m = [0] * n

    def allocate(self, size: int, mID: int) -> int:
        cnt = 0
        for i, v in enumerate(self.m):
            if v:
                cnt = 0
            else:
                cnt += 1
                if cnt == size:
                    self.m[i - size + 1 : i + 1] = [mID] * size
                    return i - size + 1
        return -1

    def freeMemory(self, mID: int) -> int:
        ans = 0
        for i, v in enumerate(self.m):
            if v == mID:
                self.m[i] = 0
                ans += 1
        return ans


# Your AllocatorV1 object will be instantiated and called as such:
# obj = AllocatorV1(n)
# param_1 = obj.allocate(size,mID)
# param_2 = obj.freeMemory(mID)

# 解法 2 · 哈希表 + 有序集合
# 方法一对每次调用都线性扫描整段内存。若只维护已占用区间，则空闲段是相邻占用块之间的空隙。 用有序集合保存占用区间并在两端各放哨兵 $(-1,-1)$ 与 $(n,n)$，分配时按空隙长度做首次适配；再用哈希表记录每个 $mID$ 对应的若干区间，释放时按块删除。单次代价降为对占用块数量的对数。 我们可以用有序集合维护所有已分配的内存单元的起始下标和结束下标，其中起始下标为键，结束下标为值；另外用哈希表维护 $mID$ 和其对应的内存单元的起始下标。 当调用 `allocate` 方法时，遍历有序集合，找到第一个长度大于等于 `size` 的空闲区间，将其分配给 $mID$，并更新有序集合。然后将 $mID$ 和其对应的内存单元的起始下标加入哈希表。 当调用 `free` 方法时，从哈希表中找到 $mID$ 对应的内存单元的起始下标，然后将其从有序集合中删除，再将 $mID$ 从哈希表中删除。
# 时间复杂度 O(q log n)，空间复杂度 O(n)。其中 n 和 q 分别为内存空间的大小和方法调用的次数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2502.Design%20Memory%20Allocator/README.md
class AllocatorV2:

    def __init__(self, n: int):
        self.sl = SortedList([(-1, -1), (n, n)])
        self.d = defaultdict(list)

    def allocate(self, size: int, mID: int) -> int:
        for (_, s), (e, _) in pairwise(self.sl):
            s, e = s + 1, e - 1
            if e - s + 1 >= size:
                self.sl.add((s, s + size - 1))
                self.d[mID].append((s, s + size - 1))
                return s
        return -1

    def freeMemory(self, mID: int) -> int:
        ans = 0
        for block in self.d[mID]:
            self.sl.remove(block)
            ans += block[1] - block[0] + 1
        del self.d[mID]
        return ans


# Your AllocatorV2 object will be instantiated and called as such:
# obj = AllocatorV2(n)
# param_1 = obj.allocate(size,mID)
# param_2 = obj.freeMemory(mID)

Allocator = AllocatorV1
