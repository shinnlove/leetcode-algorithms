# LeetCode 3471 · 找出最大的几近缺失整数 / Find the Largest Almost Missing Integer · Easy
# 配套笔记  ../LT_3471_数组与哈希_找出最大的几近缺失整数.md
# 手算样例 1（参数列表 → 参考结果）  [[3,9,2,1,7],3] → 7
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1259
# https://leetcode.cn/problems/find-the-largest-almost-missing-integer/
# 分情况讨论
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3471.Find%20the%20Largest%20Almost%20Missing%20Integer/README.md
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

# 解法 1 · 分情况讨论
# 几近缺失整数在全部长度为 $k$ 的窗里恰好出现一次。不同 $k$ 下候选集合不同，统一枚举每个值的出现次数会漏掉窗口覆盖关系。 $k=1$ 时每个元素自成窗口，答案是出现恰好一次的最大值； $k=n$ 时只有一个窗口，答案是全局最大。 $1<k<n$ 时，中间元素至少落在两个窗里，只有两端 $nums[0]$、 $nums[n-1]$ 可能恰好出现一次。检查它们是否在别处重复，取较大者，否则 $-1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3471.Find%20the%20Largest%20Almost%20Missing%20Integer/README.md
class SolutionV1:
    def largestInteger(self, nums: list[int], k: int) -> int:
        def f(k: int) -> int:
            for i, x in enumerate(nums):
                if i != k and x == nums[k]:
                    return -1
            return nums[k]

        if k == 1:
            cnt = Counter(nums)
            return max((x for x, v in cnt.items() if v == 1), default=-1)
        if k == len(nums):
            return max(nums)
        return max(f(0), f(len(nums) - 1))

Solution = SolutionV1



# 解法 2 · 哈希计数
# 与首解相比，省去递归调用。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n)，空间 O(50) = O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3471.%20Find%20the%20Largest%20Almost%20Missing%20Integer
class SolutionV2:
  def largestInteger(self, nums: list[int], k: int) -> int:
    if k == len(nums):
      return max(nums)
    count = collections.Counter(nums)
    if k == 1:
      return max([num for num in nums if count[num] == 1], default=-1)
    return max(
        nums[0] if count[nums[0]] == 1 else -1,
        nums[-1] if count[nums[-1]] == 1 else -1
    )
