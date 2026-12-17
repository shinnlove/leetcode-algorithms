# LeetCode 2031 · 1 比 0 多的子数组个数 / Count Subarrays With More Ones Than Zeros · Medium
# 配套笔记  ../LT_2031_高级查询数据结构_1_比_0_多的子数组个数.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,1,0,1]] → 9
# 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
# 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1801
# https://leetcode.cn/problems/count-subarrays-with-more-ones-than-zeros/
# 前缀和 + 树状数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2031.Count%20Subarrays%20With%20More%20Ones%20Than%20Zeros/README.md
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

# 解法 1 · 前缀和 + 树状数组
# 将 $0$ 视为 $-1$ 后，子数组 $1$ 多于 $0$ 当且仅当前缀和严格上升。枚举右端时，需统计历史前缀中小于当前 $s$ 的个数。 $n$ 较大时，有序插入须对数结构。 前缀和取值在 $[-n,n]$，平移 $n+1$ 后可用树状数组做前缀计数。初始放入 $0$ 一次，每步先查询再更新，并对 $10^9+7$ 取模。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2031.Count%20Subarrays%20With%20More%20Ones%20Than%20Zeros/README.md
class BinaryIndexedTreeV1:
    __slots__ = ["n", "c"]

    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            self.c[x] += v
            # 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        while x:
            # 2. 本轮对 s 的贡献是 self.c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += self.c[x]
            x -= x & -x
        return s


class SolutionV1:
    def subarraysWithMoreZerosThanOnes(self, nums: list[int]) -> int:
        n = len(nums)
        # 3. 样例 1 中的一步  n=5 → base=6。
        base = n + 1
        tree = BinaryIndexedTreeV1(n + base)
        tree.update(base, 1)
        mod = 10**9 + 7
        ans = s = 0
        for x in nums:
            # 4. 本轮对 s 的贡献是 x or -1。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x or -1
            ans += tree.query(s - 1 + base)
            ans %= mod
            tree.update(s + base, 1)
        return ans

Solution = SolutionV1

from sortedcontainers import SortedDict, SortedSet, SortedList

# 解法 2 · 前缀和 + 有序集合
# 方法一自行实现树状数组，需要下标平移。有序集合可直接对前缀和二分：`bisect_left(s)` 即为小于 $s$ 的历史个数。 语义与方法一相同，只是用平衡树代替树状数组，省去离散化。
# 按操作计，时间 O(L+H log(M+1)+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2031.Count%20Subarrays%20With%20More%20Ones%20Than%20Zeros/README.md
class SolutionV2:
    def subarraysWithMoreZerosThanOnes(self, nums: list[int]) -> int:
        sl = SortedList([0])
        mod = 10**9 + 7
        ans = s = 0
        for x in nums:
            # 本轮对 s 的贡献是 x or -1。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x or -1
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            ans += sl.bisect_left(s)
            ans %= mod
            sl.add(s)
        return ans

# 解法 3 · 前缀和
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2031.%20Count%20Subarrays%20With%20More%20Ones%20Than%20Zeros
class FenwichTreeV3:
  def __init__(self, n: int):
    self.n = n
    self.sums = [0] * (2 * n + 1)

  def add(self, i: int, delta: int) -> None:
    i += self.n + 1  # re-mapping
    while i < len(self.sums):
      self.sums[i] += delta
      # 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
      i += i & -i

  def get(self, i: int) -> int:
    i += self.n + 1  # re-mapping
    summ = 0
    while i > 0:
      summ += self.sums[i]
      i -= i & -i
    return summ


class SolutionV3:
  def subarraysWithMoreZerosThanOnes(self, nums: list[int]) -> int:
    MOD = 1_000_000_007
    ans = 0
    prefix = 0
    tree = FenwichTreeV3(len(nums))
    tree.add(0, 1)

    for num in nums:
      prefix += -1 if num == 0 else 1
      # 2. 本轮对 ans 的贡献是 tree.get(prefix - 1)。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += tree.get(prefix - 1)
      ans %= MOD
      tree.add(prefix, 1)

    return ans
