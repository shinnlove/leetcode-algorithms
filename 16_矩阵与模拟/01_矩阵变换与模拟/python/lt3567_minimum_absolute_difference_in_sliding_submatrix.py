# LeetCode 3567 · 子矩阵的最小绝对差 / Minimum Absolute Difference in Sliding Submatrix · Medium
# 配套笔记  ../LT_3567_矩阵与模拟_子矩阵的最小绝对差.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,8],[3,-2]],2] → [[2]]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1817
# https://leetcode.cn/problems/minimum-absolute-difference-in-sliding-submatrix/
# 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3567.Minimum%20Absolute%20Difference%20in%20Sliding%20Submatrix/README.md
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

# 解法 1 · 枚举
# 每个 $k × k$ 窗口要不同元素的最小绝对差。窗口内元素个数为 $k^2$，排序后相邻不同值之差的最小值即答案。 枚举左上角，收集、排序、扫相邻即可。全相同则差为 $0$。
# 时间复杂度 O((m - k + 1)(n - k + 1)k^2 log(k))，空间复杂度 O(k^2)。其中 m 和 n 分别是矩阵的行数和列数，而 k 是子矩阵的大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3567.Minimum%20Absolute%20Difference%20in%20Sliding%20Submatrix/README.md
class SolutionV1:
    def minAbsDiff(self, grid: list[list[int]], k: int) -> list[list[int]]:
        m, n = len(grid), len(grid[0])
        # 1. 样例 1 中的一步  n=2, k=2, m=2 → ans=[[0]]。
        ans = [[0] * (n - k + 1) for _ in range(m - k + 1)]
        for i in range(m - k + 1):
            for j in range(n - k + 1):
                nums = []
                for x in range(i, i + k):
                    for y in range(j, j + k):
                        nums.append(grid[x][y])
                # 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                nums.sort()
                d = min((abs(a - b) for a, b in pairwise(nums) if a != b), default=0)
                ans[i][j] = d
        return ans

Solution = SolutionV1

from sortedcontainers import SortedDict, SortedSet, SortedList

# 解法 2 · 双指针, 滑动窗口, bst
# 时间 O(m * n * k^2)，空间 O(k^2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-absolute-difference-in-sliding-submatrix.cpp
# Time:  O(m * n * k^2)
# Space: O(k^2)

from sortedcontainers import SortedList


# two pointers, sliding window, sorted List
class SolutionV2(object):
    def minAbsDiff(self, grid, k):
        """
        :type grid: List[List[int]]
        :type k: int
        :rtype: List[List[int]]
        """
        result = [[-1]*(len(grid[0])-(k-1)) for _ in range(len(grid)-(k-1))]
        sl = SortedList(grid[0+di][0+dj] for di in range(k) for dj in range(k))
        for i in range(len(grid)-(k-1)):
            sl2 = SortedList(sl)
            for j in range(len(grid[0])-(k-1)):
                mn = float("inf")
                prev = float("-inf")
                for x in sl2:
                    if prev != float("-inf") and prev != x:
                        # mn 是滚动维护的历史最小值。新候选 x-prev 不能改进时保留原值。
                        mn = min(mn, x-prev)
                    prev = x
                result[i][j] = mn if mn != float("inf") else 0
                if j+1 == len(grid[0])-(k-1):
                    continue
                for di in range(k):
                    sl2.remove(grid[i+di][j])
                    sl2.add(grid[i+di][j+k])
            if i+1 == len(grid)-(k-1):
                continue
            for dj in range(k):
                sl.remove(grid[i][0+dj])
                sl.add(grid[i+k][0+dj])
        return result



from sortedcontainers import SortedDict, SortedSet, SortedList

# 解法 3 · 枚举, 排序
# 时间 O(m * n * k^2 * logk)，空间 O(k^2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-absolute-difference-in-sliding-submatrix.cpp
from sortedcontainers import SortedList
class SolutionV3(object):
    def minAbsDiff(self, grid, k):
        """
        :type grid: List[List[int]]
        :type k: int
        :rtype: List[List[int]]
        """
        result = [[-1]*(len(grid[0])-(k-1)) for _ in range(len(grid)-(k-1))]
        for i in range(len(grid)-(k-1)):
            for j in range(len(grid[0])-(k-1)):
                vals = sorted({grid[i+di][j+dj] for di in range(k) for dj in range(k)})
                result[i][j] = min(vals[x+1]-vals[x] for x in range(len(vals)-1)) if len(vals) != 1 else 0
        return result
