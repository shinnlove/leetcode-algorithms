# LeetCode 1546 · 和为目标值且不重叠的非空子数组的最大数目 / Maximum Number of Non-Overlapping Subarrays With Sum Equals Target · Medium
# 配套笔记  ../LT_1546_前后缀与差分_和为目标值且不重叠的非空子数组的最大数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,1,1,1,1],2] → 2
# 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
# 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1791
# https://leetcode.cn/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/
# 贪心 + 前缀和 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1546.Maximum%20Number%20of%20Non-Overlapping%20Subarrays%20With%20Sum%20Equals%20Target/README.md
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

# 解法 1 · 贪心 + 前缀和 + 哈希表
# 选出尽量多段互不重叠、和为 $target$ 的子数组。 $n≤ 10^5$，区间 DP 不可行。若两段相交，留下更靠左结束的那段不会减少后续可选数量。 从左到右用前缀和哈希表找最早结束的和为 $target$ 的段，计入答案后从下一段重新开始。贪心保证每段都尽量短、尽早结束，从而给后面留下更多空间。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1546.Maximum%20Number%20of%20Non-Overlapping%20Subarrays%20With%20Sum%20Equals%20Target/README.md
class SolutionV1:
    def maxNonOverlapping(self, nums: list[int], target: int) -> int:
        ans = 0
        i, n = 0, len(nums)
        while i < n:
            s = 0
            vis = {0}
            while i < n:
                # 1. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += nums[i]
                if s - target in vis:
                    # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 1
                    break
                i += 1
                # 3. 样例 1 中的一步  s=1, vis={0} → vis={0,1}。
                vis.add(s)
            i += 1
        return ans

Solution = SolutionV1



# 解法 2 · 前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1546.%20Maximum%20Number%20of%20Non-Overlapping%20Subarrays%20With%20Sum%20Equals%20Target
class SolutionV2:
  def maxNonOverlapping(self, nums: list[int], target: int) -> int:
    # Ending the subarray ASAP always has a better result.
    ans = 0
    prefix = 0
    prefixes = {0}

    # Greedily find the subarrays that equal to the target.
    for num in nums:
      # Check if there is a subarray ends in here and equals to the target.
      prefix += num
      if prefix - target in prefixes:
        # Find one and discard all the prefixes that have been used.
        ans += 1
        prefix = 0
        prefixes = {0}
      else:
        prefixes.add(prefix)

    return ans
