# LeetCode 1099 · 小于 K 的两数之和 / Two Sum Less Than K · Easy
# 04_二分查找 / 01_有序查找与边界 · 全局 #1507
# https://leetcode.cn/problems/two-sum-less-than-k/
# 排序 + 二分查找、排序 + 双指针、计数 Sort
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1099.Two%20Sum%20Less%20Than%20K/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-sum-less-than-k.md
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
# 小于 $k$ 的最大两数之和，枚举一对是平方级。排序后对每个 $x$ 找小于 $k-x$ 的最大右端，可用二分。 对下标 $i$，在 $(i,n)$ 上 `bisect_left` 定位 $k-x$，前一个位置若仍大于 $i$ 则更新答案。 无合法对时保持 $-1$。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1099.Two%20Sum%20Less%20Than%20K/README.md
class SolutionV1:
    def twoSumLessThanK(self, nums: list[int], k: int) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        ans = -1
        for i, x in enumerate(nums):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(nums, k - x, lo=i + 1) - 1
            if i < j:
                ans = max(ans, x + nums[j])
        return ans

# 解法 2 · 排序 + 双指针
# 每个 $x$ 一次二分共 $O(n log n)$。两端相向是同一单调性：和偏小则左端右移以增大，和达到 $k$ 则右端左移。 双指针一次扫完所有互异下标对的帕累托前沿，常数更小。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1099.Two%20Sum%20Less%20Than%20K/README.md
class SolutionV2:
    def twoSumLessThanK(self, nums: list[int], k: int) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        i, j = 0, len(nums) - 1
        ans = -1
        while i < j:
            if (s := nums[i] + nums[j]) < k:
                ans = max(ans, s)
                i += 1
            else:
                j -= 1
        return ans

# 解法 3 · 计数 Sort
# 完整实现位于本题的 Python 文件。返回处 `return res` 给出了这一版最终取值的位置。
# 时间: O(n + m) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/two-sum-less-than-k.md
class SolutionV3:
    def twoSumLessThanK(self, nums: List[int], k: int) -> int:
        count = [0] * 1001
        for num in nums:
            count[num] += 1

        res = -1
        lo, hi = 1, 1000
        while lo <= hi:
            if lo + hi >= k or count[hi] == 0:
                hi -= 1
            else:
                if count[lo] > (0 if lo < hi else 1):
                    res = max(res, lo + hi)
                lo += 1
        return res

Solution = SolutionV1
