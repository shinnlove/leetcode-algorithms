# LeetCode 164 · 最大间距 / Maximum Gap · Medium
# 配套笔记  ../LT_0164_排序与分治_最大间距.md
# 利用最大间距下界设计桶，答案来自桶间。
# 手算样例 1（参数列表 → 参考结果）  [[3,6,9,1]] → 3
# 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
# 21_排序与分治 / 01_排序实现与比较器 · 全局 #461
# https://leetcode.cn/problems/maximum-gap/
# 桶排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0164.Maximum%20Gap/README.md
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

# 解法 1 · 桶排序
# 求排序后相邻元素的最大差，要求线性时间。比较排序是 $O(n log n)$， $n≤ 10^5$。相邻差的最大值至少是 $(max-min)/(n-1)$，以该值为桶宽做桶排序：同一桶内的差小于这个下界，答案只可能出现在相邻非空桶的「后桶最小减前桶最大」。每个桶只记最小与最大。 假设数组 $nums$ 有 $n$ 个元素，所有元素从小到大依次是 $nums_0$ 到 $nums_{n - 1}$，最大间距是 $maxGap$。考虑数组中的最大元素和最小元素之差。 $$ nums_{n - 1} - nums_0 = \sum_{i = 1}^{n - 1} (nums_i - nums_{i - 1}) ≤{maxGap} × (n - 1) $$ 因此 $maxGap ≥ \dfrac{nums_{n - 1} - nums_0}{n - 1}$，即最大间距至少为 $\dfrac{nums_{n - 1} - nums_0}{n - 1}$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0164.Maximum%20Gap/README.md
class SolutionV1:
    def maximumGap(self, nums: list[int]) -> int:
        n = len(nums)
        if n < 2:
            return 0
        mi, mx = min(nums), max(nums)
        # 1. 样例 1 中的一步  mx=9, mi=1, n=4 → bucket_size=2。
        bucket_size = max(1, (mx - mi) // (n - 1))
        bucket_count = (mx - mi) // bucket_size + 1
        buckets = [[inf, -inf] for _ in range(bucket_count)]
        for v in nums:
            i = (v - mi) // bucket_size
            buckets[i][0] = min(buckets[i][0], v)
            buckets[i][1] = max(buckets[i][1], v)
        ans = 0
        prev = inf
        for curmin, curmax in buckets:
            if curmin > curmax:
                continue
            # 2. ans 是滚动维护的历史最大值。新候选 curmin - prev 不能改进时保留原值。
            ans = max(ans, curmin - prev)
            prev = curmax
        return ans

Solution = SolutionV1



# 解法 2 · 排序
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-gap.cpp

class SolutionV2(object):
    def maximumGap(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """

        if len(nums) < 2:
            return 0

        # 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        pre = nums[0]
        max_gap = float("-inf")

        for i in nums:
            # 2. max_gap 是滚动维护的历史最大值。新候选 i - pre 不能改进时保留原值。
            max_gap = max(max_gap, i - pre)
            pre = i
        return max_gap


