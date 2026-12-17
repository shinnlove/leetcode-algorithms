# LeetCode 493 · 翻转对 / Reverse Pairs · Hard
# 配套笔记  ../LT_0493_排序与分治_翻转对.md
# 归并时统计跨半区的翻转对，比较用 long。
# 手算样例 1（参数列表 → 参考结果）  [[1,3,2,3,1]] → 2
# 自测  先画出左右两段，拆开计算段内与跨段贡献，避免在归并后又统计一遍段内贡献。
# 21_排序与分治 / 02_归并与分治计数 · 全局 #220
# https://leetcode.cn/problems/reverse-pairs/
# 归并排序、树状数组、线段树
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0493.Reverse%20Pairs/README.md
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

# 解法 1 · 归并排序
# 重要翻转对满足 $i<j$ 且 $nums[i]>2\,nums[j]$。双重循环是 $O(n^2)$。归并时左右两半已有序，可以在合并前数跨半对。 先递归左右，再对右半每个 $nums[j]$ 推进左指针直到 $nums[i]>2\,nums[j]$，剩下的左半都构成翻转对。然后再按值归并。 计数与归并分开：计数用 $2\,nums[j]$ 比较，归并用原值，两者条件不同。 归并排序的过程中，如果左边的数大于右边的数，则右边的数与左边的数之后的数都构成逆序对。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0493.Reverse%20Pairs/README.md
class SolutionV1:
    def reversePairs(self, nums: list[int]) -> int:
        def merge_sort(l, r):
            if l >= r:
                return 0
            mid = (l + r) >> 1
            ans = merge_sort(l, mid) + merge_sort(mid + 1, r)
            t = []
            i, j = l, mid + 1
            while i <= mid and j <= r:
                if nums[i] <= 2 * nums[j]:
                    i += 1
                else:
                    # 1. 本轮对 ans 的贡献是 mid - i + 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += mid - i + 1
                    j += 1
            i, j = l, mid + 1
            while i <= mid and j <= r:
                if nums[i] <= nums[j]:
                    t.append(nums[i])
                    i += 1
                else:
                    # 2. 样例 1 中的一步  nums[2]=2, j=2, t=[1] → t=[1,2]。
                    t.append(nums[j])
                    j += 1
            t.extend(nums[i : mid + 1])
            t.extend(nums[j : r + 1])
            nums[l : r + 1] = t
            return ans

        return merge_sort(0, len(nums) - 1)

# 解法 2 · 树状数组
# 方法一改写数组。离散化 $nums$ 与 $2\,nums$ 后，从右向左把 $2\,nums[j]$ 插入树状数组，查询小于 $nums[i]$ 的个数，即右侧有多少 $j$ 满足条件。 不破坏原数组相对位置的语义之外的结构，动态维护「已扫过的 $2\,nums$」。 树状数组，也称作“二叉索引树”（Binary Indexed Tree）或 Fenwick 树。 它可以高效地实现如下两个操作： 1. 单点更新 `update(x, delta)`： 把序列 x 位置的数加上一个值 delta； 1. 前缀和查询 `query(x)`：查询序列 `[1,...x]` 区间的区间和，即位置 x 的前缀和。 树状数组最基本的功能就是求比某点 x 小的点的个数（这里的比较是抽象的概念，可以是数的大小、坐标的大小、质量的大小等等）。
# 这两个操作的时间复杂度均为 O(log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0493.Reverse%20Pairs/README.md
class BinaryIndexedTreeV2:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    @staticmethod
    def lowbit(x):
        return x & -x

    def update(self, x, delta):
        while x <= self.n:
            self.c[x] += delta
            x += BinaryIndexedTreeV2.lowbit(x)

    def query(self, x):
        s = 0
        while x > 0:
            # 1. 本轮对 s 的贡献是 self.c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += self.c[x]
            x -= BinaryIndexedTreeV2.lowbit(x)
        return s


class SolutionV2:
    def reversePairs(self, nums: list[int]) -> int:
        s = set()
        for num in nums:
            s.add(num)
            s.add(num * 2)
        alls = sorted(s)
        m = {v: i for i, v in enumerate(alls, 1)}
        ans = 0
        tree = BinaryIndexedTreeV2(len(m))
        for num in nums[::-1]:
            # 2. 本轮对 ans 的贡献是 tree.query(m[num] - 1)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += tree.query(m[num] - 1)
            tree.update(m[num * 2], 1)
        return ans

# 解法 3 · 线段树
# 树状数组换成线段树，仍是离散化后从右插入 $2\,nums$、查询小于 $nums[i]$ 的点数。功能相同，结点显式表示区间。 线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 `log(width)`。更新某个元素的值，只需要更新 `log(width)` 个区间，并且这些区间都包含在一个包含该元素的大区间内。 - 线段树的每个节点代表一个区间； - 线段树具有唯一的根节点，代表的区间是整个统计范围，如 `[1, N]`； - 线段树的每个叶子节点代表一个长度为 1 的元区间 `[x, x]`； - 对于每个内部节点 `[l, r]`，它的左儿子是 `[l, mid]`，右儿子是 `[mid + 1, r]`, 其中 `mid = ⌊(l + r) / 2⌋` (即向下取整)。
# 时间 O(n log n)，辅助空间 O(n)，包含排序离散化及树状数组/线段树；这是整题复杂度，单次查询更新为 O(log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0493.Reverse%20Pairs/README.md
class NodeV3:
    def __init__(self):
        self.l = 0
        self.r = 0
        self.v = 0


class SegmentTreeV3:
    def __init__(self, n):
        self.tr = [NodeV3() for _ in range(4 * n)]
        self.build(1, 1, n)

    def build(self, u, l, r):
        self.tr[u].l = l
        self.tr[u].r = r
        if l == r:
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)

    def modify(self, u, x, v):
        if self.tr[u].l == x and self.tr[u].r == x:
            self.tr[u].v += 1
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        # 边界自测  令 x 恰好等于 mid，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        self.pushup(u)

    def pushup(self, u):
        self.tr[u].v = self.tr[u << 1].v + self.tr[u << 1 | 1].v

    def query(self, u, l, r):
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].v
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        v = 0
        if l <= mid:
            v += self.query(u << 1, l, r)
        if r > mid:
            v += self.query(u << 1 | 1, l, r)
        return v


class SolutionV3:
    def reversePairs(self, nums: list[int]) -> int:
        s = set()
        for num in nums:
            s.add(num)
            s.add(num * 2)
        alls = sorted(s)
        m = {v: i for i, v in enumerate(alls, 1)}
        tree = SegmentTreeV3(len(m))
        ans = 0
        for v in nums[::-1]:
            x = m[v]
            ans += tree.query(1, 1, x - 1)
            tree.modify(1, m[v * 2], 1)
        return ans

Solution = SolutionV1
