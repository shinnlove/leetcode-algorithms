# LeetCode 315 · 计算右侧小于当前元素的个数 / Count of Smaller Numbers After Self · Hard
# 配套笔记  ../LT_0315_排序与分治_计算右侧小于当前元素的个数.md
# 归并或树状数组统计右侧更小元素。
# 手算样例 1（参数列表 → 参考结果）  [[5,2,6,1]] → [2,1,1,0]
# 自测  先画出左右两段，拆开计算段内与跨段贡献，避免在归并后又统计一遍段内贡献。
# 21_排序与分治 / 02_归并与分治计数 · 全局 #419
# https://leetcode.cn/problems/count-of-smaller-numbers-after-self/
# 树状数组、线段树、Fenwick 树
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0315.Count%20of%20Smaller%20Numbers%20After%20Self/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/315.%20Count%20of%20Smaller%20Numbers%20After%20Self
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
# 对每个位置统计右侧更小元素个数。若对每个 $i$ 再扫一遍右侧，为 $O(n^2)$。该计数等价于动态维护已出现值的前缀频次。 自右向左遍历：离散化后把当前值插入树状数组，再查询秩小于它的个数。先插入再查 $x-1$ 仍只统计严格更小者。最后将答案翻转回原序。 树状数组，也称作“二叉索引树”（Binary Indexed Tree）或 Fenwick 树。 它可以高效地实现如下两个操作： 1. 单点更新 `update(x, delta)`： 把序列 x 位置的数加上一个值 delta； 1. 前缀和查询 `query(x)`：查询序列 `[1,...x]` 区间的区间和，即位置 x 的前缀和。 树状数组最基本的功能就是求比某点 x 小的点的个数（这里的比较是抽象的概念，可以是数的大小、坐标的大小、质量的大小等等）。 比如给定数组 `a[5] = {2, 5, 3, 4, 1}`，求 `b[i] = 位置 i 左边小于等于 a[i] 的数的个数`。
# 这两个操作的时间复杂度均为 O(log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0315.Count%20of%20Smaller%20Numbers%20After%20Self/README.md
class BinaryIndexedTreeV1:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    @staticmethod
    def lowbit(x):
        return x & -x

    def update(self, x, delta):
        while x <= self.n:
            self.c[x] += delta
            x += BinaryIndexedTreeV1.lowbit(x)

    def query(self, x):
        s = 0
        while x > 0:
            # 1. 本轮对 s 的贡献是 self.c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += self.c[x]
            x -= BinaryIndexedTreeV1.lowbit(x)
        return s


class SolutionV1:
    def countSmaller(self, nums: list[int]) -> list[int]:
        # 2. 样例 1 中的一步  nums=[5,2,6,1] → alls=[1,2,5,6]。
        alls = sorted(set(nums))
        m = {v: i for i, v in enumerate(alls, 1)}
        tree = BinaryIndexedTreeV1(len(m))
        ans = []
        for v in nums[::-1]:
            x = m[v]
            tree.update(x, 1)
            ans.append(tree.query(x - 1))
        return ans[::-1]

# 解法 2 · 线段树
# 树状数组维护的是值域前缀和。线段树按值域划分，单点加一、查询 $[1,x-1]$ 同样在 $O(log n)$ 内完成，语义与方法一相同，结点改为显式区间和。 线段树将整个区间分割为多个不连续的子区间，子区间的数量不超过 `log(width)`。更新某个元素的值，只需要更新 `log(width)` 个区间，并且这些区间都包含在一个包含该元素的大区间内。 - 线段树的每个节点代表一个区间； - 线段树具有唯一的根节点，代表的区间是整个统计范围，如 `[1, N]`； - 线段树的每个叶子节点代表一个长度为 1 的元区间 `[x, x]`； - 对于每个内部节点 `[l, r]`，它的左儿子是 `[l, mid]`，右儿子是 `[mid + 1, r]`, 其中 `mid = ⌊(l + r) / 2⌋` (即向下取整)。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0315.Count%20of%20Smaller%20Numbers%20After%20Self/README.md
class NodeV2:
    def __init__(self):
        self.l = 0
        self.r = 0
        self.v = 0


class SegmentTreeV2:
    def __init__(self, n):
        self.tr = [NodeV2() for _ in range(n << 2)]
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
            self.tr[u].v += v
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
        v = 0
        if l <= mid:
            v += self.query(u << 1, l, r)
        if r > mid:
            v += self.query(u << 1 | 1, l, r)
        return v

    def pushup(self, u):
        self.tr[u].v = self.tr[u << 1].v + self.tr[u << 1 | 1].v


class SolutionV2:
    def countSmaller(self, nums: list[int]) -> list[int]:
        s = sorted(set(nums))
        m = {v: i for i, v in enumerate(s, 1)}
        tree = SegmentTreeV2(len(s))
        ans = []
        for v in nums[::-1]:
            x = m[v]
            ans.append(tree.query(1, 1, x - 1))
            tree.modify(1, x, 1)
        return ans[::-1]

# 解法 3 · Fenwick 树
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/315.%20Count%20of%20Smaller%20Numbers%20After%20Self
from dataclasses import dataclass


@dataclass
class ItemV3:
  num: int = 0
  index: int = 0


class SolutionV3:
  def countSmaller(self, nums: list[int]) -> list[int]:
    n = len(nums)
    ans = [0] * n
    items = [ItemV3(num, i) for i, num in enumerate(nums)]

    self._mergeSort(items, 0, n - 1, ans)
    return ans

  def _mergeSort(
      self,
      items: list[ItemV3],
      l: int,
      r: int,
      ans: list[int],
  ) -> None:
    # 边界自测  令 l 恰好等于 r，仍会进入这一分支。若改变比较符号，最小反例是什么？
    if l >= r:
      return

    m = (l + r) // 2
    self._mergeSort(items, l, m, ans)
    self._mergeSort(items, m + 1, r, ans)
    self._merge(items, l, m, r, ans)

  def _merge(
      self,
      items: list[ItemV3],
      l: int,
      m: int,
      r: int,
      ans: list[int],
  ) -> None:
    sorted = [ItemV3()] * (r - l + 1)
    k = 0  # sorted's index
    i = l  # left's index
    j = m + 1  # right's index
    rightCount = 0  # the number of numbers < items[i].num

    while i <= m and j <= r:
      if items[i].num > items[j].num:
        rightCount += 1
        sorted[k] = items[j]
        k += 1
        j += 1
      else:
        ans[items[i].index] += rightCount
        sorted[k] = items[i]
        k += 1
        i += 1

    # Put the possible remaining left part into the sorted array.
    while i <= m:
      ans[items[i].index] += rightCount
      sorted[k] = items[i]
      k += 1
      i += 1

    # Put the possible remaining right part into the sorted array.
    while j <= r:
      sorted[k] = items[j]
      k += 1
      j += 1

    items[l:l + len(sorted)] = sorted

Solution = SolutionV1
