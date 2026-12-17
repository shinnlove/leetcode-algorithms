# LeetCode 2302 · 统计得分小于 K 的子数组数目 / Count Subarrays With Score Less Than K · Hard
# 配套笔记  ../LT_2302_滑动窗口_统计得分小于_K_的子数组数目.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,4,3,5],10] → 6
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #902
# https://leetcode.cn/problems/count-subarrays-with-score-less-than-k/
# 前缀和 + 二分查找、双指针、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2302.Count%20Subarrays%20With%20Score%20Less%20Than%20K/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2302.%20Count%20Subarrays%20With%20Score%20Less%20Than%20K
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

# 解法 1 · 前缀和 + 二分查找
# 子数组评分为和与长度之积。枚举全部子数组需 $O(n^2)$， $n ≤ 10^5$ 不可行。元素均为正，故固定右端后，窗口越长积分越大，合法左端构成前缀。 用前缀和把任意区间和变成常数查询，再对长度二分，找到使 $(s[i]-s[i-l])× l < k$ 的最大 $l$。每个右端点贡献 $l$ 个子数组。 我们先计算出数组 $nums$ 的前缀和数组 $s$，其中 $s[i]$ 表示数组 $nums$ 前 $i$ 个元素的和。 接下来，我们枚举数组 $nums$ 每个元素作为子数组的最后一个元素，对于每个元素，我们可以通过二分查找的方式找到最大的长度 $l$，使得 $s[i] - s[i - l] × l < k$。那么以该元素为最后一个元素的子数组个数即为 $l$，我们将所有的 $l$ 相加即为答案。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2302.Count%20Subarrays%20With%20Score%20Less%20Than%20K/README.md
class SolutionV1:
    def countSubarrays(self, nums: list[int], k: int) -> int:
        # 1. 样例 1 中的一步  nums=[2,1,4,3,5] → s=[0,2,3,7,10,15]。
        s = list(accumulate(nums, initial=0))
        ans = 0
        for i in range(1, len(s)):
            l, r = 0, i
            while l < r:
                mid = (l + r + 1) >> 1
                if (s[i] - s[i - mid]) * mid < k:
                    l = mid
                else:
                    r = mid - 1
            # 2. 本轮对 ans 的贡献是 l。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += l
        return ans

# 解法 2 · 双指针
# 方法一额外需要前缀数组，且每个右端点付出对数代价。正数保证积分随左端右移单调下降，因此左指针只需前进、不必回退。维护窗口和，一次扫过即可在线性时间内统计合法子数组。 我们可以使用双指针的方式，维护一个滑动窗口，使得窗口内的元素和小于 $k$。那么以当前元素为最后一个元素的子数组个数即为窗口的长度，我们将所有的窗口长度相加即为答案。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2302.Count%20Subarrays%20With%20Score%20Less%20Than%20K/README.md
class SolutionV2:
    def countSubarrays(self, nums: list[int], k: int) -> int:
        ans = s = j = 0
        for i, x in enumerate(nums):
            # 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x
            while s * (i - j + 1) >= k:
                s -= nums[j]
                j += 1
            # 2. 本轮对 ans 的贡献是 i - j + 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += i - j + 1
        return ans

# 解法 3 · 逐项维护状态
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2302.%20Count%20Subarrays%20With%20Score%20Less%20Than%20K
class SolutionV3:
  def countSubarrays(self, nums: list[int], k: int) -> int:
    ans = 0
    summ = 0

    l = 0
    for r, num in enumerate(nums):
      summ += num
      # 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      while summ * (r - l + 1) >= k:
        summ -= nums[l]
        l += 1
      ans += r - l + 1

    return ans

Solution = SolutionV1
