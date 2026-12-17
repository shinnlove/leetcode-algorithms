# LeetCode 41 · 缺失的第一个正数 / First Missing Positive · Hard
# 配套笔记  ../LT_0041_数组与哈希_缺失的第一个正数.md
# 把值 x 放到下标 x-1，限制在有效范围。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,0]] → 3
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #170
# https://leetcode.cn/problems/first-missing-positive/
# 原地交换、排序、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0041.First%20Missing%20Positive/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-missing-positive.md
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

# 解法 1 · 原地交换
# 题目要求 $O(n)$ 时间且只用常数额外空间。若用哈希集合记下出现过的数，再从 $1$ 起逐个查询缺失值，时间满足，但额外空间为 $O(n)$， $n ≤ 10^5$，无法满足空间约束。 真正需要记录的是 $[1, n]$ 中哪些值出现过：缺失的最小正整数一定落在 $[1, n+1]$，超出该范围的数可以忽略。数组下标本身即可充当这张出现表。 因此，当 $x \in [1, n]$ 时，将 $x$ 交换到下标 $x-1$。原地交换把原数组当作哈希，再线性扫描即可找到第一个空洞。 我们假设数组 $nums$ 长度为 $n$，那么最小的正整数一定在 $[1, .., n + 1]$ 之间。我们可以遍历数组，将数组中的每个数 $x$ 交换到它应该在的位置上，即 $x$ 应该在的位置为 $x - 1$。如果 $x$ 不在 $[1, n + 1]$ 之间，那么我们就不用管它。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0041.First%20Missing%20Positive/README.md
class SolutionV1:
    def firstMissingPositive(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[1,2,0] → n=3。
        n = len(nums)
        for i in range(n):
            while 1 <= nums[i] <= n and nums[i] != nums[nums[i] - 1]:
                j = nums[i] - 1
                nums[i], nums[j] = nums[j], nums[i]
        for i in range(n):
            if nums[i] != i + 1:
                return i + 1
        return n + 1

# 解法 2 · 排序
# If the array is sorted, finding the first missing positive becomes straightforward. We walk through the sorted array while tracking the smallest positive integer we're looking for. Whenever we see that number, we increment our target. The first target we don't find is the answer. We skip negative numbers and zeros since they don't affect our search. Duplicates are also handled naturally since we only increment when we find …
# 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-missing-positive.md
class SolutionV2:
    def firstMissingPositive(self, nums: list[int]) -> int:
        # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        missing = 1
        for num in nums:
            if num > 0 and missing == num:
                missing += 1
        return missing

# 解法 3 · 枚举所有候选
# The simplest way to find the first missing positive is to just check each positive integer one by one. We start with `1`, scan the entire array looking for it, and if we find it, move on to `2`, then `3`, and so on. The first number we can't find in the array is our answer. This works because we're guaranteed the answer exists somewhere between `1` and `n + 1` (where `n` is the array size). In the worst case, if the array c…
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-missing-positive.md
class SolutionV3:
    def firstMissingPositive(self, nums: List[int]) -> int:
        missing = 1
        while True:
            flag = True
            for num in nums:
                if missing == num:
                    flag = False
                    break

            if flag:
                return missing
            missing += 1

Solution = SolutionV1
