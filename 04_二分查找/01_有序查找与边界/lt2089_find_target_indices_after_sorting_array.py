# LeetCode 2089 · 找出数组排序后的目标下标 / Find Target Indices After Sorting Array · Easy
# 04_二分查找 / 01_有序查找与边界 · 全局 #620
# https://leetcode.cn/problems/find-target-indices-after-sorting-array/
# 排序、计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2089.Find%20Target%20Indices%20After%20Sorting%20Array/README.md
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
# $n ≤ 100$，排序后收集等于 $target$ 的下标。下标已按升序产生。 若需线性时间，也可数更小值个数与相等个数，再生成区间；当前实现直接排序。 将数组 `nums` 排序后，遍历数组，找出所有等于 $target$ 的元素的下标，将其加入结果数组中。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2089.Find%20Target%20Indices%20After%20Sorting%20Array/README.md
class SolutionV1:
    def targetIndices(self, nums: list[int], target: int) -> list[int]:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        return [i for i, v in enumerate(nums) if v == target]

# 解法 2 · 计数
# 方法一为了得到下标，先对整个数组做比较排序，时间停在 $O(n log n)$。返回的下标只由 $target$ 在有序序列中的位置决定，其它元素彼此的先后并不影响答案。 严格小于 $target$ 的个数就是这段连续下标的起点，等于 $target$ 的个数就是区间长度。这两个量在原数组上各计一次即可，不必再比较元素的相对次序，因此用一次扫描代替排序。 等于 $target$ 的元素在非递减排序后占据一段连续下标。这段下标的起点等于数组中严格小于 $target$ 的元素个数，长度等于等于 $target$ 的元素个数。 遍历一次 $nums$，分别用 $less$、 $equal$ 统计这两类元素。答案就是区间 $[less, less + equal)$ 中的全部整数。 $equal = 0$ 时区间为空。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2089.Find%20Target%20Indices%20After%20Sorting%20Array/README.md
class SolutionV2:
    def targetIndices(self, nums: list[int], target: int) -> list[int]:
        less = equal = 0
        for x in nums:
            if x < target:
                less += 1
            elif x == target:
                equal += 1
        return list(range(less, less + equal))

Solution = SolutionV1
