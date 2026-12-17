# LeetCode 683 · K 个关闭的灯泡 / K Empty Slots · Hard
# 配套笔记  ../LT_0683_高级查询数据结构_K_个关闭的灯泡.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,2],1] → 2
# 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
# 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1911
# https://leetcode.cn/problems/k-empty-slots/
# 树状数组
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0683.K%20Empty%20Slots/README.md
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
# 按开花顺序，问哪一天首次出现两朵已开的花中间恰有 $k$ 个空位。枚举已开对是平方级。 树状数组维护已开位置的前缀个数。当天开花 $x$ 后，若 $x\pm(k+1)$ 已开且其间前缀差为 $0$，即中间全空。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是灯泡的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0683.K%20Empty%20Slots/README.md
class BinaryIndexedTreeV1:
    def __init__(self, n):
        # 1. 样例 1 中的一步  n=3 → self.n=3。
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x, delta):
        while x <= self.n:
            self.c[x] += delta
            # 2. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            x += x & -x

    def query(self, x):
        s = 0
        while x:
            # 3. 本轮对 s 的贡献是 self.c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += self.c[x]
            x -= x & -x
        return s


class SolutionV1:
    def kEmptySlots(self, bulbs: list[int], k: int) -> int:
        n = len(bulbs)
        tree = BinaryIndexedTreeV1(n)
        vis = [False] * (n + 1)
        for i, x in enumerate(bulbs, 1):
            tree.update(x, 1)
            vis[x] = True
            y = x - k - 1
            if y > 0 and vis[y] and tree.query(x - 1) - tree.query(y) == 0:
                return i
            y = x + k + 1
            if y <= n and vis[y] and tree.query(y - 1) - tree.query(x) == 0:
                return i
        return -1

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/683.%20K%20Empty%20Slots
class SolutionV2:
  def kEmptySlots(self, bulbs: list[int], k: int) -> int:
    n = len(bulbs)
    ans = math.inf
    # day[i] := the day when bulbs[i] is turned on
    day = [0] * n

    for i, bulb in enumerate(bulbs):
      day[bulb - 1] = i + 1

    # Find a subarray of day[l..r], where its length is k + 2.
    # For each l < i < r, day[i] > max(day[l], day[r]).
    l = 0
    r = l + k + 1
    i = 1
    while r < n:
      if i == r:
        # ans 是滚动维护的历史最小值。新候选 max(day[l], day[r]) 不能改进时保留原值。
        ans = min(ans, max(day[l], day[r]))
        l = i
        r = i + k + 1
      elif day[i] < max(day[l], day[r]):
        l = i
        r = i + k + 1
      i += 1

    return -1 if ans == math.inf else ans
