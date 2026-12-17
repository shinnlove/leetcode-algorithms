# LeetCode 1109 · 航班预订统计 / Corporate Flight Bookings · Medium
# 配套笔记  ../LT_1109_前后缀与差分_航班预订统计.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,10],[2,3,20],[2,5,25]],5] → [10,55,45,25,25]
# 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
# 13_前后缀与差分 / 04_差分与事件累加 · 全局 #908
# https://leetcode.cn/problems/corporate-flight-bookings/
# 差分数组、树状数组 + 差分思想
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1109.Corporate%20Flight%20Bookings/README.md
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

# 解法 1 · 差分数组
# 每次预订给闭区间 $[first,last]$ 加上同一增量。若对区间内每个航班逐格修改，总时间与区间长度之和成正比，最坏达 $O(nm)$。 差分数组在左端点 $+seats$、在 $last+1$ 处 $-seats$，把一次区间更新降为两次单点操作；最后对差分数组求前缀和，即还原每个航班的座位数。 我们注意到，每一次预订都是在某个区间 `[first, last]` 内的所有航班上预订了 $seats$ 个座位。因此，我们可以利用差分数组的思想，对于每一次预订，将 $first$ 位置的数加上 $seats$，将 `last + 1` 位置的数减去 $seats$。最后，对差分数组求前缀和，即可得到每个航班预定的座位总数。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为航班数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1109.Corporate%20Flight%20Bookings/README.md
class SolutionV1:
    def corpFlightBookings(self, bookings: list[list[int]], n: int) -> list[int]:
        # 1. 样例 1 中的一步  n=5 → ans=[0,0,0,0,0]。
        ans = [0] * n
        for first, last, seats in bookings:
            ans[first - 1] += seats
            # 2. 边界自测  令 last 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
            if last < n:
                ans[last] -= seats
        return list(accumulate(ans))

# 解法 2 · 树状数组 + 差分思想
# 方法一的差分数组依赖最后一次整体前缀和，适合离线出答案。树状数组把「单点加、前缀查」均做到 $O(log n)$：对 $first$ 加、 $last+1$ 减后，查询位置 $i$ 的前缀和即航班 $i$ 的座位数。本题无需在线查询，渐近略慢，作为区间更新的另一种实现。 我们也可以利用树状数组，结合差分的思想，来实现上述操作。我们可以将每一次预订看作是在某个区间 `[first, last]` 内的所有航班上预订了 `seats` 个座位。因此，我们可以对每一次预订，对树状数组的 $first$ 位置加上 `seats`，对树状数组的 `last + 1` 位置减去 `seats`。最后，对树状数组每个位置求前缀和，即可得到每个航班预定的座位总数。 以下是树状数组的基本介绍： 树状数组，也称作“二叉索引树”（Binary Indexed Tree）或 Fenwick 树。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为航班数。 这两个操作的时间复杂度均为 O(log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1109.Corporate%20Flight%20Bookings/README.md
class BinaryIndexedTreeV2:
    def __init__(self, n):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x, delta):
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    def query(self, x):
        s = 0
        while x:
            # 本轮对 s 的贡献是 self.c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += self.c[x]
            x -= x & -x
        return s


class SolutionV2:
    def corpFlightBookings(self, bookings: list[list[int]], n: int) -> list[int]:
        tree = BinaryIndexedTreeV2(n)
        for first, last, seats in bookings:
            tree.update(first, seats)
            tree.update(last + 1, -seats)
        return [tree.query(i + 1) for i in range(n)]

Solution = SolutionV1



# 解法 3 · 逐项维护状态
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1109.%20Corporate%20Flight%20Bookings
class SolutionV3:
  def corpFlightBookings(self, bookings: list[list[int]], n: int) -> list[int]:
    ans = [0] * n

    for booking in bookings:
      ans[booking[0] - 1] += booking[2]
      # 边界自测  令 booking[1] 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
      if booking[1] < n:
        ans[booking[1]] -= booking[2]

    for i in range(1, n):
      ans[i] += ans[i - 1]

    return ans
