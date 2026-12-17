# LeetCode 1439 · 有序矩阵中的第 k 个最小数组和 / Find the Kth Smallest Sum of a Matrix With Sorted Rows · Hard
# 配套笔记  ../LT_1439_二分查找_有序矩阵中的第_k_个最小数组和.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,3,11],[2,4,6]],5] → 7
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1325
# https://leetcode.cn/problems/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows/
# 逐行遍历 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1439.Find%20the%20Kth%20Smallest%20Sum%20of%20a%20Matrix%20With%20Sorted%20Rows/README.md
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

# 解法 1 · 逐行遍历 + 排序
# 每行选一个数求和， $n^m$ 种组合而 $k≤ 200$。只需保留前 $k$ 小的部分和。行已有序，与下一行相加时只需用到该行前 $k$ 个元素。 设 $pre$ 为已处理行的前 $k$ 小和，与当前行做笛卡尔加后排序截断前 $k$ 项。处理完所有行后 $pre[k-1]$ 即为答案。
# 时间复杂度 O(mnk log (nk))，空间复杂度 O(nk)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1439.Find%20the%20Kth%20Smallest%20Sum%20of%20a%20Matrix%20With%20Sorted%20Rows/README.md
class SolutionV1:
    def kthSmallest(self, mat: list[list[int]], k: int) -> int:
        pre = [0]
        for cur in mat:
            pre = sorted(a + b for a in pre for b in cur[:k])[:k]
        return pre[-1]

Solution = SolutionV1



# 解法 2 · 堆
# 时间 O(m * klogk)，空间 O(k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows.cpp
# Time:  O(m * klogk)
# Space: O(k)

import heapq


class SolutionV2(object):
    def kthSmallest(self, mat, k):
        """
        :type mat: List[List[int]]
        :type k: int
        :rtype: int
        """
        def kSmallestPairs(nums1, nums2, k):
            result, min_heap = [], []
            for c in range(min(len(nums1), k)):
                heapq.heappush(min_heap, (nums1[c]+nums2[0], 0))
                c += 1
            while len(result) != k and min_heap:
                total, c = heapq.heappop(min_heap)
                result.append(total)
                if c+1 == len(nums2):
                    continue
                heapq.heappush(min_heap, (total-nums2[c]+nums2[c+1], c+1))
            return result

        result = mat[0]
        for r in range(1, len(mat)):
            result = kSmallestPairs(result, mat[r], k)
        return result[k-1]



# 解法 3 · 堆、二分查找
# 时间 O((k + m) * log(m * MAX_NUM)) ~ O(k * m * log(m * MAX_NUM))，空间 O(m)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows.cpp
import heapq
class SolutionV3(object):
    def kthSmallest(self, mat, k):
        """
        :type mat: List[List[int]]
        :type k: int
        :rtype: int
        """        
        def countArraysHaveSumLessOrEqual(mat, k, r, target):  # Time: O(k + m) ~ O(k * m)
            if target < 0:
                return 0
            if r == len(mat):
                return 1
            result = 0
            for c in range(len(mat[0])):
                cnt = countArraysHaveSumLessOrEqual(mat, k-result, r+1, target-mat[r][c])
                if not cnt:
                    break
                result += cnt
                if result > k:
                    break
            return result
        
        max_num = max(x for row in mat for x in row)
        left, right = len(mat), len(mat)*max_num
        while left <= right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = left + (right-left)//2
            cnt = countArraysHaveSumLessOrEqual(mat, k, 0, mid)
            if cnt >= k:
                right = mid-1
            else:
                # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid+1
        return left

