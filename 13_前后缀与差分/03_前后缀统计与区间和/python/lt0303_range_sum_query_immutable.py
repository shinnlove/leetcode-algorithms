# LeetCode 303 · 区域和检索 - 数组不可变 / Range Sum Query - Immutable · Easy
# 配套笔记  ../LT_0303_前后缀与差分_区域和检索_-_数组不可变.md
# 静态一维区间和，用两个前缀相减。
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #279
# https://leetcode.cn/problems/range-sum-query-immutable/
# 前缀和、线段树、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0303.Range%20Sum%20Query%20-%20Immutable/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-immutable.md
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

# 解法 1 · 前缀和
# 数组不变而区间求和多次。每次现场累加 $[left,right]$ 为 $O(n)$，询问一多则总代价过高。 前缀和把任意区间和写成两点差： $s[i]$ 表示前 $i$ 个元素之和，则 $sum(left,right)=s[right+1]-s[left]$。构造时一次扫描即可，此后每次询问 $O(1)$。数组只读，无需支持修改。 我们创建一个长度为 $n + 1$ 的前缀和数组 $s$，其中 $s[i]$ 表示前 $i$ 个元素的前缀和，即 $s[i] = \sum_{j=0}^{i-1} nums[j]$，那么索引 $[left, right]$ 之间的元素的和就可以表示为 $s[right + 1] - s[left]$。
# 初始化前缀和数组 s 的时间复杂度为 O(n)，查询的时间复杂度为 O(1)。空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0303.Range%20Sum%20Query%20-%20Immutable/README.md
class NumArrayV1:
    def __init__(self, nums: list[int]):
        self.s = list(accumulate(nums, initial=0))

    def sumRange(self, left: int, right: int) -> int:
        return self.s[right + 1] - self.s[left]


# Your NumArrayV1 object will be instantiated and called as such:
# obj = NumArrayV1(nums)
# param_1 = obj.sumRange(left,right)

# 解法 2 · 线段树
# A segment tree is a binary tree where each node stores the sum of a range of elements. The root contains the sum of the entire array, and each leaf contains a single element. While this is overkill for an immutable array (prefix sums are simpler and faster), segment trees become essential when updates are needed. For this immutable version, queries still run in logarithmic time.
# 时间: O(log n) for each sumRange() query, O(n) for building the Segment Tree. 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-immutable.md
class SegmentTreeV2:
    def __init__(self, nums):
        self.n = len(nums)
        self.tree = [0] * (2 * self.n)
        for i in range(self.n):
            self.tree[self.n + i] = nums[i]
        for i in range(self.n - 1, 0, -1):
            self.tree[i] = self.tree[2 * i] + self.tree[2 * i + 1]

    def query(self, left, right):
        left += self.n
        right += self.n + 1
        res = 0
        while left < right:
            if left % 2 == 1:
                # 1. 本轮对 res 的贡献是 self.tree[left]。手推时保留累加前后的两个值，检查是否多算了一次。
                res += self.tree[left]
                left += 1
            if right % 2 == 1:
                right -= 1
                # 2. 本轮对 res 的贡献是 self.tree[right]。手推时保留累加前后的两个值，检查是否多算了一次。
                res += self.tree[right]
            left //= 2
            right //= 2
        return res

class NumArrayV2:
    def __init__(self, nums):
        self.segTree = SegmentTreeV2(nums)

    def sumRange(self, left, right):
        return self.segTree.query(left, right)

# 解法 3 · 枚举所有候选
# The simplest approach is to iterate through the array from `left` to `right` and add up all the elements. This works correctly but is inefficient when we need to answer many queries, since each query requires scanning through the entire range.
# 时间: O(n) for each sumRange() query. 空间: O(1) since we only make a reference to the input array.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/range-sum-query-immutable.md
class NumArrayV3:
    def __init__(self, nums):
        self.nums = nums

    def sumRange(self, left, right):
        res = 0
        for i in range(left, right + 1):
            # 本轮对 res 的贡献是 self.nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            res += self.nums[i]
        return res

NumArray = NumArrayV1
