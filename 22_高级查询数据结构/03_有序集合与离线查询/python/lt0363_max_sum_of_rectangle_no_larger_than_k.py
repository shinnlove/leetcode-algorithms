# LeetCode 363 · 矩形区域不超过 K 的最大数值和 / Max Sum of Rectangle No Larger Than K · Hard
# 配套笔记  ../LT_0363_高级查询数据结构_矩形区域不超过_K_的最大数值和.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,0,1],[0,-2,3]],2] → 2
# 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
# 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1386
# https://leetcode.cn/problems/max-sum-of-rectangle-no-larger-than-k/
# 枚举边界 + 有序集合、二分查找、前缀和、有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0363.Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/363.%20Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K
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

# 解法 1 · 枚举边界 + 有序集合
# 子矩形和不超过 $k$ 的最大值。枚举四边界为 $O(m^2n^2)$。固定上下边界后，每列压缩成一维，问题化为和 $≤ k$ 的最大子段和。 有序集合维护前缀：对当前和 $s$ 查找最小的 $t≥ s-k$，则 $s-t$ 不超过 $k$ 且尽量大。上下边界枚举 $O(m^2)$，一维 $O(n log n)$。
# 时间复杂度 O(m^2n log n)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0363.Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K/README.md
class SolutionV1:
    def maxSumSubmatrix(self, matrix: list[list[int]], k: int) -> int:
        m, n = len(matrix), len(matrix[0])
        ans = -inf
        for i in range(m):
            nums = [0] * n
            for j in range(i, m):
                for h in range(n):
                    # 1. 样例 1 中的一步  nums[0]=0, h=0, matrix[0][0]=1 → nums[0]=1。
                    nums[h] += matrix[j][h]
                s = 0
                ts = SortedSet([0])
                for x in nums:
                    # 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x
                    # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                    p = ts.bisect_left(s - k)
                    if p != len(ts):
                        # 3. ans 是滚动维护的历史最大值。新候选 s - ts[p] 不能改进时保留原值。
                        ans = max(ans, s - ts[p])
                    ts.add(s)
        return ans

# 解法 2 · 二分查找、前缀和、有序集合
# 时间 O(min(m, n)^2 · max(m, n) · logmax(m, n))，空间 O(max(m, n))
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/363.%20Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K
from sortedcontainers import SortedList


class SolutionV2:
  def maxSumSubmatrix(self, matrix: list[list[int]], k: int) -> int:
    m = len(matrix)
    n = len(matrix[0])
    ans = -math.inf

    for baseCol in range(n):
      # sums[i] := sum(matrix[i][baseCol..j])
      sums = [0] * m
      for j in range(baseCol, n):
        for i in range(m):
          sums[i] += matrix[i][j]
        # Find the maximum sum <= k of all the subarrays.
        accumulate = SortedList([0])
        prefix = 0
        for summ in sums:
          prefix += summ
          # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
          it = accumulate.bisect_left(prefix - k)
          if it != len(accumulate):
            # ans 是滚动维护的历史最大值。新候选 prefix - accumulate[it] 不能改进时保留原值。
            ans = max(ans, prefix - accumulate[it])
          accumulate.add(prefix)

    return ans

Solution = SolutionV1



# 解法 3 · 暴力求解(TLE)
# 求和最大的矩形，很容易让人想到先把(0, 0)到所有(i, j)位置的矩形的和求出来，然后再次遍历，求出所有子矩形中和最大的那个。 很无奈，超时了。（好像C++可以通过，python伤不起）
# 时间复杂度是O((MN)^2)，空间复杂度是O(MN)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/300-399/363.%20Max%20Sum%20of%20Rectangle%20No%20Larger%20Than%20K%20%E7%9F%A9%E5%BD%A2%E5%8C%BA%E5%9F%9F%E4%B8%8D%E8%B6%85%E8%BF%87%20K%20%E7%9A%84%E6%9C%80%E5%A4%A7%E6%95%B0%E5%80%BC%E5%92%8C.md
class SolutionV3(object):
    def maxSumSubmatrix(self, matrix, k):
        """
        :type matrix: List[List[int]]
        :type k: int
        :rtype: int
        """
        if not matrix or not matrix[0]: return 0
        M, N = len(matrix), len(matrix[0])
        sums = [[0] * N for _ in range(M)]
        res = float("-inf")
        for m in range(M):
            for n in range(N):
                t = matrix[m][n]
                if m > 0:
                    t += sums[m - 1][n]
                if n > 0:
                    t += sums[m][n - 1]
                if m > 0 and n > 0:
                    t -= sums[m - 1][n - 1]
                sums[m][n] = t
                for r in range(m + 1):
                    for c in range(n + 1):
                        d = sums[m][n]
                        if r > 0:
                            d -= sums[r - 1][n]
                        if c > 0:
                            d -= sums[m][c - 1]
                        if r > 0 and c > 0:
                            d += sums[r - 1][c - 1]
                        if d <= k:
                            # res 是滚动维护的历史最大值。新候选 d 不能改进时保留原值。
                            res = max(res, d)
        return res
