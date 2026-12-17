# LeetCode 704 · 二分查找 / Binary Search · Easy
# 配套笔记  ../LT_0704_二分查找_二分查找.md
# 有序数组精确查找。
# 手算样例 1（参数列表 → 参考结果）  [[-1,0,3,5,9,12],9] → 4
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #214
# https://leetcode.cn/problems/binary-search/
# 二分查找、递归 二分查找、迭代 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0704.Binary%20Search/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-search.md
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
# 在升序且无重复的数组中查找 $target$。 $n ≤ 10^4$，线性扫描可以通过，但有序数组上每次比较都能丢掉一半候选。 取中点后，若 $nums[mid] ≥ target$，答案不会在右侧，将右端收拢到 $mid$；否则答案只可能在 $mid$ 右侧，左端移到 $mid+1$。 循环至 $l=r$ 时落在第一个不小于目标的位置，再与目标比较即可区分命中与缺失。时间 $O(log n)$，额外空间 $O(1)$。 我们定义二分查找的左边界 $l=0$，右边界 $r=n-1$。 每一次循环，我们计算中间位置 $mid=(l+r)/2$，然后比较 $nums[mid]$ 和 $target$ 的大小。 - 如果 $nums[mid] ≥ target$，说明 $target$ 在左半部分，我们将右边界 $r$ 移动到 $mid$； - 否则，说明 $target$ 在右半部分，我们将左边界 $l$ 移动到 $mid+1$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0704.Binary%20Search/README.md
class SolutionV1:
    def search(self, nums: list[int], target: int) -> int:
        l, r = 0, len(nums) - 1
        while l < r:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (l + r) >> 1
            if nums[mid] >= target:
                # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid
            else:
                # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = mid + 1
        return l if nums[l] == target else -1

# 解法 2 · 递归 二分查找
# Binary search works by repeatedly cutting the search space in half. Instead of scanning the entire array, we check the middle element: - If it’s the target → return the index. - If the target is larger → search only in the right half. - If the target is smaller → search only in the left half. The recursive version simply expresses this idea as a function that keeps calling itself on the appropriate half until the target is …
# 时间: O(log n) 空间: O(log n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-search.md
class SolutionV2:
    def binary_search(self, l: int, r: int, nums: List[int], target: int) -> int:
        # 边界自测  令 l 恰好等于 r，不会进入这一分支。若改变比较符号，最小反例是什么？
        if l > r:
            return -1
        m = l + (r - l) // 2

        if nums[m] == target:
            return m
        if nums[m] < target:
            return self.binary_search(m + 1, r, nums, target)
        return self.binary_search(l, m - 1, nums, target)

    def search(self, nums: List[int], target: int) -> int:
        return self.binary_search(0, len(nums) - 1, nums, target)

# 解法 3 · 迭代 二分查找
# Binary search checks the middle element of a sorted array and decides which half to discard. Instead of using recursion, the iterative approach keeps shrinking the search range using a loop. We adjust the left and right pointers until we either find the target or the pointers cross, meaning the target isn’t present.
# 时间: O(log n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-search.md
class SolutionV3:
    def search(self, nums: List[int], target: int) -> int:
        l, r = 0, len(nums) - 1

        while l <= r:
            # (l + r) // 2 can lead to overflow
            m = l + ((r - l) // 2)

            if nums[m] > target:
                r = m - 1
            elif nums[m] < target:
                # 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1
            else:
                return m
        return -1

Solution = SolutionV1
