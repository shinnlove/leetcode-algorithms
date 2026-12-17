# LeetCode 2587 · 重排数组以得到最大前缀分数 / Rearrange Array to Maximize Prefix Score · Medium
# 配套笔记  ../LT_2587_贪心_重排数组以得到最大前缀分数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,-1,0,1,-3,3,-3]] → 6
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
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
        # 1. 样例 1 中的一步  nums=[2,-1,0,1,-3,3,-3] → nums=[3,2,1,0,-1,-3,-3]。
        nums.sort(reverse=True)
        s = 0
        for i, x in enumerate(nums):
            # 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x
            if s <= 0:
                return i
        return len(nums)

Solution = SolutionV1



# 解法 2 · 排序、前缀和
# 时间 O(sort)，空间 O(sort)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2587.%20Rearrange%20Array%20to%20Maximize%20Prefix%20Score
class SolutionV2:
  def maxScore(self, nums: list[int]) -> int:
    return sum(num > 0
               for num in itertools.accumulate(sorted(nums, reverse=True)))
