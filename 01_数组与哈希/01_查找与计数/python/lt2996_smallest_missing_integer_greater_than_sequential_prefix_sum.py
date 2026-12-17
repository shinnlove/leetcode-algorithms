# LeetCode 2996 · 大于等于顺序前缀和的最小缺失整数 / Smallest Missing Integer Greater Than Sequential Prefix Sum · Easy
# 配套笔记  ../LT_2996_数组与哈希_大于等于顺序前缀和的最小缺失整数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2,5]] → 6
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #946
# https://leetcode.cn/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2996.Smallest%20Missing%20Integer%20Greater%20Than%20Sequential%20Prefix%20Sum/README.md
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

# 解法 1 · 模拟
# 最长顺序前缀是从下标 $0$ 起的连续递增段，其和为 $s$，再找不在数组中的最小 $≥ s$ 的整数。 $n ≤ 50$，先扫描前缀和，再用集合判断 $s,s+1,\ldots$ 是否出现。 值域很小，线性递增即可碰到缺口。 我们先求出数组 $nums$ 的最长顺序前缀和 $s$，然后从 $s$ 开始枚举整数 $x$，如果 $x$ 不在数组 $nums$ 中，那么 $x$ 就是答案。 由于题目中 $nums[i] ≤ 50$，我们可以用一个长度为 $51$ 的数组（或者哈希表）来记录数组中出现过的整数，从而快速判断一个整数是否在数组 $nums$ 中。
# 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 nums 的长度，而 M 是数组元素的上限，本题中 M = 51。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2996.Smallest%20Missing%20Integer%20Greater%20Than%20Sequential%20Prefix%20Sum/README.md
class SolutionV1:
    def missingInteger(self, nums: list[int]) -> int:
        # 1. 样例 1 中的一步  nums[0]=1 → s=1。
        s = nums[0]
        for x, y in pairwise(nums):
            if x + 1 != y:
                break
            # 2. 本轮对 s 的贡献是 y。手推时保留累加前后的两个值，检查是否多算了一次。
            s += y
        st = set(nums)
        while s in st:
            # 3. 本轮对 s 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            s += 1
        return s

Solution = SolutionV1
