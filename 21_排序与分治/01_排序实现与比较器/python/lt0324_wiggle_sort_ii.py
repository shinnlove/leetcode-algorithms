# LeetCode 324 · 摆动排序 II / Wiggle Sort II · Medium
# 配套笔记  ../LT_0324_排序与分治_摆动排序_II.md
# 排序：排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
# 手算样例 1（参数列表 → 参考结果）  [[1,5,1,1,6,4]] → [1,6,1,5,1,4]
# 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
# 21_排序与分治 / 01_排序实现与比较器 · 全局 #799
# https://leetcode.cn/problems/wiggle-sort-ii/
# 排序、桶排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0324.Wiggle%20Sort%20II/README.md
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

# 解法 1 · 排序
# 排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
# 排序版时间O(n log n)、辅助空间O(n)；桶版值域上界U，时间O(n+U)、辅助空间O(U)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0324.Wiggle%20Sort%20II/README.md
class SolutionV1:
    def wiggleSort(self, nums: list[int]) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        # 样例 1 中的一步  nums=[1,5,1,1,6,4] → arr=[1,1,1,4,5,6]。
        arr = sorted(nums)
        n = len(arr)
        i, j = (n - 1) >> 1, n - 1
        for k in range(n):
            if k % 2 == 0:
                nums[k] = arr[i]
                i -= 1
            else:
                nums[k] = arr[j]
                j -= 1

# 解法 2 · 桶排序
# 排序后把较小一半和较大一半分别从大到小填入偶数位、奇数位，尽量把重复值隔开。题目要求严格小于/大于，不是普通非严格摆动。
# 排序版时间O(n log n)、辅助空间O(n)；桶版值域上界U，时间O(n+U)、辅助空间O(U)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0324.Wiggle%20Sort%20II/README.md
class SolutionV2:
    def wiggleSort(self, nums: list[int]) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        bucket = [0] * 5001
        for v in nums:
            # 1. bucket 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            bucket[v] += 1
        n = len(nums)
        j = 5000
        for i in range(1, n, 2):
            while bucket[j] == 0:
                j -= 1
            nums[i] = j
            # 2. bucket 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            bucket[j] -= 1
        for i in range(0, n, 2):
            while bucket[j] == 0:
                j -= 1
            nums[i] = j
            bucket[j] -= 1

Solution = SolutionV1



# 解法 3 · 逐项维护状态
# 时间 O(n) \to O(n^2)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/324.%20Wiggle%20Sort%20II
class SolutionV3:
  def wiggleSort(self, nums: list[int]) -> None:
    n = len(nums)
    median = self._findKthLargest(nums, (n + 1) // 2)

    def A(i: int):
      return (1 + 2 * i) % (n | 1)

    i = 0
    j = 0
    k = n - 1

    # 边界自测  令 i 恰好等于 k，仍会进入循环体。若改变比较符号，最小反例是什么？
    while i <= k:
      if nums[A(i)] > median:
        nums[A(i)], nums[A(j)] = nums[A(j)], nums[A(i)]
        i, j = i + 1, j + 1
      elif nums[A(i)] < median:
        nums[A(i)], nums[A(k)] = nums[A(k)], nums[A(i)]
        k -= 1
      else:
        i += 1

  # Same as 215. Kth Largest Element in an Array
  def _findKthLargest(self, nums: list[int], k: int) -> int:
    def quickSelect(l: int, r: int, k: int) -> int:
      randIndex = random.randint(0, r - l) + l
      nums[randIndex], nums[r] = nums[r], nums[randIndex]
      pivot = nums[r]

      nextSwapped = l
      for i in range(l, r):
        if nums[i] >= pivot:
          nums[nextSwapped], nums[i] = nums[i], nums[nextSwapped]
          nextSwapped += 1
      nums[nextSwapped], nums[r] = nums[r], nums[nextSwapped]

      count = nextSwapped - l + 1  # Number of nums >= pivot
      if count == k:
        return nums[nextSwapped]
      if count > k:
        return quickSelect(l, nextSwapped - 1, k)
      return quickSelect(nextSwapped + 1, r, k - count)

    return quickSelect(0, len(nums) - 1, k)
