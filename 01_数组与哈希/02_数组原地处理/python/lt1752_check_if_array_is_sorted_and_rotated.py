# LeetCode 1752 · 检查数组是否经排序和轮转得到 / Check if Array Is Sorted and Rotated · Easy
# 配套笔记  ../LT_1752_数组与哈希_检查数组是否经排序和轮转得到.md
# 环形数组最多允许一次下降。
# 手算样例 1（参数列表 → 参考结果）  [[3,4,5,1,2]] → true
# 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
# 01_数组与哈希 / 02_数组原地处理 · 全局 #313
# https://leetcode.cn/problems/check-if-array-is-sorted-and-rotated/
# 一次遍历、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1752.Check%20if%20Array%20Is%20Sorted%20and%20Rotated/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-if-array-is-sorted-and-rotated.md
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
# 非降序数组至多轮转一次。环上下降点（ $nums[i-1]>nums[i]$，下标模 $n$）至多一个。 一次遍历统计这样的下降，个数不超过 $1$ 则合法。 要满足题目要求，那么数组 $nums$ 中最多只能存在一个元素，其值大于下一个元素，即 $nums[i] \gt nums[i + 1]$。如果存在多个这样的元素，那么数组 $nums$ 无法通过轮转得到。 注意，数组 $nums$ 最后一个元素的下一个元素是数组 $nums$ 的第一个元素。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1752.Check%20if%20Array%20Is%20Sorted%20and%20Rotated/README.md
class SolutionV1:
    def check(self, nums: list[int]) -> bool:
        return sum(nums[i - 1] > x for i, x in enumerate(nums)) <= 1

# 解法 2 · 枚举所有候选
# A sorted and rotated array can be thought of as taking a sorted array and moving some elements from the end to the beginning. For example, `[3,4,5,1,2]` is `[1,2,3,4,5]` rotated. We can verify this by sorting the array and checking if our original array matches some rotation of the sorted version.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-if-array-is-sorted-and-rotated.md
class SolutionV2:
    def check(self, nums: List[int]) -> bool:
        sortedNums = sorted(nums)
        arr = []

        for i in range(len(nums)):
            arr.insert(0, sortedNums.pop())
            if nums == arr + sortedNums:
                return True

        return False

Solution = SolutionV1
