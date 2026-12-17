# LeetCode 1674 · 使数组互补的最少操作次数 / Minimum Moves to Make Array Complementary · Medium
# 13_前后缀与差分 / 04_差分与事件累加 · 全局 #707
# https://leetcode.cn/problems/minimum-moves-to-make-array-complementary/
# 差分数组、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1674.Minimum%20Moves%20to%20Make%20Array%20Complementary/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1674.%20Minimum%20Moves%20to%20Make%20Array%20Complementary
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

# 解法 1 · 差分数组
# 要把每对 $nums[i]+nums[n-1-i]$ 都变成同一个和 $s$，每次把一个数改到 $[1,limit]$。 $n$ 与 $limit$ 都可达 $10^5$，不能对每个 $s$ 再扫一遍数对。 一对 $(x,y)$（ $x≤ y$）对 $s$ 的代价在若干区间上分别是 $2$、 $1$、 $0$、 $1$、 $2$，用差分数组把这些区间更新叠在 $[2,2·limit]$ 上。 前缀和后取最小即最少修改次数。 假设最终的数组中，数对 $nums[i]$ 和 $nums[n-i-1]$ 的和为 $s$。 我们不妨设 $x$ 为 $nums[i]$ 和 $nums[n-i-1]$ 的较小值，设 $y$ 为 $nums[i]$ 和 $nums[n-i-1]$ 的较大值。 对于每一对数，我们有以下几种情况： - 如果不需要替换，那么 $x + y = s$。 - 如果替换一次，那么 $x + 1 ≤ s ≤ y + limit$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1674.Minimum%20Moves%20to%20Make%20Array%20Complementary/README.md
class SolutionV1:
    def minMoves(self, nums: list[int], limit: int) -> int:
        d = [0] * (2 * limit + 2)
        n = len(nums)
        for i in range(n // 2):
            x, y = nums[i], nums[-i - 1]
            if x > y:
                x, y = y, x
            d[2] += 2
            d[x + 1] -= 2
            d[x + 1] += 1
            d[x + y] -= 1
            d[x + y + 1] += 1
            d[y + limit + 1] -= 1
            d[y + limit + 1] += 2
        return min(accumulate(d[2:]))

# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return ans` 给出了这一版最终取值的位置。
# 时间 O(n + limit)，空间 O(limit)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1674.%20Minimum%20Moves%20to%20Make%20Array%20Complementary
class SolutionV2:
  def minMoves(self, nums: list[int], limit: int) -> int:
    n = len(nums)
    ans = n
    # delta[i] := the number of moves needed when target goes from i - 1 to i
    delta = [0] * (limit * 2 + 2)

    for i in range(n // 2):
      a = nums[i]
      b = nums[n - 1 - i]
      delta[min(a, b) + 1] -= 1
      delta[a + b] -= 1
      delta[a + b + 1] += 1
      delta[max(a, b) + limit + 1] += 1

    # Initially, we need `moves` when the target is 2.
    moves = n
    for i in range(2, limit * 2 + 1):
      moves += delta[i]
      ans = min(ans, moves)

    return ans

Solution = SolutionV1
