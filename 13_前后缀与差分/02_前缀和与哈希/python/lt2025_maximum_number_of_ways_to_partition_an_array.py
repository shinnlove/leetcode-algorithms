# LeetCode 2025 · 分割数组的最多方案数 / Maximum Number of Ways to Partition an Array · Hard
# 配套笔记  ../LT_2025_前后缀与差分_分割数组的最多方案数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,-1,2],3] → 1
# 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
# 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1987
# https://leetcode.cn/problems/maximum-number-of-ways-to-partition-an-array/
# 前缀和 + 哈希表、哈希计数、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2025.Maximum%20Number%20of%20Ways%20to%20Partition%20an%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2025.%20Maximum%20Number%20of%20Ways%20to%20Partition%20an%20Array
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
# 分割要求左右和相等，即某个前缀等于总和一半。 $n ≤ 10^5$，至多改一个位置为 $k$，不能对每个改法再扫一遍前缀。 不改时，若总和为偶数，答案是前缀恰为半和的个数（不含末尾）。改 $nums[i]$ 为 $k$ 时，左侧前缀不变、右侧每个前缀加 $d=k-nums[i]$，合法切分分别对应两个不同的目标前缀。 用 $left$、 $right$ 维护当前下标两侧的前缀计数，从左扫到右即可在线性时间内取最大值。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2025.Maximum%20Number%20of%20Ways%20to%20Partition%20an%20Array/README.md
class SolutionV1:
    def waysToPartition(self, nums: list[int], k: int) -> int:
        n = len(nums)
        # 1. 样例 1 中的一步  nums[0]=2, n=3 → s=[2,2,2]。
        s = [nums[0]] * n
        right = defaultdict(int)
        for i in range(1, n):
            s[i] = s[i - 1] + nums[i]
            # 2. right 以 s[i - 1] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            right[s[i - 1]] += 1

        ans = 0
        if s[-1] % 2 == 0:
            ans = right[s[-1] // 2]

        left = defaultdict(int)
        for v, x in zip(s, nums):
            d = k - x
            if (s[-1] + d) % 2 == 0:
                t = left[(s[-1] + d) // 2] + right[(s[-1] - d) // 2]
                if ans < t:
                    ans = t
            # 3. left 以 v 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            left[v] += 1
            right[v] -= 1
        return ans

# 解法 2 · 哈希计数、前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2025.%20Maximum%20Number%20of%20Ways%20to%20Partition%20an%20Array
class SolutionV2:
  def waysToPartition(self, nums: list[int], k: int) -> int:
    n = len(nums)
    summ = sum(nums)
    prefix = 0
    # Count of sum(A[0..k)) - sum(A[k..n)) for k in [0..i)
    l = collections.Counter()
    # Count of sum(A[0..k)) - sum(A[k..n)) for k in [i..n)
    r = collections.Counter()

    for pivot in range(1, n):
      prefix += nums[pivot - 1]
      suffix = summ - prefix
      # 1. r 以 prefix - suffix 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      r[prefix - suffix] += 1

    ans = r[0]
    prefix = 0

    for num in nums:
      # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, l[k - num] + r[num - k])
      prefix += num
      suffix = summ - prefix
      diff = prefix - suffix
      # 3. r 以 diff 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
      r[diff] -= 1
      l[diff] += 1

    return ans

Solution = SolutionV1
