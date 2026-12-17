# LeetCode 2389 · 和有限的最长子序列 / Longest Subsequence With Limited Sum · Easy
# 配套笔记  ../LT_2389_二分查找_和有限的最长子序列.md
# 手算样例 1（参数列表 → 参考结果）  [[4,5,2,1],[3,10,21]] → [2,3,4]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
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
        # 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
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
        # 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        m = len(queries)
        ans = [0] * m
        idx = sorted(range(m), key=lambda i: queries[i])
        s = j = 0
        for i in idx:
            while j < len(nums) and s + nums[j] <= queries[i]:
                # 2. 本轮对 s 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += nums[j]
                j += 1
            ans[i] = j
        return ans

Solution = SolutionV1



# 解法 3 · 排序
# 时间 O(sort(nums) + qn)，空间 O(q)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2389.%20Longest%20Subsequence%20With%20Limited%20Sum
class SolutionV3:
  def answerQueries(self, nums: list[int], queries: list[int]) -> list[int]:
    # 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
    nums.sort()

    def numOfElementsLessThan(query: int) -> int:
      summ = 0
      for i, num in enumerate(nums):
        summ += num
        if summ > query:
          return i
      return len(nums)

    return [numOfElementsLessThan(query) for query in queries]
