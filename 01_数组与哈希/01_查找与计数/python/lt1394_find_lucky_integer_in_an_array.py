# LeetCode 1394 · 找出数组中的幸运数 / Find Lucky Integer in an Array · Easy
# 配套笔记  ../LT_1394_数组与哈希_找出数组中的幸运数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,2,3,4]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #940
# https://leetcode.cn/problems/find-lucky-integer-in-an-array/
# 计数、排序、Negative Marking
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1394.Find%20Lucky%20Integer%20in%20an%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-lucky-integer-in-an-array.md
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

# 解法 1 · 计数
# 幸运数是出现次数等于自身的值，求最大者。计数后遍历键值对，留下 $x=v$ 的最大 $x$，没有则 $-1$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1394.Find%20Lucky%20Integer%20in%20an%20Array/README.md
class SolutionV1:
    def findLucky(self, arr: list[int]) -> int:
        # 样例 1 中的一步  arr=[2,2,3,4] → cnt={2:2,3:1,4:1}。
        cnt = Counter(arr)
        return max((x for x, v in cnt.items() if x == v), default=-1)

# 解法 2 · 排序
# After sorting, identical numbers are grouped together. By traversing from right to left, we can count consecutive occurrences of each number. The first lucky integer we find (scanning from largest to smallest) is guaranteed to be the largest.
# 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-lucky-integer-in-an-array.md
class SolutionV2:
    def findLucky(self, arr: List[int]) -> int:
        # 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        arr.sort()
        streak = 0
        for i in range(len(arr) - 1, -1, -1):
            streak += 1
            if i == 0 or (arr[i] != arr[i - 1]):
                if arr[i] == streak:
                    return arr[i]
                streak = 0
        return -1

# 解法 3 · Negative Marking
# If we can modify the input array, we can use it as a frequency counter without extra space. For a number `num`, we use index `num - 1` to store its frequency by making that position negative and decrementing it. After processing, a position `i` with value `-x` means the number `i + 1` appeared `x` times.
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-lucky-integer-in-an-array.md
class SolutionV3:
    def findLucky(self, arr: List[int]) -> int:
        n = len(arr)
        for i in range(n):
            prev, num = i, arr[i]
            while 0 < num <= n:
                nxt = arr[num - 1]
                arr[num - 1] = min(0, arr[num - 1]) - 1
                if num - 1 <= i or num - 1 == prev:
                    break
                prev = num - 1
                num = nxt

        for i in range(n - 1, -1, -1):
            if -arr[i] == i + 1:
                return i + 1

        return -1

Solution = SolutionV1
