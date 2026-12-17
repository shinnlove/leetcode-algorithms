# LeetCode 2233 · K 次增加后的最大乘积 / Maximum Product After K Increments · Medium
# 配套笔记  ../LT_2233_堆与TopK_K_次增加后的最大乘积.md
# 手算样例 1（参数列表 → 参考结果）  [[0,4],5] → 20
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #1504
# https://leetcode.cn/problems/maximum-product-after-k-increments/
# 贪心 + 优先队列（小根堆）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2233.Maximum%20Product%20After%20K%20Increments/README.md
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

# 解法 1 · 贪心 + 优先队列（小根堆）
# 每次把某个元素加一，做 $k$ 次后乘积最大。 $n,k ≤ 10^5$，不能搜索加在哪些位置。对乘积而言，把增量给当前最小的数收益最大：在正数上， $\frac{x+1}{x}$ 随 $x$ 递减。 用小根堆维护数组，每次取出堆顶加一后放回，重复 $k$ 次，最后把堆中所有数乘起来取模。 $0$ 会被优先加一，从而避免整段乘积为 $0$。
# 时间复杂度 O(k log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2233.Maximum%20Product%20After%20K%20Increments/README.md
class SolutionV1:
    def maximumProduct(self, nums: list[int], k: int) -> int:
        heapify(nums)
        for _ in range(k):
            # 样例 1 中的一步  nums=[0,4], nums[0]=0 → nums=[1,4]。
            heapreplace(nums, nums[0] + 1)
        mod = 10**9 + 7
        return reduce(lambda x, y: x * y % mod, nums)

# 解法 2 · 数学, 排序
# 时间 O(nlogn)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-product-after-k-increments.cpp
# Time:  O(nlogn)
# Space: O(1)

# math, sort
class SolutionV2(object):
    def maximumProduct(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        MOD = 10**9+7
        # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        total = sum(nums)
        for i in reversed(range(len(nums))):
            if nums[i]*(i+1)-total <= k:
                break
            total -= nums[i]
        q, r = divmod(k+total, i+1)
        return (pow(q, (i+1)-r, MOD)*pow(q+1, r, MOD)*
                functools.reduce(lambda x, y: x*y%MOD, (nums[j] for j in range(i+1, len(nums))), 1)) % MOD


# Time:  O(n + k)
# Space: O(n)
import collections


# freq table


Solution = SolutionV1
