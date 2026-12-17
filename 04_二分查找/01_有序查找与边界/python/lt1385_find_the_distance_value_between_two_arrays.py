# LeetCode 1385 · 两个数组间的距离值 / Find the Distance Value Between Two Arrays · Easy
# 配套笔记  ../LT_1385_二分查找_两个数组间的距离值.md
# 手算样例 1（参数列表 → 参考结果）  [[4,5,8],[10,9,1,8],2] → 2
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1996
# https://leetcode.cn/problems/find-the-distance-value-between-two-arrays/
# 排序 + 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1385.Find%20the%20Distance%20Value%20Between%20Two%20Arrays/README.md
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

# 解法 1 · 排序 + 二分查找
# 统计 $arr1$ 中与 $arr2$ 所有元素距离都大于 $d$ 的个数。双重扫描为 $O(mn)$。对 $arr2$ 排序后，每个 $x$ 只需看是否存在落在 $[x-d,x+d]$ 内的值：二分第一个 $≥ x-d$ 的位置，若越界或该值已大于 $x+d$，则 $x$ 合法。
# 时间复杂度 O((m + n) log n)，空间复杂度 O(log n)。其中 m 和 n 分别是数组 arr1 和 arr2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1385.Find%20the%20Distance%20Value%20Between%20Two%20Arrays/README.md
class SolutionV1:
    def findTheDistanceValue(self, arr1: list[int], arr2: list[int], d: int) -> int:
        # 1. 先使 arr2 有序，后面的二分才能根据中点判断整侧元素。
        arr2.sort()
        ans = 0
        for x in arr1:
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            # 2. 样例 1 中的一步  arr2=[1,8,9,10], x=4, d=2 → i=1。
            i = bisect_left(arr2, x - d)
            ans += i == len(arr2) or arr2[i] > x + d
        return ans

Solution = SolutionV1



# 解法 2 · 排序
# 时间 O(nlogn + mlogm)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-distance-value-between-two-arrays.cpp
import bisect
class SolutionV2(object):
    def findTheDistanceValue(self, arr1, arr2, d):
        """
        :type arr1: List[int]
        :type arr2: List[int]
        :type d: int
        :rtype: int
        """
        # 先使 arr1 有序，后面的二分才能根据中点判断整侧元素。
        arr1.sort(), arr2.sort()
        result, i, j = 0, 0, 0
        while i < len(arr1) and j < len(arr2):
            if arr1[i]-arr2[j] > d:
                j += 1
                continue
            result += arr2[j]-arr1[i] > d
            i += 1
        return result+len(arr1)-i
