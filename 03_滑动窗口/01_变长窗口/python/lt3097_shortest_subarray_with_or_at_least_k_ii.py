# LeetCode 3097 · 或值至少为 K 的最短子数组 II / Shortest Subarray With OR at Least K II · Medium
# 配套笔记  ../LT_3097_滑动窗口_或值至少为_K_的最短子数组_II.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3],2] → 1
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1586
# https://leetcode.cn/problems/shortest-subarray-with-or-at-least-k-ii/
# 双指针 + 计数、哈希计数、位运算、LogTrick
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3097.Shortest%20Subarray%20With%20OR%20at%20Least%20K%20II/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3097.%20Shortest%20Subarray%20With%20OR%20at%20Least%20K%20II
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/127/c/README.md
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

# 解法 1 · 双指针 + 计数
# 题意与 I 相同，但 $n ≤ 2 × 10^5$，枚举子数组不再可行。 I 中「或值随右端单调、用位计数支持左端删除」的做法已是 $O(n log M)$，直接套用即可。 同一套双指针加 $32$ 位计数维护当前或值。
# 时间复杂度 O(n log M)，空间复杂度 O(log M)。其中 n 和 M 分别是数组的长度和数组中元素的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3097.Shortest%20Subarray%20With%20OR%20at%20Least%20K%20II/README.md
class SolutionV1:
    def minimumSubarrayLength(self, nums: list[int], k: int) -> int:
        n = len(nums)
        cnt = [0] * 32
        # 1. 样例 1 中的一步  n=3 → ans=4。
        ans = n + 1
        s = i = 0
        for j, x in enumerate(nums):
            s |= x
            for h in range(32):
                if x >> h & 1:
                    # 2. cnt 以 h 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[h] += 1
            while s >= k and i <= j:
                # 3. ans 是滚动维护的历史最小值。新候选 j - i + 1 不能改进时保留原值。
                ans = min(ans, j - i + 1)
                y = nums[i]
                for h in range(32):
                    if y >> h & 1:
                        # 4. cnt 以 h 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        cnt[h] -= 1
                        if cnt[h] == 0:
                            s ^= 1 << h
                i += 1
        return -1 if ans > n else ans

# 解法 2 · 哈希计数、位运算
# 时间 O(30n) = O(n)，空间 O(30) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3097.%20Shortest%20Subarray%20With%20OR%20at%20Least%20K%20II
class SolutionV2:
  # Same as 3095. Shortest Subarray With OR at Least K I
  def minimumSubarrayLength(self, nums: list[int], k: int) -> int:
    ans = len(nums) + 1
    ors = 0
    count = collections.Counter()

    l = 0
    for r, num in enumerate(nums):
      ors = self._orNum(ors, num, count)
      while ors >= k and l <= r:
        # 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
        ans = min(ans, r - l + 1)
        ors = self._undoOrNum(ors, nums[l], count)
        l += 1

    return -1 if ans == len(nums) + 1 else ans

  def _orNum(self, ors: int, num: int, count: dict[int, int]) -> int:
    for i in range(30):
      if num >> i & 1:
        # 2. count 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        count[i] += 1
        if count[i] == 1:
          ors += 1 << i
    return ors

  def _undoOrNum(self, ors: int, num: int, count: dict[int, int]) -> int:
    for i in range(30):
      if num >> i & 1:
        # 3. count 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
        count[i] -= 1
        if count[i] == 0:
          ors -= 1 << i
    return ors

# 解法 3 · LogTrick
# 本题和 3171. 找到按位或最接近 K 的子数组 思路是一样的，我的题解 详细解释了两个方法的原理。本文只留代码。
# 时间复杂度：O(nlog U)，其中 n 是 nums 的长度，U=max(nums)。由于 10^9<2^{30}，二进制数对应集合的大小不会超过 30，因此在或运算下，每个数字至多可以增大 30 次（从空集增大到有 30 个元素）。总体上看，二重循环的总循环次数等于每个数字可以增大的次数之和，即 O(nlog U)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/127/c/README.md
class SolutionV3:
    def minimumSubarrayLength(self, nums: List[int], k: int) -> int:
        ans = inf
        for i, x in enumerate(nums):
            if x >= k:
                return 1
            for j in range(i - 1, -1, -1):
                if nums[j] | x == nums[j]:
                    break
                nums[j] |= x
                if nums[j] >= k:
                    # ans 是滚动维护的历史最小值。新候选 i - j + 1 不能改进时保留原值。
                    ans = min(ans, i - j + 1)
        return ans if ans < inf else -1

Solution = SolutionV1
