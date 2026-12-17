# LeetCode 1287 · 有序数组中出现次数超过25%的元素 / Element Appearing More Than 25% In Sorted Array · Easy
# 配套笔记  ../LT_1287_数组与哈希_有序数组中出现次数超过25%的元素.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,2,6,6,6,6,7,10]] → 6
# 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
# 01_数组与哈希 / 02_数组原地处理 · 全局 #761
# https://leetcode.cn/problems/element-appearing-more-than-25-in-sorted-array/
# 遍历、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1287.Element%20Appearing%20More%20Than%2025%25%20In%20Sorted%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1287.%20Element%20Appearing%20More%20Than%2025%25%20In%20Sorted%20Array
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

# 解法 1 · 遍历
# 有序数组中必有元素出现超过 $25\%$，即跨度至少 $⌊ n/4 ⌋$。若 $arr[i]=arr[i+⌊ n/4 ⌋]$，该值已覆盖足够长度。从左扫描第一次命中即可，利用有序把计数变成下标比较。 我们从头开始遍历数组 $arr$，对于每个元素 $arr[i]$，我们检查 $arr[i]$ 是否等于 $arr[i + ≤ft⌊ \frac{n}{4} \right⌋]$，其中 $n$ 是数组的长度。如果等于，那么 $arr[i]$ 就是我们要找的元素，直接返回即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1287.Element%20Appearing%20More%20Than%2025%25%20In%20Sorted%20Array/README.md
class SolutionV1:
    def findSpecialInteger(self, arr: list[int]) -> int:
        n = len(arr)
        for i, x in enumerate(arr):
            if x == arr[(i + (n >> 2))]:
                return x

# 解法 2 · 逐项维护状态
# 时间 ，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1287.%20Element%20Appearing%20More%20Than%2025%25%20In%20Sorted%20Array
class SolutionV2:
  def findSpecialInteger(self, arr: list[int]) -> int:
    n = len(arr)
    quarter = n // 4

    for i in range(n - quarter):
      if arr[i] == arr[i + quarter]:
        return arr[i]

Solution = SolutionV1



# 解法 3 · 二分查找
# 时间 O(logn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/element-appearing-more-than-25-in-sorted-array.cpp
# Time:  O(logn)
# Space: O(1)

import bisect


class SolutionV3(object):
    def findSpecialInteger(self, arr):
        """
        :type arr: List[int]
        :rtype: int
        """
        for x in [arr[len(arr)//4], arr[len(arr)//2], arr[len(arr)*3//4]]:
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            if (bisect.bisect_right(arr, x) - bisect.bisect_left(arr, x)) * 4 > len(arr):
                return x
        return -1
