# LeetCode 3312 · 查询排序后的最大公约数 / Sorted GCD Pair Queries · Hard
# 配套笔记  ../LT_3312_二分查找_查询排序后的最大公约数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,4],[0,2,2]] → [1,2,2]
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1190
# https://leetcode.cn/problems/sorted-gcd-pair-queries/
# 预处理 + 前缀和 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3312.Sorted%20GCD%20Pair%20Queries/README.md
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

# 解法 1 · 预处理 + 前缀和 + 二分查找
# 询问的是所有无序对 GCD 升序后的第 $q$ 项。 $n ≤ 10^5$，不能枚举数对。 对数论计数可先算「GCD 为 $i$ 的倍数」再容斥：倍数个数为 $v$ 时先加 $v(v-1)/2$，再从大到小减去 $cntG[2i],cntG[3i],\ldots$，得到恰为 $i$ 的对数。 对 $cntG$ 做前缀和后，每个询问二分第一个超过 $q$ 的位置即为答案。
# 时间复杂度 O(n + (M + q) log M)，空间复杂度 O(M)。其中 n 和 M 分别是数组 nums 的长度和最大值，而 q 是查询的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3312.Sorted%20GCD%20Pair%20Queries/README.md
class SolutionV1:
    def gcdValues(self, nums: list[int], queries: list[int]) -> list[int]:
        # 样例 1 中的一步  nums=[2,3,4] → mx=4。
        mx = max(nums)
        cnt = Counter(nums)
        cnt_g = [0] * (mx + 1)
        for i in range(mx, 0, -1):
            v = 0
            for j in range(i, mx + 1, i):
                v += cnt[j]
                cnt_g[i] -= cnt_g[j]
            cnt_g[i] += v * (v - 1) // 2
        s = list(accumulate(cnt_g))
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        return [bisect_right(s, q) for q in queries]

Solution = SolutionV1



# 解法 2 · 二分查找、前缀和
# 与首解相比，省去散列表。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。
# 时间 O(n · √{max(nums)})，空间 O(max(nums))
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3312.%20Sorted%20GCD%20Pair%20Queries
class SolutionV2:
  def gcdValues(self, nums: list[int], queries: list[int]) -> list[int]:
    maxNum = max(nums)
    # countDivisor[d] := the number of `nums` having `num % d == 0`
    countDivisor = [0] * (maxNum + 1)
    # countGcdPair[g] := the number of pairs having gcd == g
    countGcdPair = [0] * (maxNum + 1)

    for num in nums:
      for i in range(1, math.isqrt(num) + 1):
        if num % i == 0:
          countDivisor[i] += 1
          if i != num // i:
            countDivisor[num // i] += 1

    for gcd in range(maxNum, 0, -1):
      # There are C(countDivisor[gcd], 2) pairs that have a common divisor
      # that's a multiple of `gcd` (including the one that equals to `gcd`).
      # So, substract the multiples of `gcd` to have the number of pairs with a
      # gcd that's exactly `gcd`.
      countGcdPair[gcd] = countDivisor[gcd] * (countDivisor[gcd] - 1) // 2
      for largerGcd in range(2 * gcd, maxNum + 1, gcd):
        countGcdPair[gcd] -= countGcdPair[largerGcd]

    # prefixCountGcdPair[g] := the number of pairs having gcd <= g
    prefixCountGcdPair = list(itertools.accumulate(countGcdPair))
    # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
    return [bisect.bisect_left(prefixCountGcdPair, query + 1)
            for query in queries]
