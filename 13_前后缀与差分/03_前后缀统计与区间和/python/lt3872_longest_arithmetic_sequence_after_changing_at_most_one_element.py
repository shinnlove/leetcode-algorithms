# LeetCode 3872 · 替换最多一个元素后的最长等差子数组 / Longest Arithmetic Sequence After Changing At Most One Element · Medium
# 配套笔记  ../LT_3872_前后缀与差分_替换最多一个元素后的最长等差子数组.md
# 手算样例 1（参数列表 → 参考结果）  [[9,7,5,10,1]] → 5
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1757
# https://leetcode.cn/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
# 前后缀分解 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3872.Longest%20Arithmetic%20Sequence%20After%20Changing%20At%20Most%20One%20Element/README.md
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

# 解法 1 · 前后缀分解 + 枚举
# 至多改一个元素后，求最长连续等差子数组。 $n ≤ 10^5$，枚举修改位置再扩展过慢。 不修改时的最长等差由相邻差相等的游程给出。修改 $i$ 可延长左侧游程、右侧游程，或把两侧接到同一公差。 预处理以 $i$ 结尾、以 $i$ 开头的等差长度 $f,g$，再枚举修改点按三种方式更新。 连接两侧时要求 $nums[i+1]-nums[i-1]$ 为偶数，且公差与左右游程一致才把额外长度加上。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3872.Longest%20Arithmetic%20Sequence%20After%20Changing%20At%20Most%20One%20Element/README.md
class SolutionV1:
    def longestArithmetic(self, nums: list[int]) -> int:
        n = len(nums)
        # 1. 样例 1 中的一步  n=5 → d=[0,0,0,0,0]。
        d = [0] * n
        for i in range(1, n):
            d[i] = nums[i] - nums[i - 1]

        f = [2] * n
        g = [2] * n
        f[0] = g[n - 1] = 1
        for i in range(2, n):
            if d[i] == d[i - 1]:
                f[i] = f[i - 1] + 1
        for i in range(n - 3, -1, -1):
            if d[i + 1] == d[i + 2]:
                g[i] = g[i + 1] + 1

        ans = 3
        for i in range(n):
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, f[i], g[i])
            if i > 0:
                ans = max(ans, f[i - 1] + 1)
            if i + 1 < n:
                ans = max(ans, g[i + 1] + 1)
            if 0 < i < n - 1:
                diff = nums[i + 1] - nums[i - 1]
                if diff % 2 == 0:
                    diff //= 2
                    k = 3
                    if i > 1 and diff == d[i - 1]:
                        k += f[i - 1] - 1
                    if i < n - 2 and diff == d[i + 2]:
                        k += g[i + 1] - 1
                    ans = max(ans, k)
        return ans

Solution = SolutionV1



# 解法 2 · 双指针
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-arithmetic-sequence-after-changing-at-most-one-element.cpp
# Time:  O(n)
# Space: O(1)

# two pointers
class SolutionV2(object):
    def longestArithmetic(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def f(nums):
            result = 2
            diff = nums[1]-nums[0]
            left = 0
            for right in range(2, len(nums)):
                curr = nums[right]-nums[right-1]
                if curr == diff:
                    # 1. result 是滚动维护的历史最大值。新候选 right-left+1 不能改进时保留原值。
                    result = max(result, right-left+1)
                    continue
                r = right
                while r+1 < len(nums) and nums[r+1]-(nums[r] if r != right else nums[r-1]+diff) == diff:
                    r += 1
                # 2. result 是滚动维护的历史最大值。新候选 r-left+1 不能改进时保留原值。
                result = max(result, r-left+1)
                left = right-1
                diff = curr
            return result

        result = f(nums)
        nums.reverse()
        # 3. result 是滚动维护的历史最大值。新候选 f(nums) 不能改进时保留原值。
        result = max(result, f(nums))
        return result
