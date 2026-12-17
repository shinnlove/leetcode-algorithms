# LeetCode 350 · 两个数组的交集 II / Intersection of Two Arrays II · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #455
# https://leetcode.cn/problems/intersection-of-two-arrays-ii/
# 哈希表、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0350.Intersection%20of%20Two%20Arrays%20II/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/intersection-of-two-arrays-ii.cpp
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
# 交集须保留出现次数，取两边的较小频次。相对 349，不能去重到一次。 统计 $nums1$ 的频次，扫 $nums2$：尚有余额则写入答案并减一。输出长度等于各值 $min$ 次数之和。 我们可以用一个哈希表 $cnt$ 统计数组 $nums1$ 中每个元素出现的次数，然后遍历数组 $nums2$，如果元素 $x$ 在 $cnt$ 中，并且 $x$ 的出现次数大于 $0$，那么将 $x$ 加入答案，然后将 $x$ 的出现次数减一。 遍历结束后，返回答案数组即可。
# 时间复杂度 O(m + n)，空间复杂度 O(m)。其中 m 和 n 分别是数组 nums1 和 nums2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0350.Intersection%20of%20Two%20Arrays%20II/README.md
class SolutionV1:
    def intersect(self, nums1: list[int], nums2: list[int]) -> list[int]:
        cnt = Counter(nums1)
        ans = []
        for x in nums2:
            if cnt[x]:
                ans.append(x)
                cnt[x] -= 1
        return ans

# 解法 2 · 排序
# 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(m + n)，空间 O(min(m, n))
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/intersection-of-two-arrays-ii.cpp
import collections
class SolutionV2(object):
    def intersect(self, nums1, nums2):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :rtype: List[int]
        """
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums1.sort(), nums2.sort()  # Make sure it is sorted, doesn't count in time.

        res = []

        it1, it2 = 0, 0
        while it1 < len(nums1) and it2 < len(nums2):
            if nums1[it1] < nums2[it2]:
                it1 += 1
            elif nums1[it1] > nums2[it2]:
                it2 += 1
            else:
                res += nums1[it1],
                it1 += 1
                it2 += 1

        return res


# If the given array is not sorted, and the memory is limited.

Solution = SolutionV1



# 解法 3 · 二分查找、排序、双指针
# 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
# 时间 O(m + n)，空间 O(min(m, n))
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/intersection-of-two-arrays-ii.cpp
import collections
class SolutionV3(object):
    def intersect(self, nums1, nums2):
        """
        :type nums1: List[int]
        :type nums2: List[int]
        :rtype: List[int]
        """
        if len(nums1) > len(nums2):
            return self.intersect(nums2, nums1)

        def binary_search(compare, nums, left, right, target):
            while left < right:
                mid = left + (right - left) // 2
                if compare(nums[mid], target):
                    right = mid
                else:
                    left = mid + 1
            return left

        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums1.sort(), nums2.sort()  # Make sure it is sorted, doesn't count in time.

        res = []
        left = 0
        for i in nums1:
            left = binary_search(lambda x, y: x >= y, nums2, left, len(nums2), i)
            if left != len(nums2) and nums2[left] == i:
                res += i,
                left += 1

        return res


# If the given array is already sorted, and the memory is limited or m ~ n.
