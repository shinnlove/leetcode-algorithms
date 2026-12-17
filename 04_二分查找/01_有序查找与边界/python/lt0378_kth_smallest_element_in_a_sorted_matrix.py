# LeetCode 378 · 有序矩阵中第 K 小的元素 / Kth Smallest Element in a Sorted Matrix · Medium
# 配套笔记  ../LT_0378_二分查找_有序矩阵中第_K_小的元素.md
# 值域二分，通过矩阵计数判断第 K 小。
# 手算样例 1（参数列表 → 参考结果）  [[[1,5,9],[10,11,13],[12,13,15]],8] → 13
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #302
# https://leetcode.cn/problems/kth-smallest-element-in-a-sorted-matrix/
# 题解实现、堆、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0378.Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/378.%20Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix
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

# 解法 1 · 按值二分并统计矩阵秩
# 每行每列递增，求第 $k$ 小。展开排序为 $O(n^2 log n)$。第 $k$ 小必在 $[matrix[0][0], matrix[n-1][n-1]]$，可对值二分。 `check(mid)` 从左下（或右上）统计 $≤ mid$ 的个数，利用单调性 $O(n)$。个数 $≥ k$ 则收缩右界。答案为最小可行 $mid$。
# 若矩阵边长为 n，值域跨度为 R，阶梯计数一次 O(n)，总时间 O(n log(R+1))，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0378.Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix/README.md
class SolutionV1:
    def kthSmallest(self, matrix: list[list[int]], k: int) -> int:
        def check(matrix, mid, k, n):
            count = 0
            i, j = n - 1, 0
            while i >= 0 and j < n:
                if matrix[i][j] <= mid:
                    # 1. 本轮对 count 的贡献是 i + 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    count += i + 1
                    j += 1
                else:
                    # 2. 样例 1 中的一步  i=2 → i=1。
                    i -= 1
            return count >= k

        n = len(matrix)
        left, right = matrix[0][0], matrix[n - 1][n - 1]
        while left < right:
            # 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right) >> 1
            if check(matrix, mid, k, n):
                # 4. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid
            else:
                left = mid + 1
        return left

# 解法 2 · 堆
# 时间 O(x + klog x), 其中 x = min(n, k)，空间 O(x), 其中 x = min(n, k)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/378.%20Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix
class SolutionV2:
  def kthSmallest(self, matrix: list[list[int]], k: int) -> int:
    def numsNoGreaterThan(m: int) -> int:
      count = 0
      j = len(matrix[0]) - 1
      # For each row, find the first index j s.t. row[j] <= m s.t. the number of
      # numbers <= m for this row will be j + 1.
      for row in matrix:
        while j >= 0 and row[j] > m:
          j -= 1
        # 本轮对 count 的贡献是 j + 1。手推时保留累加前后的两个值，检查是否多算了一次。
        count += j + 1
      return count

    l = matrix[0][0]
    r = matrix[-1][-1]
    # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
    return bisect.bisect_left(range(l, r), k, key=numsNoGreaterThan) + l

# 解法 3 · 二分查找
# 时间 O(nlog(max - min))，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/378.%20Kth%20Smallest%20Element%20in%20a%20Sorted%20Matrix
class SolutionV3:
  def kthSmallest(self, matrix: list[list[int]], k: int) -> int:
    minHeap = []  # (matrix[i][j], i, j)

    i = 0
    while i < k and i < len(matrix):
      heapq.heappush(minHeap, (matrix[i][0], i, 0))
      i += 1

    # 边界自测  令 k 恰好等于 1，不会进入循环体。若改变比较符号，最小反例是什么？
    while k > 1:
      k -= 1
      _, i, j = heapq.heappop(minHeap)
      if j + 1 < len(matrix[0]):
        heapq.heappush(minHeap, (matrix[i][j + 1], i, j + 1))

    return minHeap[0][0]

Solution = SolutionV1
