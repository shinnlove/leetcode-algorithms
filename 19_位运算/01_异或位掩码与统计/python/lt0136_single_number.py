# LeetCode 136 · 只出现一次的数字 / Single Number · Easy
# 配套笔记  ../LT_0136_位运算_只出现一次的数字.md
# 手算样例 1（参数列表 → 参考结果）  [[2,2,1]] → 1
# 自测  同一个数异或两次抵消，0 与任何数异或都不改变它，因此只出现一次的数会保留下来。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #49
# https://leetcode.cn/problems/single-number/
# 位运算、哈希集合、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0136.Single%20Number/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-number.md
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

# 解法 1 · 位运算
# 其余数出现两次、一个出现一次，要求线性时间、常数空间。哈希计数空间是 $O(n)$。异或满足 $x\oplus x=0$、 $x\oplus 0=x$ 且可交换，全部异或后成对的数消掉，剩下即只出现一次的那个。 异或运算的性质： - 任何数和 $0$ 做异或运算，结果仍然是原来的数，即 $x \oplus 0 = x$； - 任何数和其自身做异或运算，结果是 $0$，即 $x \oplus x = 0$； 我们对该数组所有元素进行异或运算，结果就是那个只出现一次的数字。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0136.Single%20Number/README.md
class SolutionV1:
    def singleNumber(self, nums: list[int]) -> int:
        return reduce(xor, nums)

# 解法 2 · 哈希集合
# We are given an array where every number appears exactly twice except one, and we need to find that single number. A convenient way to solve this is by using a hash set to track numbers as we iterate: - when we see a number for the first time, we add it to the set - when we see the same number again, we remove it from the set Because: - duplicates are added once and removed once - only the number that appears exactly once w…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-number.md
class SolutionV2:
    def singleNumber(self, nums: List[int]) -> int:
        seen = set()
        for num in nums:
            if num in seen:
                seen.remove(num)
            else:
                seen.add(num)
        return list(seen)[0]

# 解法 3 · 排序
# We are given an array where every element appears exactly twice except one, and we need to find that unique element. Sorting helps simplify the problem: - after sorting, duplicate numbers appear next to each other - the single number will be the only element that does not have an identical neighbor So we can scan the array in steps of two: - if `nums[i] == nums[i + 1]`, they form a valid pair → skip both - if they are not e…
# 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/single-number.md
class SolutionV3:
    def singleNumber(self, nums: List[int]) -> int:
        # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        i = 0
        while i < len(nums) - 1:
            if nums[i] == nums[i + 1]:
                i += 2
            else:
                return nums[i]
        return nums[i]

Solution = SolutionV1
