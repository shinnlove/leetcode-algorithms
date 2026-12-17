# LeetCode 35 · 搜索插入位置 / Search Insert Position · Easy
# 配套笔记  ../LT_0035_二分查找_搜索插入位置.md
# 查找第一个大于等于目标的位置。
# 手算样例 1（参数列表 → 参考结果）  [[1,3,5,6],5] → 2
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #86
# https://leetcode.cn/problems/search-insert-position/
# 二分查找、二分查找（内置函数）、Linear Search
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0035.Search%20Insert%20Position/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-insert-position.md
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
# 从左扫描到第一个不小于 $target$ 的位置，时间复杂度为 $O(n)$。在 $n ≤ 10^4$ 的数据范围下可以接受，但数组已升序且无重复，线性遍历没有利用有序性。 插入位置恰好是第一个不小于 $target$ 的下标，即有序数组上的下界。为此维护半开区间 $[l, r)$：若 $nums[mid] ≥ target$，则答案位于左半（含 $mid$）；否则位于 $mid$ 右侧。收缩至 $l = r$ 时， $l$ 即为插入点。 由于 $nums$ 数组已经有序，因此我们可以使用二分查找的方法找到目标值 $target$ 的插入位置。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0035.Search%20Insert%20Position/README.md
class SolutionV1:
    def searchInsert(self, nums: list[int], target: int) -> int:
        l, r = 0, len(nums)
        while l < r:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (l + r) >> 1
            if nums[mid] >= target:
                # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid
            else:
                # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = mid + 1
        return l

# 解法 2 · 二分查找（内置函数）
# 方法一已经达到 $O(log n)$，仍需手写二分循环。各语言标准库均提供下界查找：Python 的 `bisect_left`、C++ 的 `lower_bound`、Java 的 `Arrays.binarySearch`（未找到时返回 $-i-1$）。语义与方法一相同，直接调用即可。 我们也可以直接使用内置函数进行二分查找。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0035.Search%20Insert%20Position/README.md
class SolutionV2:
    def searchInsert(self, nums: list[int], target: int) -> int:
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(nums, target)

# 解法 3 · 线性扫描
# We scan the array from left to right looking for the first element that is greater than or equal to the target. If we find such an element, that index is where the target either exists or should be inserted. If no element qualifies, the target belongs at the end.
# 时间: O(n) 空间: O(1) extra space.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-insert-position.md
class SolutionV3:
    def searchInsert(self, nums: List[int], target: int) -> int:
        for i in range(len(nums)):
            # 边界自测  令 nums[i] 恰好等于 target，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if nums[i] >= target:
                return i
        return len(nums)

Solution = SolutionV1
