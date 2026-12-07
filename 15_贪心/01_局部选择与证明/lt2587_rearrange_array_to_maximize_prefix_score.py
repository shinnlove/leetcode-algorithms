# LeetCode 2587 · 重排数组以得到最大前缀分数 / Rearrange Array to Maximize Prefix Score · Medium
# 15_贪心 / 01_局部选择与证明 · 全局 #1927
# https://leetcode.cn/problems/rearrange-array-to-maximize-prefix-score/
# 贪心 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2587.Rearrange%20Array%20to%20Maximize%20Prefix%20Score/README.md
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

# 解法 1 · 贪心 + 排序
# 重排数组，使严格为正的前缀和尽量多。正数应尽早出现，负数尽量靠后，故降序排列。 累加前缀，一旦和落入非正，后面只会更小，此前的个数即为答案；全程为正则答案是 $n$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2587.Rearrange%20Array%20to%20Maximize%20Prefix%20Score/README.md
class SolutionV1:
    def maxScore(self, nums: list[int]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort(reverse=True)
        s = 0
        for i, x in enumerate(nums):
            s += x
            if s <= 0:
                return i
        return len(nums)

Solution = SolutionV1



# 解法 2 · 排序、前缀和
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(sort)，空间 O(sort)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2587.%20Rearrange%20Array%20to%20Maximize%20Prefix%20Score
class SolutionV2:
  def maxScore(self, nums: list[int]) -> int:
    return sum(num > 0
               # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
               for num in itertools.accumulate(sorted(nums, reverse=True)))
