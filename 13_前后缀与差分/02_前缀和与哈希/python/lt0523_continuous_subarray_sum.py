# LeetCode 523 · 连续的子数组和 / Continuous Subarray Sum · Medium
# 配套笔记  ../LT_0523_前后缀与差分_连续的子数组和.md
# 同余外还要求下标距离至少二，保存最早位置。
# 手算样例 1（参数列表 → 参考结果）  [[23,2,4,6,7],6] → true
# 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
# 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #334
# https://leetcode.cn/problems/continuous-subarray-sum/
# 前缀和 + 哈希表、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0523.Continuous%20Subarray%20Sum/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/continuous-subarray-sum.md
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

# 解法 1 · 前缀和 + 哈希表
# 需要长度至少为 $2$ 且和为 $k$ 的倍数的子数组。枚举两端再求和是 $O(n^2)$，在 $n ≤ 10^5$ 下过慢。 前缀和模 $k$ 相同的两个位置，其之间的子数组和能被 $k$ 整除。哈希表记下每个余数首次出现的下标；再次遇到同一余数且间隔大于 $1$ 即可返回。余数 $0$ 预置下标 $-1$，以覆盖从开头出发的合法段。 根据题目描述，如果存在两个前缀和模 $k$ 的余数相同的位置 $i$ 和 $j$（不妨设 $j < i$），那么 $nums[j+1..i]$ 这个子数组的和是 $k$ 的倍数。 因此，我们可以使用哈希表存储每个前缀和模 $k$ 的余数第一次出现的位置。初始时，我们在哈希表中存入一对键值对 $(0, -1)$，表示前缀和为 $0$ 的余数 $0$ 出现在位置 $-1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0523.Continuous%20Subarray%20Sum/README.md
class SolutionV1:
    def checkSubarraySum(self, nums: list[int], k: int) -> bool:
        d = {0: -1}
        s = 0
        for i, x in enumerate(nums):
            # 样例 1 中的一步  s=0, x=23, k=6 → s=5。
            s = (s + x) % k
            if s not in d:
                d[s] = i
            elif i - d[s] > 1:
                return True
        return False

# 解法 2 · 枚举所有候选
# The straightforward approach is to check every possible subarray of size at least 2 and see if its sum is a multiple of `k`. A number is a multiple of `k` if dividing it by `k` leaves no remainder. We iterate through all starting and ending positions to examine every valid subarray.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/continuous-subarray-sum.md
class SolutionV2:
    def checkSubarraySum(self, nums: List[int], k: int) -> bool:
        for i in range(len(nums) - 1):
            sum = nums[i]
            # 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, len(nums)):
                sum += nums[j]
                if sum % k == 0:
                    return True
        return False

Solution = SolutionV1



# 解法 3 · 前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/523.%20Continuous%20Subarray%20Sum
class SolutionV3:
  def checkSubarraySum(self, nums: list[int], k: int) -> bool:
    prefix = 0
    prefixToIndex = {0: -1}

    for i, num in enumerate(nums):
      prefix += num
      if k != 0:
        prefix %= k
      if prefix in prefixToIndex:
        if i - prefixToIndex[prefix] > 1:
          return True
      else:
        # Set a new key if it's absent because the previous index is better.
        prefixToIndex[prefix] = i

    return False
