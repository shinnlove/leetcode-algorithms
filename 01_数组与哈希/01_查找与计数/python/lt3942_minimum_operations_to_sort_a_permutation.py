# LeetCode 3942 · 排序排列的最少操作数 / Minimum Operations to Sort a Permutation · Medium
# 配套笔记  ../LT_3942_数组与哈希_排序排列的最少操作数.md
# 手算样例 1（参数列表 → 参考结果）  [[0,2,1]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1844
# https://leetcode.cn/problems/minimum-operations-to-sort-a-permutation/
# 分类讨论
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3942.Minimum%20Operations%20to%20Sort%20a%20Permutation/README.md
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

# 解法 1 · 分类讨论
# 允许的操作是旋转与翻转的组合，并不能任意重排。排列若能排序，从 $0$ 出发沿环看必须是单调递增或沿反方向单调递增。 找到 $0$ 的位置 $zero$，检查步长 $+1$ 与 $-1$ 两种环序是否递增。对每种合法方向，旋转次数与「先翻再旋再翻」的次数可直接由 $zero$ 与 $n$ 算出，取最小；两种方向都不成立则无法排序。 验证为 $O(n)$，无需模拟每一步操作。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3942.Minimum%20Operations%20to%20Sort%20a%20Permutation/README.md
class SolutionV1:
    def minOperations(self, nums: list[int]) -> int:
        n = len(nums)

        zero = nums.index(0)

        def check(step: int) -> bool:
            for i in range(1, n):
                prev = (zero + (i - 1) * step) % n
                # 1. 样例 1 中的一步  zero=0, i=1, step=1 → curr=1。
                curr = (zero + i * step) % n

                if nums[prev] > nums[curr]:
                    return False

            return True

        ans = inf

        if check(1):
            # 2. ans 是滚动维护的历史最小值。新候选 zero 不能改进时保留原值。
            ans = min(ans, zero)
            ans = min(ans, n - zero + 2)

        if check(-1):
            # 3. ans 是滚动维护的历史最小值。新候选 zero + 2 不能改进时保留原值。
            ans = min(ans, zero + 2)
            ans = min(ans, n - zero)

        return -1 if ans == inf else ans

Solution = SolutionV1
