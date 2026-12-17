# LeetCode 3026 · 最大好子数组和 / Maximum Good Subarray Sum · Medium
# 配套笔记  ../LT_3026_前后缀与差分_最大好子数组和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6],1] → 11
# 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
# 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1001
# https://leetcode.cn/problems/maximum-good-subarray-sum/
# 前缀和 + 哈希表、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3026.Maximum%20Good%20Subarray%20Sum/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-good-subarray-sum.cpp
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

# 解法 1 · 前缀和 + 哈希表
# 好子数组要求两端之差的绝对值为 $k$，并求最大和。 $n ≤ 10^5$，枚举两端不可行。 子数组和等于两端前缀和之差。对固定右端 $x$，左端只需是 $x-k$ 或 $x+k$，且应取使前缀和最小的那次出现。 哈希表记录每个值对应的最小前缀和（不含自身），扫描时先用当前前缀更新答案，再把当前位置的前缀提供给下一个元素。 我们用一个哈希表 $p$ 记录 $nums[i]$ 的前缀数组 $nums[0..i-1]$ 的和 $s$，如果有多个相同的 $nums[i]$，我们只保留最小的 $s$。初始时，我们将 $p[nums[0]]$ 设为 $0$。另外，我们用一个变量 $s$ 记录当前的前缀和，初始时 $s = 0$。初始化答案 $ans$ 为 $-\infty$。 接下来，我们枚举 $nums[i]$，并且维护一个变量 $s$ 表示 $nums[0..i]$ 的和。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3026.Maximum%20Good%20Subarray%20Sum/README.md
class SolutionV1:
    def maximumSubarraySum(self, nums: list[int], k: int) -> int:
        ans = -inf
        # 1. 样例 1 中的一步  nums[0]=1 → p={1:0}。
        p = {nums[0]: 0}
        s, n = 0, len(nums)
        for i, x in enumerate(nums):
            # 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x
            if x - k in p:
                # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s - p[x - k])
            if x + k in p:
                ans = max(ans, s - p[x + k])
            if i + 1 < n and (nums[i + 1] not in p or p[nums[i + 1]] > s):
                p[nums[i + 1]] = s
        return 0 if ans == -inf else ans

# 解法 2 · 前缀和
# 时间 O(n)，空间 O(n)；时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-good-subarray-sum.cpp
# Time:  O(n)
# Space: O(n)

import collections


# prefix sum
class SolutionV2(object):
    def maximumSubarraySum(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        prefix = collections.defaultdict(lambda: float("inf"))
        curr = 0
        result = float("-inf")
        for x in nums:
            prefix[x] = min(prefix[x], curr)
            curr += x
            # result 是滚动维护的历史最大值。新候选 curr-prefix[x-k], curr-prefix[x+k] 不能改进时保留原值。
            result = max(result, curr-prefix[x-k], curr-prefix[x+k])
        return result if result != float("-inf") else 0

Solution = SolutionV1
