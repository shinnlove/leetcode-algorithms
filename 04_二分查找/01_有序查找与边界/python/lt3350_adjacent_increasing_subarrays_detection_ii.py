# LeetCode 3350 · 检测相邻递增子数组 II / Adjacent Increasing Subarrays Detection II · Medium
# 配套笔记  ../LT_3350_二分查找_检测相邻递增子数组_II.md
# 手算样例 1（参数列表 → 参考结果）  [[2,5,7,8,9,2,3,4,3,1]] → 3
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1948
# https://leetcode.cn/problems/adjacent-increasing-subarrays-detection-ii/
# 一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3350.Adjacent%20Increasing%20Subarrays%20Detection%20II/README.md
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
# 在 I 的判定之外，要求最大的 $k$。 $n ≤ 2 × 10^5$，必须在同一次断裂扫描中维护答案。 候选仍是「单段对半切」与「两段取短」，与 I 相同，只是把判定改成取最大。 扫描结束时的 $ans$ 即为所求 $k$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3350.Adjacent%20Increasing%20Subarrays%20Detection%20II/README.md
class SolutionV1:
    def maxIncreasingSubarrays(self, nums: list[int]) -> int:
        ans = pre = cur = 0
        for i, x in enumerate(nums):
            # 1. 本轮对 cur 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            cur += 1
            if i == len(nums) - 1 or x >= nums[i + 1]:
                # 2. ans 是滚动维护的历史最大值。新候选 cur // 2, min(pre, cur) 不能改进时保留原值。
                ans = max(ans, cur // 2, min(pre, cur))
                pre, cur = cur, 0
        return ans

Solution = SolutionV1
