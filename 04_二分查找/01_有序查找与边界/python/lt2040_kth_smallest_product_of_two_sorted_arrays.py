# LeetCode 2040 · 两个有序数组的第 K 小乘积 / Kth Smallest Product of Two Sorted Arrays · Hard
# 配套笔记  ../LT_2040_二分查找_两个有序数组的第_K_小乘积.md
# 手算样例 1（参数列表 → 参考结果）  [[2,5],[3,4],2] → 8
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1445
# https://leetcode.cn/problems/kth-smallest-product-of-two-sorted-arrays/
# 二分查找、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2040.Kth%20Smallest%20Product%20of%20Two%20Sorted%20Arrays/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-product-of-two-sorted-arrays.md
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
# 两数组有序，乘积共可达 $2.5 × 10^9$ 个，不能物化。第 $k$ 小对阈值单调：乘积 $≤ p$ 的个数随 $p$ 不减。 在 $[-M,M]$ 上二分 $p$，计数时对 $nums1$ 的每个 $x$ 分类：正数则 $nums2[i] ≤ p/x$，负数则不等式反向，零则视 $p$ 是否非负。有序保证可用二分完成计数。 `bisect_left` 找到最小使计数 $≥ k$ 的 $p$。
# 时间复杂度 O(m log n log M)。其中 m 和 n 分别为 nums1 和 nums2 的长度，而 M 为 nums1 和 nums2 中的最大值的绝对值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2040.Kth%20Smallest%20Product%20of%20Two%20Sorted%20Arrays/README.md
class SolutionV1:
    def kthSmallestProduct(self, nums1: list[int], nums2: list[int], k: int) -> int:
        def count(p: int) -> int:
            cnt = 0
            n = len(nums2)
            for x in nums1:
                if x > 0:
                    # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                    cnt += bisect_right(nums2, p / x)
                elif x < 0:
                    # 1. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
                    cnt += n - bisect_left(nums2, p / x)
                else:
                    cnt += n * int(p >= 0)
            return cnt

        # 2. 样例 1 中的一步  nums1[0]=2, nums1[-1]=5, nums2[0]=3 → mx=20。
        mx = max(abs(nums1[0]), abs(nums1[-1])) * max(abs(nums2[0]), abs(nums2[-1]))
        return bisect_left(range(-mx, mx + 1), k, key=count) - mx

# 解法 2 · 枚举所有候选
# The most direct approach computes all possible products by multiplying each element in the first array with each element in the second. After generating all products, we sort them and return the k-th smallest. While simple, this requires `O(m * n)` space and time for generation, plus `O(m * n * log(m * n))` for sorting, making it impractical for large inputs.
# 时间: O(m * n) 空间: O(m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-product-of-two-sorted-arrays.md
class SolutionV2:
    def kthSmallestProduct(self, nums1: List[int], nums2: List[int], k: int) -> int:
        prod = []

        for i in range(len(nums1)):
            for j in range(len(nums2)):
                prod.append(nums1[i] * nums2[j])

        # 先使 prod 有序，后面的二分才能根据中点判断整侧元素。
        prod.sort()
        return prod[k - 1]

Solution = SolutionV1



# 解法 3 · 二分查找 + 双指针
# We can optimize the counting step using two pointers instead of binary search for each element. By separating negative and non-negative numbers in both arrays, we handle four cases: negative times negative (positive result), positive times positive, negative times positive, and positive times negative. For each case, two pointers can efficiently count products less than or equal to the target by exploiting monotonicity.
# 时间: O((m + n) log N) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-product-of-two-sorted-arrays.md
class SolutionV3:
    def kthSmallestProduct(self, nums1: List[int], nums2: List[int], k: int) -> int:
        n1, n2 = len(nums1), len(nums2)
        pos1 = 0 # first non-negative in nums1
        while pos1 < n1 and nums1[pos1] < 0:
            pos1 += 1

        pos2 = 0 # first non-negative in nums2
        while pos2 < n2 and nums2[pos2] < 0:
            pos2 += 1

        def count(prod):
            cnt = 0

            # negative * negative -> positive
            i, j = 0, pos2 - 1
            while i < pos1 and j >= 0:
                if nums1[i] * nums2[j] > prod:
                    i += 1
                else:
                    # 1. 本轮对 cnt 的贡献是 (pos1 - i)。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += (pos1 - i)
                    j -= 1

            # positive * positive -> positive
            i, j = pos1, n2 - 1
            while i < n1 and j >= pos2:
                if nums1[i] * nums2[j] > prod:
                    j -= 1
                else:
                    # 2. 本轮对 cnt 的贡献是 (j - pos2 + 1)。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += (j - pos2 + 1)
                    i += 1

            # negative * positive -> negative
            i, j = 0, pos2
            while i < pos1 and j < n2:
                if nums1[i] * nums2[j] > prod:
                    j += 1
                else:
                    # 3. 本轮对 cnt 的贡献是 (n2 - j)。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += (n2 - j)
                    i += 1

            # positive * negative → negative
            i, j = pos1, 0
            while i < n1 and j < pos2:
                if nums1[i] * nums2[j] > prod:
                    i += 1
                else:
                    cnt += (n1 - i)
                    j += 1

            return cnt

        left, right = -10**10, 10**10
        while left <= right:
            mid = (left + right) // 2
            if count(mid) < k:
                left = mid + 1
            else:
                right = mid - 1

        return left
