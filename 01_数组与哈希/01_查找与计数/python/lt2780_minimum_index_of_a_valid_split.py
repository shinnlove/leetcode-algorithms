# LeetCode 2780 · 合法分割的最小下标 / Minimum Index of a Valid Split · Medium
# 配套笔记  ../LT_2780_数组与哈希_合法分割的最小下标.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,2,2]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1863
# https://leetcode.cn/problems/minimum-index-of-a-valid-split/
# 哈希表、Boyer-Moore Voting Algorithm、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2780.Minimum%20Index%20of%20a%20Valid%20Split/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-index-of-a-valid-split.md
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

# 解法 1 · 哈希表
# 合法分割要求左右两段的支配元素相同。支配元素是出现次数严格过半者，整个数组的支配元素若存在则唯一，分割后也必须是它。 先用计数找出全局众数 $x$ 及其频次，再扫前缀累计 $x$ 的次数，当左右两段都严格过半时返回当前下标。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2780.Minimum%20Index%20of%20a%20Valid%20Split/README.md
class SolutionV1:
    def minimumIndex(self, nums: list[int]) -> int:
        # 1. 样例 1 中的一步  nums=[1,2,2,2] → x=2, cnt=3。
        x, cnt = Counter(nums).most_common(1)[0]
        cur = 0
        for i, v in enumerate(nums, 1):
            if v == x:
                # 2. 本轮对 cur 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cur += 1
                if cur * 2 > i and (cnt - cur) * 2 > len(nums) - i:
                    return i - 1
        return -1

# 解法 2 · Boyer-Moore Voting Algorithm
# Since the problem guarantees a dominant element exists in the full array, we can first identify it using Boyer-Moore voting. This algorithm finds the majority element in O(n) time and O(1) space by maintaining a candidate and a counter. Once we know the dominant element, we just need to track its count on each side as we scan through, checking if it remains dominant in both portions at each potential split.
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-index-of-a-valid-split.md
class SolutionV2:
    def minimumIndex(self, nums: List[int]) -> int:
        majority = count = 0
        for num in nums:
            if count == 0:
                majority = num
            count += (1 if majority == num else -1)

        left_cnt, right_cnt = 0, nums.count(majority)

        for i in range(len(nums)):
            if nums[i] == majority:
                left_cnt += 1
                right_cnt -= 1

            left_len = i + 1
            right_len = len(nums) - i - 1

            if 2 * left_cnt > left_len and 2 * right_cnt > right_len:
                return i

        return -1

# 解法 3 · 枚举所有候选
# A valid split requires that the same element is dominant in both the left and right subarrays. The dominant element must appear more than half the time in each part. The straightforward approach is to try every possible split point and, for each one, count element frequencies in both halves. We then check if any element satisfies the dominance condition on both sides.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-index-of-a-valid-split.md
class SolutionV3:
    def minimumIndex(self, nums: List[int]) -> int:
        n = len(nums)

        for i in range(n - 1):
            left_cnt = defaultdict(int)
            for l in range(i + 1):
                # 1. left_cnt 以 nums[l] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                left_cnt[nums[l]] += 1

            right_cnt = defaultdict(int)
            for r in range(i + 1, n):
                # 2. right_cnt 以 nums[r] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                right_cnt[nums[r]] += 1

            for num in left_cnt:
                if left_cnt[num] > (i + 1) // 2 and right_cnt[num] > (n - i - 1) // 2:
                    return i

        return -1

Solution = SolutionV1
