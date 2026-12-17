# LeetCode 2411 · 按位或最大的最小子数组长度 / Smallest Subarrays With Maximum Bitwise OR · Medium
# 配套笔记  ../LT_2411_滑动窗口_按位或最大的最小子数组长度.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,2,1,3]] → [3,3,2,2,1]
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #814
# https://leetcode.cn/problems/smallest-subarrays-with-maximum-bitwise-or/
# 逆序遍历、LogTrick
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2411.Smallest%20Subarrays%20With%20Maximum%20Bitwise%20OR/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/87/c/README.md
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

# 解法 1 · 逆序遍历
# 对每个起点 $i$ 向右扫描求最短使 OR 最大的子数组，最坏 $O(n^2)$， $n ≤ 10^5$ 不可行。从 $i$ 出发的最大 OR 由「每一位最靠左的 $1$」决定，这些位置只会出现在 $i$ 右侧。 倒序扫描，用长度 $32$ 的数组记下每位最近一次出现 $1$ 的下标。若当前位已是 $1$ 则更新该下标；否则该位必须延伸到更右侧的记录，子数组长度取这些延伸的最大值。 要找到每个以 $i$ 作为起始位置的最短子数组，满足或运算结果最大，那么必须让这个结果的 $1$ 尽可能多。 我们用一个 $32$ 位大小的数组 $f$ 来记录每一位 $1$ 最早出现的位置。 逆序遍历数组 $nums[i]$，对于 $nums[i]$ 数字中的第 $j$ 位，如果为 $1$，那么 $f[j]$ 就是 $i$。否则如果 $f[j]$ 不为 $-1$，说明右侧找到了满足第 $j$ 位为 $1$ 的数字，更新长度。
# 时间复杂度 O(n log m)。其中 n 为数组 nums 的长度，而 m 为数组 nums 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2411.Smallest%20Subarrays%20With%20Maximum%20Bitwise%20OR/README.md
class SolutionV1:
    def smallestSubarrays(self, nums: list[int]) -> list[int]:
        n = len(nums)
        # 1. 样例 1 中的一步  n=5 → ans=[1,1,1,1,1]。
        ans = [1] * n
        f = [-1] * 32
        for i in range(n - 1, -1, -1):
            t = 1
            for j in range(32):
                if (nums[i] >> j) & 1:
                    f[j] = i
                elif f[j] != -1:
                    # 2. t 是滚动维护的历史最大值。新候选 f[j] - i + 1 不能改进时保留原值。
                    t = max(t, f[j] - i + 1)
            ans[i] = t
        return ans

# 解法 2 · LogTrick
# 详细讲解：LogTrick 入门教程。
# 时间复杂度：O(nlog U)，其中 n 是 nums 的长度，U=max(nums)≤ 10^9。由于 10^9<2^{30}，二进制数对应集合的大小不会超过 30，因此在或运算下，每个数字至多可以增大 30 次（从空集增大到有 30 个元素）。总体上看，二重循环的总循环次数等于每个数字可以增大的次数之和，即 O(nlog U)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/87/c/README.md
class SolutionV2:
    def smallestSubarrays(self, nums: List[int]) -> List[int]:
        ans = [1] * len(nums)  # 子数组的长度至少是 1
        for i, x in enumerate(nums):  # 计算右端点为 i 的子数组的或值
            for j in range(i - 1, -1, -1):
                if (nums[j] | x) == nums[j]:  # nums[j] 及其左边元素无法增大
                    break
                nums[j] |= x  # nums[j] 增大，现在 nums[j] = 原数组 nums[j] 到 nums[i] 的或值
                ans[j] = i - j + 1  # nums[j] 最后一次增大时的子数组长度就是答案
        return ans

Solution = SolutionV1



# 解法 3 · 状态压缩, 哈希表
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/smallest-subarrays-with-maximum-bitwise-or.cpp
# Time:  O(n)
# Space: O(1)

# bitmasks, hash table
class SolutionV3(object):
    def smallestSubarrays(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        result = [0]*len(nums)
        lookup = [-1]*max(max(nums).bit_length(), 1)
        for i in reversed(range(len(nums))):
            for bit in range(len(lookup)):
                if nums[i]&(1<<bit):
                    lookup[bit] = i
            result[i] = max(max(lookup)-i+1, 1)
        return result
