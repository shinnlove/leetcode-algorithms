# LeetCode 1031 · 两个无重叠子数组的最大和 / Maximum Sum of Two Non-Overlapping Subarrays · Medium
# 配套笔记  ../LT_1031_滑动窗口_两个无重叠子数组的最大和.md
# 手算样例 1（参数列表 → 参考结果）  [[0,6,5,2,2,5,1,9,4],1,2] → 20
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1349
# https://leetcode.cn/problems/maximum-sum-of-two-non-overlapping-subarrays/
# 前缀和 + 枚举、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1031.Maximum%20Sum%20of%20Two%20Non-Overlapping%20Subarrays/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1031.%20Maximum%20Sum%20of%20Two%20Non-Overlapping%20Subarrays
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

# 解法 1 · 前缀和 + 枚举
# 枚举两段的左右端点需要 $O(n^2)$，长度 $n≤ 1000$ 偏紧。固定其中一段后，另一段的最优位置只取决于它左侧（或右侧）定长窗口的最大和。 前缀和使任意定长窗口的和可在 $O(1)$ 取出。分「长为 $firstLen$ 的段在左」与「长为 $secondLen$ 的段在左」两种情形，扫右段左端点时用变量 $t$ 维护左侧窗口的历史最大和。 两种情形各扫一遍，取较大者。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1031.Maximum%20Sum%20of%20Two%20Non-Overlapping%20Subarrays/README.md
class SolutionV1:
    def maxSumTwoNoOverlap(self, nums: list[int], firstLen: int, secondLen: int) -> int:
        n = len(nums)
        s = list(accumulate(nums, initial=0))
        ans = t = 0
        i = firstLen
        while i + secondLen - 1 < n:
            # 1. t 是滚动维护的历史最大值。新候选 s[i] - s[i - firstLen] 不能改进时保留原值。
            t = max(t, s[i] - s[i - firstLen])
            ans = max(ans, t + s[i + secondLen] - s[i])
            i += 1
        t = 0
        i = secondLen
        while i + firstLen - 1 < n:
            # 2. t 是滚动维护的历史最大值。新候选 s[i] - s[i - secondLen] 不能改进时保留原值。
            t = max(t, s[i] - s[i - secondLen])
            ans = max(ans, t + s[i + firstLen] - s[i])
            i += 1
        return ans

# 解法 2 · 状态递推
# 前缀或分组累计使每个元素只处理常数次。总时间 O(n)，数组型预处理 O(n) 空间，若滚动保存可更低。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1031.%20Maximum%20Sum%20of%20Two%20Non-Overlapping%20Subarrays
class SolutionV2:
  def maxSumTwoNoOverlap(
      self,
      nums: list[int],
      firstLen: int,
      secondLen: int,
  ) -> int:
    def helper(l: int, r: int) -> int:
      n = len(nums)
      left = [0] * n
      summ = 0

      for i in range(n):
        summ += nums[i]
        # 边界自测  令 i 恰好等于 l，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if i >= l:
          summ -= nums[i - l]
        if i >= l - 1:
          left[i] = max(left[i - 1], summ) if i > 0 else summ

      right = [0] * n
      summ = 0

      for i in reversed(range(n)):
        summ += nums[i]
        if i <= n - r - 1:
          summ -= nums[i + r]
        if i <= n - r:
          right[i] = max(right[i + 1], summ) if i < n - 1 else summ

      return max(left[i] + right[i + 1] for i in range(n - 1))

    return max(helper(firstLen, secondLen), helper(secondLen, firstLen))

Solution = SolutionV1
