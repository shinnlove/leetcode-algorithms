# LeetCode 3487 · 删除后的最大子数组元素和 / Maximum Unique Subarray Sum After Deletion · Easy
# 配套笔记  ../LT_3487_贪心_删除后的最大子数组元素和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5]] → 15
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #905
# https://leetcode.cn/problems/maximum-unique-subarray-sum-after-deletion/
# 贪心 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3487.Maximum%20Unique%20Subarray%20Sum%20After%20Deletion/README.md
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

# 解法 1 · 贪心 + 哈希表
# 可删除任意元素，剩下的子序列（题面按子数组但删除后要唯一）须元素互不相同且和最大。负数列里最优是留下最大的那个负数。 若存在正数，负数与重复正数都不会进入最优：负数减小总和，重复则不合法。 先看全局最大，非正则直接返回。否则用集合收集出现过的正数并累加。 我们先找出数组中的最大值 $mx$，如果 $mx ≤ 0$，那么数组中所有元素都小于等于 $0$，由于需要选出一个元素和最大的非空子数组，那么最大元素和就是 $mx$。 如果 $mx > 0$，那么我们需要找出数组中所有不同的正整数，并且这些正整数的和最大。我们可以使用一个哈希表 $s$ 来记录所有不同的正整数，然后遍历数组，将所有不同的正整数加起来即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3487.Maximum%20Unique%20Subarray%20Sum%20After%20Deletion/README.md
class SolutionV1:
    def maxSum(self, nums: list[int]) -> int:
        # 1. 样例 1 中的一步  nums=[1,2,3,4,5] → mx=5。
        mx = max(nums)
        if mx <= 0:
            return mx
        ans = 0
        s = set()
        for x in nums:
            if x < 0 or x in s:
                continue
            # 2. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += x
            s.add(x)
        return ans

Solution = SolutionV1
