# LeetCode 3767 · 选择 K 个任务的最大总分数 / Maximize Points After Choosing K Tasks · Medium
# 15_贪心 / 01_局部选择与证明 · 全局 #1725
# https://leetcode.cn/problems/maximize-points-after-choosing-k-tasks/
# 贪心 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3767.Maximize%20Points%20After%20Choosing%20K%20Tasks/README.md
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

# 解法 1 · 贪心 + 排序
# 至少 $k$ 个任务必须用技巧 $1$，其余可任选。先全部记到技巧 $2$，再按 $technique1-technique2$ 从大到小强制换成技巧 $1$ 共 $k$ 个，之后差额仍为正的也换过去。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是任务的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3767.Maximize%20Points%20After%20Choosing%20K%20Tasks/README.md
class SolutionV1:
    def maxPoints(self, technique1: list[int], technique2: list[int], k: int) -> int:
        n = len(technique1)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        idx = sorted(range(n), key=lambda i: -(technique1[i] - technique2[i]))
        ans = sum(technique2)
        for i in idx[:k]:
            ans -= technique2[i]
            ans += technique1[i]
        for i in idx[k:]:
            if technique1[i] >= technique2[i]:
                ans -= technique2[i]
                ans += technique1[i]
        return ans

Solution = SolutionV1



# 解法 2 · 快速选择, 贪心
# 完整实现位于本题的 Python 文件。返回处 `return sum(technique1[idxs[i]] if i < k else max(technique1[idxs[i]], technique2[idxs[i]]) for i in range(len(technique1)))` 给出了这一版最终取值的位置。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-points-after-choosing-k-tasks.cpp
# Time:  O(n)
# Space: O(n)

import random


# quick select, greedy
class SolutionV2(object):
    def maxPoints(self, technique1, technique2, k):
        """
        :type technique1: List[int]
        :type technique2: List[int]
        :type k: int
        :rtype: int
        """
        def nth_element(nums, n, left=0, compare=lambda a, b: a < b):
            def tri_partition(nums, left, right, target, compare):
                mid = left
                while mid <= right:
                    if nums[mid] == target:
                        mid += 1
                    elif compare(nums[mid], target):
                        nums[left], nums[mid] = nums[mid], nums[left]
                        left += 1
                        mid += 1
                    else:
                        nums[mid], nums[right] = nums[right], nums[mid]
                        right -= 1
                return left, right
            
            right = len(nums)-1
            while left <= right:
                pivot_idx = random.randint(left, right)
                pivot_left, pivot_right = tri_partition(nums, left, right, nums[pivot_idx], compare)
                if pivot_left <= n <= pivot_right:
                    return
                elif pivot_left > n:
                    right = pivot_left-1
                else:  # pivot_right < n.
                    left = pivot_right+1

        idxs = list(range(len(technique1)))
        if k != len(technique1):
            nth_element(idxs, k-1, compare=lambda a, b: technique1[a]-technique2[a] > technique1[b]-technique2[b])
        return sum(technique1[idxs[i]] if i < k else max(technique1[idxs[i]], technique2[idxs[i]]) for i in range(len(technique1)))


