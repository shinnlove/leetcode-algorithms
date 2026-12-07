# LeetCode 2389 · 和有限的最长子序列 / Longest Subsequence With Limited Sum · Easy
# 04_二分查找 / 01_有序查找与边界 · 全局 #1127
# https://leetcode.cn/problems/longest-subsequence-with-limited-sum/
# 排序 + 前缀和 + 二分查找、排序 + 离线查询 + 双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2389.Longest%20Subsequence%20With%20Limited%20Sum/README.md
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

# 解法 1 · 排序 + 前缀和 + 二分查找
# 子序列和不超过查询值且尽量长，应取最小的若干元素。 $n,m ≤ 1000$，排序后前缀和即可。 升序后前缀 $s[j]$ 是选 $j+1$ 个最小元的和。对每个查询二分第一个超过上限的位置，下标即最大长度。
# 时间复杂度 O((n + m) log n)，空间复杂度 O(n) 或 O(log n)。其中 n 和 m 分别是数组 nums 和 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2389.Longest%20Subsequence%20With%20Limited%20Sum/README.md
class SolutionV1:
    def answerQueries(self, nums: list[int], queries: list[int]) -> list[int]:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        s = list(accumulate(nums))
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        return [bisect_right(s, q) for q in queries]

# 解法 2 · 排序 + 离线查询 + 双指针
# 方法一对每个查询独立二分。查询离线按上限排序后，双指针只向前加元素，总时间在排序之外变为线性。
# 时间复杂度 O(n log n + m)，空间复杂度 O(m)。其中 n 和 m 分别是数组 nums 和 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2389.Longest%20Subsequence%20With%20Limited%20Sum/README.md
class SolutionV2:
    def answerQueries(self, nums: list[int], queries: list[int]) -> list[int]:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        m = len(queries)
        ans = [0] * m
        idx = sorted(range(m), key=lambda i: queries[i])
        s = j = 0
        for i in idx:
            while j < len(nums) and s + nums[j] <= queries[i]:
                s += nums[j]
                j += 1
            ans[i] = j
        return ans

Solution = SolutionV1



# 解法 3 · 排序
# 代码使用递归调用。与首解相比，省去二分定位、前缀或后缀表。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(sort(nums) + qn)，空间 O(q)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2389.%20Longest%20Subsequence%20With%20Limited%20Sum
class SolutionV3:
  def answerQueries(self, nums: list[int], queries: list[int]) -> list[int]:
    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    nums.sort()

    def numOfElementsLessThan(query: int) -> int:
      summ = 0
      for i, num in enumerate(nums):
        summ += num
        if summ > query:
          return i
      return len(nums)

    return [numOfElementsLessThan(query) for query in queries]
