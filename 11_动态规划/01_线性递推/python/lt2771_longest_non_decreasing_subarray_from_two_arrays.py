# LeetCode 2771 · 构造最长非递减子数组 / Longest Non-decreasing Subarray From Two Arrays · Medium
# 配套笔记  ../LT_2771_动态规划_构造最长非递减子数组.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,1],[1,2,1]] → 2
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1853
# https://leetcode.cn/problems/longest-non-decreasing-subarray-from-two-arrays/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2771.Longest%20Non-decreasing%20Subarray%20From%20Two%20Arrays/README.md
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

# 解法 1 · 动态规划
# 每个下标从 $nums1$ 或 $nums2$ 取一个值，求最长非递减连续段。枚举选取序列是指数级，但段必须连续，只需看相邻两列如何衔接。 用 $f,g$ 分别表示以本列 $nums1$、 $nums2$ 结尾的最长长度，由上一列两个选择中能接上的那些转移。滚动更新并维护全局最大。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2771.Longest%20Non-decreasing%20Subarray%20From%20Two%20Arrays/README.md
class SolutionV1:
    def maxNonDecreasingLength(self, nums1: list[int], nums2: list[int]) -> int:
        n = len(nums1)
        f = g = 1
        ans = 1
        for i in range(1, n):
            ff = gg = 1
            if nums1[i] >= nums1[i - 1]:
                # 1. ff 是滚动维护的历史最大值。新候选 f + 1 不能改进时保留原值。
                ff = max(ff, f + 1)
            if nums1[i] >= nums2[i - 1]:
                # 2. ff 是滚动维护的历史最大值。新候选 g + 1 不能改进时保留原值。
                ff = max(ff, g + 1)
            if nums2[i] >= nums1[i - 1]:
                # 3. gg 是滚动维护的历史最大值。新候选 f + 1 不能改进时保留原值。
                gg = max(gg, f + 1)
            if nums2[i] >= nums2[i - 1]:
                # 4. 样例 1 中的一步  gg=2, g=1 → gg=2。
                gg = max(gg, g + 1)
            f, g = ff, gg
            ans = max(ans, f, g)
        return ans

Solution = SolutionV1
