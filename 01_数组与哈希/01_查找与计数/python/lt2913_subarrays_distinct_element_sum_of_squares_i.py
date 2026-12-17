# LeetCode 2913 · 子数组不同元素数目的平方和 I / Subarrays Distinct Element Sum of Squares I · Easy
# 配套笔记  ../LT_2913_数组与哈希_子数组不同元素数目的平方和_I.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,1]] → 15
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1288
# https://leetcode.cn/problems/subarrays-distinct-element-sum-of-squares-i/
# 枚举、Prefix Contribution、线段树 (Lazy Propagation)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2913.Subarrays%20Distinct%20Element%20Sum%20of%20Squares%20I/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-distinct-element-sum-of-squares-i.md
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

# 解法 1 · 枚举
# 要求和 $\sum distinct(sub)^2$。 $n ≤ 100$，枚举全部 $O(n^2)$ 个子数组即可。固定左端 $i$，向右扩展 $j$ 时用集合累积出现过的值，每次把 $|s|^2$ 加入答案。 值域同样不超过 $100$，集合操作廉价。无需更复杂的贡献公式。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2913.Subarrays%20Distinct%20Element%20Sum%20of%20Squares%20I/README.md
class SolutionV1:
    def sumCounts(self, nums: list[int]) -> int:
        ans, n = 0, len(nums)
        for i in range(n):
            s = set()
            for j in range(i, n):
                # 样例 1 中的一步  nums[0]=1, j=0, s=set() → s={1}。
                s.add(nums[j])
                ans += len(s) * len(s)
        return ans

# 解法 2 · Prefix Contribution
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-distinct-element-sum-of-squares-i.md
class SolutionV2:
    def sumCounts(self, nums: List[int]) -> int:
        n = len(nums)
        count = [0] * n
        last = [-1] * 101
        cur = res = 0
        for i in range(n):
            for l in range(last[nums[i]] + 1, i + 1):
                cur += 2 * count[l] + 1
                # 1. count 以 l 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                count[l] += 1
            last[nums[i]] = i
            # 2. 本轮对 res 的贡献是 cur。手推时保留累加前后的两个值，检查是否多算了一次。
            res += cur
        return res

# 解法 3 · 线段树 (Lazy Propagation)
# 把区间分成左右子段，更新后从子段合并回父区间。
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-distinct-element-sum-of-squares-i.md
class SegmentTreeV3:
    def __init__(self, N):
        self.n = N
        self.tree = [0] * (4 * N)
        self.lazy = [0] * (4 * N)

    def propagate(self, treeidx, lo, hi):
        if self.lazy[treeidx] != 0:
            self.tree[treeidx] += self.lazy[treeidx] * (hi - lo + 1)
            if lo != hi:
                self.lazy[2 * treeidx + 1] += self.lazy[treeidx]
                self.lazy[2 * treeidx + 2] += self.lazy[treeidx]
            self.lazy[treeidx] = 0

    def update(self, treeidx, lo, hi, left, right, val):
        self.propagate(treeidx, lo, hi)
        if lo > right or hi < left:
            return
        if lo >= left and hi <= right:
            self.lazy[treeidx] += val
            self.propagate(treeidx, lo, hi)
            return
        mid = (lo + hi) // 2
        self.update(2 * treeidx + 1, lo, mid, left, right, val)
        self.update(2 * treeidx + 2, mid + 1, hi, left, right, val)
        self.tree[treeidx] = self.tree[2 * treeidx + 1] + self.tree[2 * treeidx + 2]

    def query(self, treeidx, lo, hi, left, right):
        self.propagate(treeidx, lo, hi)
        if lo > right or hi < left:
            return 0
        if lo >= left and hi <= right:
            return self.tree[treeidx]
        mid = (lo + hi) // 2
        return (self.query(2 * treeidx + 1, lo, mid, left, right) +
                self.query(2 * treeidx + 2, mid + 1, hi, left, right))

    def update_range(self, left, right, val):
        self.update(0, 0, self.n - 1, left, right, val)

    def query_range(self, left, right):
        return self.query(0, 0, self.n - 1, left, right)

class SolutionV3:
    def sumCounts(self, nums: List[int]) -> int:
        n = len(nums)
        segTree = SegmentTreeV3(n)
        last = [-1] * 101
        cur = res = 0
        for i in range(n):
            l = last[nums[i]] + 1
            cur += 2 * segTree.query_range(l, i) + (i - l + 1)
            # 本轮对 res 的贡献是 cur。手推时保留累加前后的两个值，检查是否多算了一次。
            res += cur
            segTree.update_range(l, i, 1)
            last[nums[i]] = i
        return res

Solution = SolutionV1
