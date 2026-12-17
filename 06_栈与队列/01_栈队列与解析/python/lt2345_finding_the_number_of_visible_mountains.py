# LeetCode 2345 · 寻找可见山的数量 / Finding the Number of Visible Mountains · Medium
# 配套笔记  ../LT_2345_栈与队列_寻找可见山的数量.md
# 手算样例 1（参数列表 → 参考结果）  [[[2,2],[6,3],[5,4]]] → 2
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #1742
# https://leetcode.cn/problems/finding-the-number-of-visible-mountains/
# 区间排序 + 遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2345.Finding%20the%20Number%20of%20Visible%20Mountains/README.md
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

# 解法 1 · 区间排序 + 遍历
# 一座山可见当且仅当它不被另一座完全包含。峰 $(x,y)$ 覆盖区间 $(x-y,x+y)$。完全重合的峰互相遮挡，均不可见。 按左端升序、右端降序排列后扫一遍：右端无法超过当前最右则被包含。仅当该区间出现一次且扩张了最右边界时计入。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为山的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2345.Finding%20the%20Number%20of%20Visible%20Mountains/README.md
class SolutionV1:
    def visibleMountains(self, peaks: list[list[int]]) -> int:
        # 1. 样例 1 中的一步  peaks=[[2,2],[6,3],[5,4]] → arr=[(0,4),(3,9),(1,9)]。
        arr = [(x - y, x + y) for x, y in peaks]
        cnt = Counter(arr)
        arr.sort(key=lambda x: (x[0], -x[1]))
        ans, cur = 0, -inf
        for l, r in arr:
            # 2. 边界自测  令 r 恰好等于 cur，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if r <= cur:
                continue
            cur = r
            if cnt[(l, r)] == 1:
                ans += 1
        return ans

Solution = SolutionV1



# 解法 2 · 排序, 单调栈
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/finding-the-number-of-visible-mountains.cpp

class SolutionV2(object):
    def visibleMountains(self, peaks):
        """
        :type peaks: List[List[int]]
        :rtype: int
        """
        def is_covered(a, b):
            x1, y1 = a
            x2, y2 = b
            return x2-y2 <= x1-y1 and x1+y1 <= x2+y2

        # 1. 直接重排 peaks 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        peaks.sort()
        stk = []
        for i in range(len(peaks)):
            # 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and is_covered(peaks[stk[-1]], peaks[i]):
                stk.pop()
            if (i-1 == -1 or peaks[i-1] != peaks[i]) and (not stk or not is_covered(peaks[i], peaks[stk[-1]])):  # not duplicted and not covered
                stk.append(i)
        return len(stk)
            



# 解法 3 · 排序
# 与首解相比，省去散列表。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(sort)，空间 O(sort)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2345.%20Finding%20the%20Number%20of%20Visible%20Mountains
class SolutionV3:
  def visibleMountains(self, peaks: list[list[int]]) -> int:
    ans = 0
    maxRightFoot = 0

    peaks.sort(key=lambda x: (x[0] - x[1], -x[0]))

    for i, peak in enumerate(peaks):
      overlapWithNext = i + 1 < len(peaks) and peak == peaks[i + 1]
      currRightFoot = peak[0] + peak[1]
      # 边界自测  令 currRightFoot 恰好等于 maxRightFoot，不会进入这一分支。若改变比较符号，最小反例是什么？
      if currRightFoot > maxRightFoot:
        if not overlapWithNext:
          ans += 1
        maxRightFoot = currRightFoot

    return ans
