# LeetCode 436 · 寻找右区间 / Find Right Interval · Medium
# 配套笔记  ../LT_0436_二分查找_寻找右区间.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2]]] → [-1]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1595
# https://leetcode.cn/problems/find-right-interval/
# 排序 + 二分查找、二分查找、有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0436.Find%20Right%20Interval/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/436.%20Find%20Right%20Interval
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

# 解法 1 · 排序 + 二分查找
# 每个区间要找起点不小于其终点、且起点最小的区间。对每个终点线性扫描是 $O(n^2)$。 把 $(start,index)$ 按起点排序，对每个终点二分第一个 $start≥ end$。 排序后起点单调，二分给出「最靠左的合法起点」，下标一并存入以免排序打乱对应关系。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为区间的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0436.Find%20Right%20Interval/README.md
class SolutionV1:
    def findRightInterval(self, intervals: list[list[int]]) -> list[int]:
        # 1. 样例 1 中的一步  intervals=[[1,2]] → n=1。
        n = len(intervals)
        ans = [-1] * n
        arr = sorted((st, i) for i, (st, _) in enumerate(intervals))
        for i, (_, ed) in enumerate(intervals):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(arr, (ed, -inf))
            # 2. 边界自测  令 j 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
            if j < n:
                ans[i] = arr[j][1]
        return ans

# 解法 2 · 二分查找、有序集合
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/436.%20Find%20Right%20Interval
from sortedcontainers import SortedDict


class SolutionV2:
  def findRightInterval(self, intervals: list[list[int]]) -> list[int]:
    ans = []
    startToIndex = SortedDict()

    for i, (start, end) in enumerate(intervals):
      startToIndex[start] = i

    for start, end in intervals:
      # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
      i = startToIndex.bisect_left(end)
      ans.append(-1 if i == len(startToIndex) else startToIndex.peekitem(i)[1])

    return ans

Solution = SolutionV1
