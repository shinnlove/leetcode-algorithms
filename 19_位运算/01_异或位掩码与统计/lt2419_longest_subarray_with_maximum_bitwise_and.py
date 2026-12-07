# LeetCode 2419 · 按位与最大的最长子数组 / Longest Subarray With Maximum Bitwise AND · Medium
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1852
# https://leetcode.cn/problems/longest-subarray-with-maximum-bitwise-and/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2419.Longest%20Subarray%20With%20Maximum%20Bitwise%20AND/README.md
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

# 解法 1 · 脑筋急转弯
# 按位与不会使数值变大，故子数组 AND 的最大值只能是数组最大值 $mx$。一段子数组的 AND 等于 $mx$，当且仅当其中每个元素都是 $mx$。 问题化为 $mx$ 的最长连续段。先求最大值，再扫一遍统计其连续出现次数。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2419.Longest%20Subarray%20With%20Maximum%20Bitwise%20AND/README.md
class SolutionV1:
    def longestSubarray(self, nums: list[int]) -> int:
        mx = max(nums)
        ans = cnt = 0
        for x in nums:
            if x == mx:
                cnt += 1
                ans = max(ans, cnt)
            else:
                cnt = 0
        return ans

Solution = SolutionV1
