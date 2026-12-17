# LeetCode 2348 · 全 0 子数组的数目 / Number of Zero-Filled Subarrays · Medium
# 配套笔记  ../LT_2348_数学与数论_全_0_子数组的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,0,0,2,0,0,4]] → 6
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #805
# https://leetcode.cn/problems/number-of-zero-filled-subarrays/
# 遍历计数、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2348.Number%20of%20Zero-Filled%20Subarrays/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-zero-filled-subarrays.md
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

# 解法 1 · 遍历计数
# 全零子数组由连续零段决定。 $n ≤ 10^5$，应按段统计而非枚举两端。 扫过时维护当前连续零个数 $cnt$：遇到 $0$ 则 $cnt$ 加一并把 $cnt$ 累入答案（以该位置结尾的全零段）；遇到非零则清零。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2348.Number%20of%20Zero-Filled%20Subarrays/README.md
class SolutionV1:
    def zeroFilledSubarray(self, nums: list[int]) -> int:
        ans = cnt = 0
        for x in nums:
            if x == 0:
                # 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
                ans += cnt
            else:
                cnt = 0
        return ans

# 解法 2 · 枚举所有候选
# The most straightforward approach is to check every possible subarray and count those filled entirely with zeros. For each starting index, we extend the subarray as long as we keep seeing zeros, incrementing our count for each valid zero-filled subarray we find.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-zero-filled-subarrays.md
class SolutionV2:
    def zeroFilledSubarray(self, nums: List[int]) -> int:
        res = 0
        for i in range(len(nums)):
            for j in range(i, len(nums)):
                if nums[j] != 0:
                    break
                # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                res += 1
        return res

Solution = SolutionV1
