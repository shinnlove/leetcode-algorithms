# LeetCode 287 · 寻找重复数 / Find the Duplicate Number · Medium
# 配套笔记  ../LT_0287_双指针_寻找重复数.md
# 数组值映射成下一下标，迁移环入口算法。
# 手算样例 1（参数列表 → 参考结果）  [[1,3,4,2,2]] → 2
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #109
# https://leetcode.cn/problems/find-the-duplicate-number/
# 二分查找、排序、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0287.Find%20the%20Duplicate%20Number/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-duplicate-integer.md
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

# 解法 1 · 二分查找
# 不能改数组且只用常数空间，排序或哈希都不符合。抽屉原理： $[1,x]$ 中若出现次数大于 $x$，则重复值落在该段。 对值域二分，统计 $≤ mid$ 的个数，大于 $mid$ 则答案在左侧，否则在右侧。 我们可以发现，如果 $[1,..x]$ 中的数字个数大于 $x$，那么重复的数字一定在 $[1,..x]$ 中，否则重复的数字一定在 $[x+1,..n]$ 中。 因此，我们可以二分枚举 $x$，每次判断 $[1,..x]$ 中的数字个数是否大于 $x$，从而确定重复的数字在哪个区间中，进而缩小区间范围，直到找到重复的数字。
# 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0287.Find%20the%20Duplicate%20Number/README.md
class SolutionV1:
    def findDuplicate(self, nums: list[int]) -> int:
        def f(x: int) -> bool:
            return sum(v <= x for v in nums) > x

        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(len(nums)), True, key=f)

# 解法 2 · 排序
# If we sort the array, any duplicate numbers will appear next to each other. So after sorting, we just scan once and check if any two consecutive elements are equal. The first equal pair we find is the duplicate.
# 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-duplicate-integer.md
class SolutionV2:
    def findDuplicate(self, nums: List[int]) -> int:
        # 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        for i in range(len(nums) - 1):
            if nums[i] == nums[i + 1]:
                return nums[i]
        return -1

# 解法 3 · 哈希集合
# We can detect duplicates by remembering which numbers we have already seen. As we scan the array, each new number is checked: - If it's not in the set, we add it. - If it is already in the set, that number must be the duplicate. A set gives constant-time lookup, so this approach is simple and efficient.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-duplicate-integer.md
class SolutionV3:
    def findDuplicate(self, nums: List[int]) -> int:
        seen = set()
        for num in nums:
            if num in seen:
                return num
            seen.add(num)
        return -1

Solution = SolutionV1
