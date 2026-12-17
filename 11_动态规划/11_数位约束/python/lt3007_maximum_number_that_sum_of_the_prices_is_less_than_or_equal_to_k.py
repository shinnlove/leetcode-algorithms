# LeetCode 3007 · 价值和小于等于 K 的最大数字 / Maximum Number That Sum of the Prices Is Less Than or Equal to K · Medium
# 配套笔记  ../LT_3007_动态规划_价值和小于等于_K_的最大数字.md
# 手算样例 1（参数列表 → 参考结果）  [9,1] → 6
# 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
# 11_动态规划 / 11_数位约束 · 全局 #1689
# https://leetcode.cn/problems/maximum-number-that-sum-of-the-prices-is-less-than-or-equal-to-k/
# 二分查找 + 数位 DP、二分查找、位运算、试填法（逐位构造）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3007.Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3007.%20Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/380/c/README.md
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

# 解法 1 · 二分查找 + 数位 DP
# 价值随 $num$ 单调不减，而 $k$ 可达 $10^{15}$，不能逐个累加。 判定「 $1$ 到 $mid$ 的价值是否 $≤ k$」是一个典型的数位计数问题：每一位是否计分只取决于其下标是否为 $x$ 的倍数。 因此对 $num$ 二分，并用记忆化按二进制位统计：在受限/非受限下累计已经置位的有价位个数。
# 时间复杂度 O(log^2 k)，空间复杂度 O(log k)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3007.Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K/README.md
class SolutionV1:
    def findMaximumNumber(self, k: int, x: int) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(pos, limit, cnt):
            if pos == 0:
                return cnt
            ans = 0
            up = (self.num >> (pos - 1) & 1) if limit else 1
            for i in range(up + 1):
                # 2. 样例 1 中的一步  ans=0, pos=1, limit=False → ans=1。
                ans += dfs(pos - 1, limit and i == up, cnt + (i == 1 and pos % x == 0))
            return ans

        l, r = 1, 10**18
        while l < r:
            mid = (l + r + 1) >> 1
            self.num = mid
            v = dfs(mid.bit_length(), True, 0)
            dfs.cache_clear()
            if v <= k:
                l = mid
            else:
                r = mid - 1
        return l

# 解法 2 · 二分查找、位运算
# 时间 O(log 10^5)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3007.%20Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K
class SolutionV2:
  def findMaximumNumber(self, k: int, x: int) -> int:
    def getSumPrices(num: int) -> int:
      """Returns the sum of prices of all numbers from 1 to `num`."""
      sumPrices = 0
      # Increment `num` to account the 0-th row in the count of groups.
      num += 1
      for i in range(num.bit_length(), 0, -1):
        if i % x == 0:
          # 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
          groupSize = 1 << i
          halfGroupSize = 1 << i - 1
          sumPrices += num // groupSize * halfGroupSize
          sumPrices += max(0, (num % groupSize) - halfGroupSize)
      return sumPrices

    l = 1
    r = 10**15
    # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
    return bisect.bisect_right(range(l, r + 1), k, key=getSumPrices) - 1 + l

# 解法 3 · 试填法（逐位构造）
# - 时间复杂度：$O≤ft(\dfrac{log^2 k}{x}\right)$。$num$ 的二进制长度为 $m=O(x + log k)$，我们统计了其中的 $O(m/x)$ 个比特位，所以每次二分需要 $O≤ft(\dfrac{log k}{x}\right)$ 的时间。再算上 $O(x + log k)$ 的二分次数，总的时间复杂度为 $O≤ft(\dfrac{log^2 k}{x}\right)$。 - 空间复杂度：$O(1)$。 为方便计算，计算小于 $num$ 的价值和，最后返回的时候把 $num$ 减一，表示小于等于 $num$。 从高到低构建 $num$ 的每个比特位。设当前枚举到 $num$ 的从低到高的第 $i$ 个比特位（$i$ 从 $0$ 开始），设 $i$ 左边有 $pre_1$ 个编号是 $x$ 的倍数且填了 $1$ 的比特位。
# 时间复杂度：O(x+log k)。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/380/c/README.md
class SolutionV3:
    def findMaximumNumber(self, k: int, x: int) -> int:
        num = pre1 = 0
        for i in range(((k + 1) << x).bit_length() - 1, -1, -1):
            cnt = (pre1 << i) + (i // x << i >> 1)
            if cnt <= k:
                k -= cnt
                # 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                num |= 1 << i
                pre1 += (i + 1) % x == 0
        return num - 1

Solution = SolutionV1
