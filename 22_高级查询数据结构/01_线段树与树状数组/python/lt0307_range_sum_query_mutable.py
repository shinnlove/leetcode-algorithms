# LeetCode 307 · 区域和检索 - 数组可修改 / Range Sum Query - Mutable · Medium
# 配套笔记  ../LT_0307_高级查询数据结构_区域和检索_-_数组可修改.md
# 手算样例 1（参数列表 → 参考结果）  [["NumArray","sumRange","update","sumRange"],[[[1,3,5]],[0,2],[1,2],[0,2]]] → [null,9,null,8]
# 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
# 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #961
# https://leetcode.cn/problems/range-sum-query-mutable/
# 树状数组、线段树、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0307.Range%20Sum%20Query%20-%20Mutable/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-mutable.md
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

# 解法 1 · 树状数组
# 相对 303 题，本题需在单点修改后仍能快速求区间和。若每次修改后重建前缀和，或每次询问线性扫描，均无法同时把两类操作压到对数级。 树状数组用低位差分维护前缀和： $update$ 沿 $x+=x\&-x$ 向上加增量， $query$ 沿 $x-=x\&-x$ 向下取前缀。区间和写成两个前缀之差；修改时先读出旧值再写入差值。构造按位插入即可。 树状数组，也称作“二叉索引树”（Binary Indexed Tree）或 Fenwick 树。 它可以高效地实现如下两个操作： 1. 单点更新 $update(x, delta)$： 把序列 $x$ 位置的数加上一个值 $delta$； 1. 前缀和查询 $query(x)$：查询序列 $[1,...x]$ 区间的区间和，即位置 $x$ 的前缀和。 树状数组最基本的功能就是求比某点 $x$ 小的点的个数（这里的比较是抽象的概念，可以是数的大小、坐标的大小、质量的大小等等）。
# 这两个操作的时间复杂度均为 O(log n)。 对于本题，我们在构造函数中，先创建一个树状数组，然后遍历数组中每个元素的下标 i（从 1 开始）和对应的值 v，调用 update(i, v)，即可完成树状数组的初始化。时间复杂度为 O(n log n)。 对于 sumRange(left, right)，我们可以通过 query(right + 1) - query(left) 得到区间和。时间复杂度为 O(log n)。 对于 update(index, val)，我们可以先通过 sumRange(index, index) 得到原来的值 prev，然后调用 update(index, val - prev)，即可完成更新。时间复杂度为 O(log n)。 空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0307.Range%20Sum%20Query%20-%20Mutable/README.md
class BinaryIndexedTreeV1:
    __slots__ = ["n", "c"]

    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, delta: int):
        while x <= self.n:
            self.c[x] += delta
            # 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        while x > 0:
            # 2. 本轮对 s 的贡献是 self.c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += self.c[x]
            x -= x & -x
        return s


class NumArrayV1:
    __slots__ = ["tree"]

    def __init__(self, nums: list[int]):
        self.tree = BinaryIndexedTreeV1(len(nums))
        for i, v in enumerate(nums, 1):
            self.tree.update(i, v)

    def update(self, index: int, val: int) -> None:
        prev = self.sumRange(index, index)
        self.tree.update(index + 1, val - prev)

    def sumRange(self, left: int, right: int) -> int:
        return self.tree.query(right + 1) - self.tree.query(left)


# Your NumArrayV1 object will be instantiated and called as such:
# obj = NumArrayV1(nums)
# obj.update(index,val)
# param_2 = obj.sumRange(left,right)

# 解法 2 · 线段树
# 树状数组擅长前缀和，对更一般的区间信息不够直观。线段树按中点递归划分 $[l,r]$，每个内部结点保存子区间和，单点修改只沿根到叶的 $O(log n)$ 条链更新。 询问时把 $[left,right]$ 拆成 $O(log n)$ 个结点区间相加。时间与方法一同阶，实现改为显式左右儿子，便于扩展到最值等运算。 线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 $log(width)$。更新某个元素的值，只需要更新 $log(width)$ 个区间，并且这些区间都包含在一个包含该元素的大区间内。
# 对于本题，构造函数的时间复杂度为 O(n log n)，其他操作的时间复杂度为 O(log n)。空间复杂度为 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0307.Range%20Sum%20Query%20-%20Mutable/README.md
class NodeV2:
    __slots__ = ["l", "r", "v"]

    def __init__(self):
        self.l = self.r = self.v = 0


class SegmentTreeV2:
    __slots__ = ["nums", "tr"]

    def __init__(self, nums):
        self.nums = nums
        n = len(nums)
        self.tr = [NodeV2() for _ in range(n << 2)]
        self.build(1, 1, n)

    def build(self, u, l, r):
        self.tr[u].l, self.tr[u].r = l, r
        if l == r:
            self.tr[u].v = self.nums[l - 1]
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)
        self.pushup(u)

    def modify(self, u, x, v):
        if self.tr[u].l == x and self.tr[u].r == x:
            self.tr[u].v = v
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        # 边界自测  令 x 恰好等于 mid，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        self.pushup(u)

    def query(self, u, l, r):
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].v
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        result = 0
        if l <= mid:
            result += self.query(u << 1, l, r)
        if r > mid:
            result += self.query(u << 1 | 1, l, r)
        return result

    def pushup(self, u):
        self.tr[u].v = self.tr[u << 1].v + self.tr[u << 1 | 1].v


class NumArrayV2:
    __slots__ = ["tree"]

    def __init__(self, nums: list[int]):
        self.tree = SegmentTreeV2(nums)

    def update(self, index: int, val: int) -> None:
        self.tree.modify(1, index + 1, val)

    def sumRange(self, left: int, right: int) -> int:
        return self.tree.query(1, left + 1, right + 1)


# Your NumArrayV2 object will be instantiated and called as such:
# obj = NumArrayV2(nums)
# obj.update(index,val)
# param_2 = obj.sumRange(left,right)

# 解法 3 · 枚举所有候选
# The simplest approach stores the array directly. Updates are instant since we just modify a single element. For range sum queries, we iterate through the range and accumulate the total. This is efficient for updates but slow for frequent queries over large ranges.
# 时间: 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-mutable.md
class NumArrayV3:

    def __init__(self, nums: List[int]):
        self.nums = nums

    def update(self, index: int, val: int) -> None:
        self.nums[index] = val

    def sumRange(self, left: int, right: int) -> int:
        res = 0
        for i in range(left, right + 1):
            # 本轮对 res 的贡献是 self.nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            res += self.nums[i]
        return res

NumArray = NumArrayV1
