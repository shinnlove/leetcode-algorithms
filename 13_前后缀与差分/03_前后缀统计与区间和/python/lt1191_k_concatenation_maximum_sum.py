# LeetCode 1191 · K 次串联后最大子数组之和 / K-Concatenation Maximum Sum · Medium
# 配套笔记  ../LT_1191_前后缀与差分_K_次串联后最大子数组之和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2],3] → 9
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1690
# https://leetcode.cn/problems/k-concatenation-maximum-sum/
# 前缀和 + 分类讨论
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1191.K-Concatenation%20Maximum%20Sum/README.md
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

# 解法 1 · 前缀和 + 分类讨论
# 数组重复 $k$ 次后的最大子段和，子段至多跨过整段重复。先在单份上做 Kadane 得 $mxSub$，并记录最大前缀、最小前缀（从而得最大后缀）。 $k=1$ 时即为 $mxSub$；否则还可取「前缀+后缀」，若总和为正还可再加中间 $k-2$ 个整段。 $k$ 可达 $10^5$，不能真正拼接。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1191.K-Concatenation%20Maximum%20Sum/README.md
class SolutionV1:
    def kConcatenationMaxSum(self, arr: list[int], k: int) -> int:
        s = mx_pre = mi_pre = mx_sub = 0
        for x in arr:
            # 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x
            mx_pre = max(mx_pre, s)
            # 2. mi_pre 是滚动维护的历史最小值。新候选 s 不能改进时保留原值。
            mi_pre = min(mi_pre, s)
            mx_sub = max(mx_sub, s - mi_pre)
        # 3. 样例 1 中的一步  mx_sub=3 → ans=3。
        ans = mx_sub
        mod = 10**9 + 7
        if k == 1:
            return ans % mod
        mx_suf = s - mi_pre
        # 4. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        ans = max(ans, mx_pre + mx_suf)
        if s > 0:
            ans = max(ans, (k - 2) * s + mx_pre + mx_suf)
        return ans % mod

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1191.%20K-Concatenation%20Maximum%20Sum
class SolutionV2:
  def kConcatenationMaxSum(self, arr: list[int], k: int) -> int:
    MOD = 1_000_000_007
    sz = len(arr) * (1 if k == 1 else 2)
    summ = sum(arr)
    # The concatenated array will be [arr1, arr2, ..., arrk].
    # If sum(arr) > 0 and k > 2, then arr2, ..., arr(k - 1) should be included.
    # Equivalently, maxSubarraySum is from arr1 and arrk.
    if summ > 0 and k > 2:
      return (self._kadane(arr, sz) + summ * (k - 2)) % MOD
    return self._kadane(arr, sz) % MOD

  def _kadane(self, arr: list[int], sz: int) -> int:
    ans = 0
    summ = 0
    for i in range(sz):
      a = arr[i % len(arr)]
      summ = max(a, summ + a)
      # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, summ)
    return ans
