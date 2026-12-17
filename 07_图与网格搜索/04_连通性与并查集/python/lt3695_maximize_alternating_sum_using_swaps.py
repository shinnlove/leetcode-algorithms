# LeetCode 3695 · 交换元素后的最大交替和 / Maximize Alternating Sum Using Swaps · Hard
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1994
# https://leetcode.cn/problems/maximize-alternating-sum-using-swaps/
# 连通分量内分配正负位置
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-alternating-sum-using-swaps.cpp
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

# 解法 1 · 连通分量内分配正负位置
# 交换图的每个连通分量能实现任意排列。偶数下标拿本分量中最大的相应数量，剩余值落在负号上。Java 排序，Python/C++ 使用选择划分。
# Java 时间 O(n log n + m)，空间 O(n+m)。Python/C++ 使用线性期望时间划分，期望 O(n+m)，空间 O(n+m)。
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-alternating-sum-using-swaps.cpp
# Time:  O(n + s)
# Space: O(n + s)

import random


# bfs, flood fill, quick select
class SolutionV1(object):
    def maxAlternatingSum(self, nums, swaps):
        """
        :type nums: List[int]
        :type swaps: List[List[int]]
        :rtype: int
        """
        def nth_element(nums, n, compare=lambda a, b: a < b):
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

            left, right = 0, len(nums)-1
            while left <= right:
                pivot_idx = random.randint(left, right)
                pivot_left, pivot_right = tri_partition(nums, left, right, nums[pivot_idx], compare)
                if pivot_left <= n <= pivot_right:
                    return
                elif pivot_left > n:
                    right = pivot_left-1
                else:  # pivot_right < n.
                    left = pivot_right+1

        def bfs(u):
            q = []
            if lookup[u]:
                return q
            lookup[u] = True
            q.append(u)
            for u in q:
                for v in adj[u]:
                    if lookup[v]:
                        continue
                    lookup[v] = True
                    q.append(v)
            return q
    
        adj = [[] for _ in range(len(nums))]
        for i, j in swaps:
            adj[i].append(j)
            adj[j].append(i)
        lookup = [False]*len(adj)
        result = sum(nums)
        for u in range(len(nums)):
            g = bfs(u)
            if not g:
                continue
            l = sum(i%2 for i in g)
            arr = [nums[i] for i in g]
            nth_element(arr, l)
            result -= 2*sum(arr[i] for i in range(l))
        return result

Solution = SolutionV1
