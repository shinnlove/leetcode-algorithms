# LeetCode 1685 · 有序数组中差绝对值之和 / Sum of Absolute Differences in a Sorted Array · Medium
# 配套笔记  ../LT_1685_前后缀与差分_有序数组中差绝对值之和.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,5]] → [4,3,5]
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #967
# https://leetcode.cn/problems/sum-of-absolute-differences-in-a-sorted-array/
# 求和 + 枚举、枚举所有候选、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1685.Sum%20of%20Absolute%20Differences%20in%20a%20Sorted%20Array/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-absolute-differences-in-a-sorted-array.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1685.%20Sum%20of%20Absolute%20Differences%20in%20a%20Sorted%20Array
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

# 解法 1 · 求和 + 枚举
# 数组已排序， $\lvert x-y \rvert$ 在左侧是 $x-y$、右侧是 $y-x$。对每个 $i$，绝对值之和可用左侧和、右侧和在 $O(1)$ 内写出。 记总加和 $s$、已扫加和 $t$，则 $ans[i]=x· i-t+(s-t)-x·(n-i)$，再把 $x$ 累进 $t$。 我们先求出数组 $nums$ 所有元素的和，记为 $s$，用变量 $t$ 记录当前已经枚举过的元素之和。 接下来枚举 $nums[i]$，那么 $ans[i] = nums[i] × i - t + s - t - nums[i] × (n - i)$，然后我们更新 $t$，即 $t = t + nums[i]$。继续枚举下一个元素，直到枚举完所有元素。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1685.Sum%20of%20Absolute%20Differences%20in%20a%20Sorted%20Array/README.md
class SolutionV1:
    def getSumAbsoluteDifferences(self, nums: list[int]) -> list[int]:
        ans = []
        s, t = sum(nums), 0
        for i, x in enumerate(nums):
            # 样例 1 中的一步  x=2, i=0, t=0 → v=4。
            v = x * i - t + s - t - x * (len(nums) - i)
            ans.append(v)
            t += x
        return ans

# 解法 2 · 枚举所有候选
# For each element, we need to compute the sum of absolute differences with all other elements. Since we need every pair, the straightforward approach is to iterate through every element and compute the difference with every other element, summing them up.
# 时间: O(n ^ 2) 空间: O(n) for the output array.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-absolute-differences-in-a-sorted-array.md
class SolutionV2:
    def getSumAbsoluteDifferences(self, nums: List[int]) -> List[int]:
        res = []

        for i in nums:
            sum = 0
            for j in nums:
                # 本轮对 sum 的贡献是 abs(i - j)。手推时保留累加前后的两个值，检查是否多算了一次。
                sum += abs(i - j)
            res.append(sum)

        return res

# 解法 3 · 前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1685.%20Sum%20of%20Absolute%20Differences%20in%20a%20Sorted%20Array
class SolutionV3:
  def getSumAbsoluteDifferences(self, nums: list[int]) -> list[int]:
    prefix = list(itertools.accumulate(nums))
    suffix = list(itertools.accumulate(nums[::-1]))[::-1]
    return [num * (i + 1) - prefix[i] + suffix[i] - num * (len(nums) - i)
            for i, num in enumerate(nums)]

Solution = SolutionV1
