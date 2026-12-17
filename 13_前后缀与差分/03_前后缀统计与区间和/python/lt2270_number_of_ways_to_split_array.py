# LeetCode 2270 · 分割数组的方案数 / Number of Ways to Split Array · Medium
# 配套笔记  ../LT_2270_前后缀与差分_分割数组的方案数.md
# 手算样例 1（参数列表 → 参考结果）  [[10,4,-8,7]] → 2
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #768
# https://leetcode.cn/problems/number-of-ways-to-split-array/
# 前缀和、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2270.Number%20of%20Ways%20to%20Split%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-split-array.md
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
# 合法分割要求左段和不少于右段和，且右段非空。 $n ≤ 10^5$，不能对每个切点重新求和。左右两段之和等于总和 $s$，条件即前缀和 $t ≥ s-t$。 先算 $s$，再扫前 $n-1$ 个元素累加 $t$ 并计数。一遍线性完成。 我们首先计算数组 $nums$ 的总和 $s$，然后遍历数组 $nums$ 的前 $n-1$ 个元素，用变量 $t$ 记录前缀和，如果 $t ≥ s - t$，则将答案加一。 遍历结束后，返回答案即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2270.Number%20of%20Ways%20to%20Split%20Array/README.md
class SolutionV1:
    def waysToSplitArray(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[10,4,-8,7] → s=13。
        s = sum(nums)
        ans = t = 0
        for x in nums[:-1]:
            t += x
            ans += t >= s - t
        return ans

# 解法 2 · 枚举所有候选
# A valid split at index `i` means the sum of elements from `0` to `i` is at least as large as the sum from `i+1` to the end. The straightforward approach is to compute both sums for every possible split point by iterating through the relevant portions of the array each time.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-split-array.md
class SolutionV2:
    def waysToSplitArray(self, nums: List[int]) -> int:
        n = len(nums)
        res = 0

        for i in range(n - 1):
            leftSum = 0
            for j in range(i + 1):
                leftSum += nums[j]

            rightSum = 0
            # 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                rightSum += nums[j]

            res += (1 if leftSum >= rightSum else 0)

        return res

Solution = SolutionV1
