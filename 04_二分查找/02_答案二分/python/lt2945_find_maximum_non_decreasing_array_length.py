# LeetCode 2945 · 找到最大非递减数组的长度 / Find Maximum Non-decreasing Array Length · Hard
# 配套笔记  ../LT_2945_二分查找_找到最大非递减数组的长度.md
# 手算样例 1（参数列表 → 参考结果）  [[5,2,2]] → 1
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1126
# https://leetcode.cn/problems/find-maximum-non-decreasing-array-length/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2945.Find%20Maximum%20Non-decreasing%20Array%20Length/README.md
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

# 解法 1 · 前缀和与二分更新最后一段
# 每次把一段相邻元素合并为它们的和，最终数组须非递减，求最多段数。 $n ≤ 10^5$，不能枚举所有分割。设 $f[i]$ 为前 $i$ 个元素的最多段数，且最后一段之和应尽量小以便后续衔接；记该最后一段的起点相关信息于 $pre$。 前缀和 $s$ 上，下一段之和至少为上一段之和，故用二分查找最小的 $j$ 满足 $s[j]-s[i] ≥ s[i]-s[pre[i]]$，并允许 $pre$ 取前缀最大以继承更优起点。一次扫描加二分得到 $f[n]$。
# 有前缀和、动态规划及二分定位，每个下标一次 O(log n) 查找，总 O(n log n)，辅助 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2945.Find%20Maximum%20Non-decreasing%20Array%20Length/README.md
class SolutionV1:
    def findMaximumLength(self, nums: list[int]) -> int:
        n = len(nums)
        s = list(accumulate(nums, initial=0))
        # 样例 1 中的一步  n=3 → f=[0,0,0,0]。
        f = [0] * (n + 1)
        pre = [0] * (n + 2)
        for i in range(1, n + 1):
            pre[i] = max(pre[i], pre[i - 1])
            f[i] = f[pre[i]] + 1
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(s, s[i] * 2 - s[pre[i]])
            pre[j] = i
        return f[n]

Solution = SolutionV1



# 解法 2 · 前缀和 + 二分查找
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2945.%20Find%20Maximum%20Non-decreasing%20Array%20Length
class SolutionV2:
  def findMaximumLength(self, nums: list[int]) -> int:
    n = len(nums)
    INF = 10_000_000_000
    # prefix[i] := the sum of the first i nums
    prefix = list(itertools.accumulate(nums, initial=0))
    # dp[i] := the maximum number of elements in the increasing
    # sequence after processing the first i nums
    dp = [0] * (n + 1)
    # last[i] := the last sum after processing the first i nums
    last = [0] + [INF] * n

    for i in range(n):
      j = self._findIndex(i, prefix, last)
      # 写入 dp[i + 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
      dp[i + 1] = max(dp[i], dp[j] + 1)
      last[i + 1] = prefix[i + 1] - prefix[j]

    return dp[n]

  def _findIndex(self, i: int, prefix: list[int], last: list[int]) -> int:
    """Returns the index in [0..i].

    Returns the maximum index j in [0..i] s.t.
    prefix[i + 1] - prefix[j] >= last[j].
    """
    for j in range(i, -1, -1):
      if prefix[i + 1] - prefix[j] >= last[j]:
        return j

# 解法 3 · 动态规划, 贪心, 前缀和, 单调栈, 二分查找
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-maximum-non-decreasing-array-length.cpp

class SolutionV3(object):
    def findMaximumLength(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        dp = prefix = left = 0
        stk = [(0, 0, 0)]
        for right in range(len(nums)):
            prefix += nums[right]
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            left = bisect.bisect_left(stk, (prefix+1, 0, 0))-1
            last, dp = prefix-stk[left][1], stk[left][2]+1
            while stk and stk[-1][0] >= last+prefix:
                stk.pop()
            stk.append((last+prefix, prefix, dp))
        return dp


# Time:  O(nlogn)
# Space: O(n)
import bisect


# dp, greedy, prefix sum, binary search
