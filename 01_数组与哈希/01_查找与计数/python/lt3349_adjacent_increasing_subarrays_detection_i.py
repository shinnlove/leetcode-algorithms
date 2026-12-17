# LeetCode 3349 · 检测相邻递增子数组 I / Adjacent Increasing Subarrays Detection I · Easy
# 配套笔记  ../LT_3349_数组与哈希_检测相邻递增子数组_I.md
# 手算样例 1（参数列表 → 参考结果）  [[2,5,7,8,9,2,3,4,3,1],3] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1223
# https://leetcode.cn/problems/adjacent-increasing-subarrays-detection-i/
# 一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3349.Adjacent%20Increasing%20Subarrays%20Detection%20I/README.md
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

# 解法 1 · 一次遍历
# 要判断是否存在两个相邻、长度均为 $k$ 的严格递增段。 $n ≤ 100$，枚举起点可行，一次扫描也能直接得到最大可行 $k$。 相邻两段要么来自同一段递增被从中切开（长度为 $⌊ cur/2 ⌋$），要么来自两段紧邻递增的较短者 $min(pre,cur)$。 在递增断裂处更新这两种候选，最后看最大值是否至少为 $k$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3349.Adjacent%20Increasing%20Subarrays%20Detection%20I/README.md
class SolutionV1:
    def hasIncreasingSubarrays(self, nums: list[int], k: int) -> bool:
        mx = pre = cur = 0
        for i, x in enumerate(nums):
            # 1. 本轮对 cur 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            cur += 1
            if i == len(nums) - 1 or x >= nums[i + 1]:
                # 2. mx 是滚动维护的历史最大值。新候选 cur // 2, min(pre, cur) 不能改进时保留原值。
                mx = max(mx, cur // 2, min(pre, cur))
                pre, cur = cur, 0
        return mx >= k

Solution = SolutionV1
