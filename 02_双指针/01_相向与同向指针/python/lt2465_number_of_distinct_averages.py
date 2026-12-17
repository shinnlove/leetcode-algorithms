# LeetCode 2465 · 不同的平均值数目 / Number of Distinct Averages · Easy
# 02_双指针 / 01_相向与同向指针 · 全局 #1181
# https://leetcode.cn/problems/number-of-distinct-averages/
# 排序、题解实现、排序, 双指针, 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2465.Number%20of%20Distinct%20Averages/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-distinct-averages.cpp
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

# 解法 1 · 排序
# 每次取当前最小与最大，平均值种类数即不同的 $(min+max)$ 个数（差 $2$ 倍只是常数）。 $n ≤ 100$，排序后首尾配对，用集合去重。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2465.Number%20of%20Distinct%20Averages/README.md
class SolutionV1:
    def distinctAverages(self, nums: list[int]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        return len(set(nums[i] + nums[-i - 1] for i in range(len(nums) >> 1)))

# 解法 2 · 排序与哈希计数
# 方法一用集合长度。改为哈希计数，第一次出现某和时答案加一，种类数相同。
# 排序 O(n log n)，对称两端构造 n/2 个和，去重期望 O(n) 时间与 O(n) 空间。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2465.Number%20of%20Distinct%20Averages/README.md
class SolutionV2:
    def distinctAverages(self, nums: list[int]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        ans = 0
        cnt = Counter()
        for i in range(len(nums) >> 1):
            x = nums[i] + nums[-i - 1]
            cnt[x] += 1
            if cnt[x] == 1:
                ans += 1
        return ans

# 解法 3 · 排序, 双指针, 哈希表
# 更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-distinct-averages.cpp
# Time:  O(nlogn)
# Space: O(n)

# sort, two pointers, hash table
class SolutionV3(object):
    def distinctAverages(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        lookup = set()
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        left, right = 0, len(nums)-1
        while left < right:
            lookup.add(nums[left]+nums[right])
            left, right = left+1, right-1
        return len(lookup)

Solution = SolutionV1
