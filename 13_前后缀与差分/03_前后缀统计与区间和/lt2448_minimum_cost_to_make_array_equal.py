# LeetCode 2448 · 使数组相等的最小开销 / Minimum Cost to Make Array Equal · Hard
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1380
# https://leetcode.cn/problems/minimum-cost-to-make-array-equal/
# 前缀和 + 排序 + 枚举、排序 + 中位数、二分查找、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2448.Minimum%20Cost%20to%20Make%20Array%20Equal/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2448.%20Minimum%20Cost%20to%20Make%20Array%20Equal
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

# 解法 1 · 前缀和 + 排序 + 枚举
# 把所有数变成同一 $x$ 的代价是 $\sum |a_i-x|b_i$， $n ≤ 10^5$ 不能对每个可能 $x$ 暴力。按 $a$ 排序后，代价由左右加权和组成，可用 $a_i b_i$ 与 $b_i$ 的前缀和在枚举 $x=a_i$ 时 $O(1)$ 求出。 最优 $x$ 必取某个 $a_i$（分段线性），故枚举排序后的每个位置取最小代价。
# 时间复杂度 O(n log n)。其中 n 为数组 nums 的长度。主要是排序的时间复杂度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2448.Minimum%20Cost%20to%20Make%20Array%20Equal/README.md
class SolutionV1:
    def minCost(self, nums: list[int], cost: list[int]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        arr = sorted(zip(nums, cost))
        n = len(arr)
        f = [0] * (n + 1)
        g = [0] * (n + 1)
        for i in range(1, n + 1):
            a, b = arr[i - 1]
            f[i] = f[i - 1] + a * b
            g[i] = g[i - 1] + b
        ans = inf
        for i in range(1, n + 1):
            a = arr[i - 1][0]
            l = a * g[i - 1] - f[i - 1]
            r = f[n] - f[i] - a * (g[n] - g[i])
            ans = min(ans, l + r)
        return ans

# 解法 2 · 排序 + 中位数
# 方法一枚举了每个 $a_i$ 作为目标。将 $b_i$ 视为 $a_i$ 的出现次数后，加权中位数即为最优目标，只需找到前缀权超过一半的那个 $a$，再算一次总代价。
# 时间复杂度 O(n log n)。其中 n 为数组 nums 的长度。主要是排序的时间复杂度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2448.Minimum%20Cost%20to%20Make%20Array%20Equal/README.md
class SolutionV2:
    def minCost(self, nums: list[int], cost: list[int]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        arr = sorted(zip(nums, cost))
        mid = sum(cost) // 2
        s = 0
        for x, c in arr:
            s += c
            if s > mid:
                return sum(abs(v - x) * c for v, c in arr)

# 解法 3 · 二分查找、双指针
# 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
# 时间 O(nlog (max(nums) - min(nums)))，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2448.%20Minimum%20Cost%20to%20Make%20Array%20Equal
class SolutionV3:
  def minCost(self, nums: list[int], cost: list[int]) -> int:
    ans = 0
    l = min(nums)
    r = max(nums)

    def getCost(target: int) -> int:
      return sum(abs(num - target) * c for num, c in zip(nums, cost))

    while l < r:
      m = (l + r) // 2
      cost1 = getCost(m)
      cost2 = getCost(m + 1)
      ans = min(cost1, cost2)
      if cost1 < cost2:
        r = m
      else:
        l = m + 1

    return ans

Solution = SolutionV1
