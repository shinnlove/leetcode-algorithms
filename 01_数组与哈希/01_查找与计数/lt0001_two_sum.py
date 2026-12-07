# LeetCode 1 · 两数之和 / Two Sum · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #1
# https://leetcode.cn/problems/two-sum/
# 单遍哈希、带原下标排序与相向双指针、枚举下标对
# https://leetcode.cn/problems/two-sum/solution/liang-shu-zhi-he-by-leetcode-solution/
# 本版编写 · 排序与双指针对照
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

# 解法 1 · 单遍哈希
# 先查询左侧前缀中的补数，再记录当前下标。查表时当前下标尚未入表，所以相等值也需要两个位置。
# 时间均摊 O(n)，空间 O(n)。
# 参考 https://leetcode.cn/problems/two-sum/solution/liang-shu-zhi-he-by-leetcode-solution/
class SolutionV1:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        seen = {}
        for right, value in enumerate(nums):
            # 查询发生在插入之前，[3, 3] 的第二个 3 才能匹配第一个。
            complement = target - value
            if complement in seen:
                return [seen[complement], right]
            seen[value] = right
        raise ValueError("No pair")

# 解法 2 · 带原下标排序与相向双指针
# 先建立数值和下标的对。若最小值与最大值之和仍偏小，可排除左端与任何更小值的组合。
# 时间 O(n log n)，空间 O(n)。
# 本版编写 · 排序与双指针对照
class SolutionV2:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        pairs = sorted((value, i) for i, value in enumerate(nums))
        lo, hi = 0, len(pairs) - 1
        while lo < hi:
            total = pairs[lo][0] + pairs[hi][0]
            if total == target:
                return [pairs[lo][1], pairs[hi][1]]
            # 最小值配最大值仍太小时，最小值可以整体排除；太大时同理。
            if total < target:
                lo += 1
            else:
                hi -= 1
        raise ValueError("No pair")

# 解法 3 · 枚举下标对
# 依次固定左下标，只检查更靠右的位置，每个无序下标对仅出现一次。
# 时间 O(n²)，空间 O(1)。
# 参考 https://leetcode.cn/problems/two-sum/solution/liang-shu-zhi-he-by-leetcode-solution/
class SolutionV3:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        for i, left in enumerate(nums):
            for j in range(i + 1, len(nums)):
                if left + nums[j] == target:  # i < j 保证两个下标不同。
                    return [i, j]
        raise ValueError("No pair")

Solution = SolutionV1
