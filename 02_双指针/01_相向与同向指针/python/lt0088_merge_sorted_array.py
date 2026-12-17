# LeetCode 88 · 合并两个有序数组 / Merge Sorted Array · Easy
# 配套笔记  ../LT_0088_双指针_合并两个有序数组.md
# 从后往前合并，避免覆盖未读数据。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,0,0,0],3,[2,5,6],3] → [1,2,2,3,5,6]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #89
# https://leetcode.cn/problems/merge-sorted-array/
# 双指针、排序、Three Pointers With Extra Space
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0088.Merge%20Sorted%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-sorted-array.md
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

# 解法 1 · 双指针
# 另开数组、从前往后双指针合并再写回 $nums1$，结果正确。 $m + n ≤ 200$，时间没有压力，却要 $O(m + n)$ 额外空间，也不满足原地改写。 从前往后写会覆盖 $nums1$ 里尚未读出的数。空位却集中在尾部。因此可以从后往前：先放置当前较大者，不会踩到未处理元素。 用 $i$、 $j$ 分别扫两段有效末尾， $k$ 写合并后的末尾，直到 $nums2$ 耗尽即可。 我们注意到数组的有序性，可以使用双指针的方法，从后向前遍历两个数组，每次取两个数组中较大的一个放进合并后的数组的最后面。 具体地，我们用两个指针 $i$ 和 $j$ 分别指向两个数组的末尾，用一个指针 $k$ 指向合并后的数组的末尾。每次比较两个数组的末尾元素，将较大的元素放在合并后的数组的末尾，然后将指针向前移动一位，重复这个过程，直到两个数组的指针都指向了数组的开头。
# 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是两个数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0088.Merge%20Sorted%20Array/README.md
class SolutionV1:
    def merge(self, nums1: list[int], m: int, nums2: list[int], n: int) -> None:
        # 1. 样例 1 中的一步  m=3, n=3 → k=5。
        k = m + n - 1
        i, j = m - 1, n - 1
        # 2. 边界自测  令 j 恰好等于 0，仍会进入循环体。若改变比较符号，最小反例是什么？
        while j >= 0:
            if i >= 0 and nums1[i] > nums2[j]:
                nums1[k] = nums1[i]
                i -= 1
            else:
                nums1[k] = nums2[j]
                j -= 1
            k -= 1

# 解法 2 · 排序
# The simplest approach is to copy all elements from `nums2` into the empty slots at the end of `nums1`, then sort the entire array. Since `nums1` has enough space allocated for both arrays, we can place `nums2`'s elements starting at index `m`. After sorting, the merged result is in sorted order.
# 时间: O((m + n) log (m + n)) 空间: O(1) or O(m + n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-sorted-array.md
class SolutionV2:
    def merge(self, nums1: List[int], m: int, nums2: List[int], n: int) -> None:
        """
        Do not return anything, modify nums1 in-place instead.
        """
        nums1[m:] = nums2[:n]
        # 先把 nums1 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums1.sort()

# 解法 3 · Three Pointers With 使用辅助缓冲区
# Since both arrays are already sorted, we can merge them in linear time using the standard merge technique from merge sort. However, if we write directly into `nums1` from the front, we risk overwriting elements we still need. To avoid this, we first copy the original elements of `nums1` to a temporary array, then merge from both sources into `nums1`.
# 时间: O(m + n) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/merge-sorted-array.md
class SolutionV3:
    def merge(self, nums1: List[int], m: int, nums2: List[int], n: int) -> None:
        """
        Do not return anything, modify nums1 in-place instead.
        """
        nums1_copy = nums1[:m]
        idx = 0
        i = j = 0
        while idx < m + n:
            if j >= n or (i < m and nums1_copy[i] <= nums2[j]):
                nums1[idx] = nums1_copy[i]
                i += 1
            else:
                nums1[idx] = nums2[j]
                j += 1
            idx += 1

Solution = SolutionV1
