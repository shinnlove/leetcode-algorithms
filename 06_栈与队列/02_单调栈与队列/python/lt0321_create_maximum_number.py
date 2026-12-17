# LeetCode 321 · 拼接最大数 / Create Maximum Number · Hard
# 配套笔记  ../LT_0321_栈与队列_拼接最大数.md
# 手算样例 1（参数列表 → 参考结果）  [[3,4,6,5],[9,1,2,5,8,3],5] → [9,8,6,5,3]
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #1298
# https://leetcode.cn/problems/create-maximum-number/
# 枚举 + 单调栈、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0321.Create%20Maximum%20Number/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/321.%20Create%20Maximum%20Number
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

# 解法 1 · 枚举 + 单调栈
# 要从两数组按相对顺序各取若干位，拼成长度为 $k$ 的最大数。单一单调栈只能处理一个数组。 枚举从 $nums1$ 取 $x$ 位（可行范围内），两数组分别用单调栈抽长度为 $x$ 与 $k-x$ 的最大子序列，再按字典序归并。比较所有 $x$ 的合并结果取最大。归并时相等前缀须递归看后面，以免局部贪心出错。
# 时间复杂度 O(k(m + n + k^2))，空间复杂度 O(k)。其中 m 和 n 分别是数组 nums1 和 nums2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0321.Create%20Maximum%20Number/README.md
class SolutionV1:
    def maxNumber(self, nums1: list[int], nums2: list[int], k: int) -> list[int]:
        def f(nums: list[int], k: int) -> list[int]:
            n = len(nums)
            stk = [0] * k
            top = -1
            remain = n - k
            for x in nums:
                # 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                while top >= 0 and stk[top] < x and remain > 0:
                    top -= 1
                    remain -= 1
                if top + 1 < k:
                    top += 1
                    stk[top] = x
                else:
                    remain -= 1
            return stk

        def compare(nums1: list[int], nums2: list[int], i: int, j: int) -> bool:
            if i >= len(nums1):
                return False
            if j >= len(nums2):
                return True
            if nums1[i] > nums2[j]:
                return True
            if nums1[i] < nums2[j]:
                return False
            return compare(nums1, nums2, i + 1, j + 1)

        def merge(nums1: list[int], nums2: list[int]) -> list[int]:
            m, n = len(nums1), len(nums2)
            i = j = 0
            ans = [0] * (m + n)
            for k in range(m + n):
                if compare(nums1, nums2, i, j):
                    ans[k] = nums1[i]
                    i += 1
                else:
                    ans[k] = nums2[j]
                    j += 1
            return ans

        m, n = len(nums1), len(nums2)
        l, r = max(0, k - n), min(k, m)
        # 2. 样例 1 中的一步  k=5 → ans=[0,0,0,0,0]。
        ans = [0] * k
        for x in range(l, r + 1):
            arr1 = f(nums1, x)
            arr2 = f(nums2, k - x)
            arr = merge(arr1, arr2)
            if ans < arr:
                ans = arr
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(k(m + n)^2)，空间 O(m + n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/321.%20Create%20Maximum%20Number
class SolutionV2:
  def maxNumber(self, nums1: list[int], nums2: list[int], k: int) -> list[int]:
    def maxArray(nums: list[int], k: int) -> list[int]:
      res = []
      toTop = len(nums) - k
      for num in nums:
        while res and res[-1] < num and toTop > 0:
          res.pop()
          toTop -= 1
        res.append(num)
      return res[:k]

    def merge(nums1: list[int], nums2: list[int]) -> list[int]:
      return [max(nums1, nums2).pop(0) for _ in nums1 + nums2]

    return max(merge(maxArray(nums1, i), maxArray(nums2, k - i))
               for i in range(k + 1)
               if i <= len(nums1) and k - i <= len(nums2))

Solution = SolutionV1
