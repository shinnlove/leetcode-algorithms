# LeetCode 3583 · 统计特殊三元组 / Count Special Triplets · Medium
# 配套笔记  ../LT_3583_数组与哈希_统计特殊三元组.md
# 手算样例 1（参数列表 → 参考结果）  [[6,3,6]] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1473
# https://leetcode.cn/problems/count-special-triplets/
# 枚举中间数字 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3583.Count%20Special%20Triplets/README.md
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

# 解法 1 · 枚举中间数字 + 哈希表
# 特殊三元组满足 $nums[i]=nums[k]=2· nums[j]$。枚举两端为 $O(n^2)$；改为枚举中间 $j$，左右 $2x$ 的出现次数之积即贡献。 先把全体计入 $right$，从左扫 $x$：先从右侧减去当前，累加 $left[2x]·right[2x]$，再把 $x$ 加入左侧。模 $10^9+7$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3583.Count%20Special%20Triplets/README.md
class SolutionV1:
    def specialTriplets(self, nums: list[int]) -> int:
        left = Counter()
        # 1. 样例 1 中的一步  nums=[6,3,6] → right={6:2,3:1}。
        right = Counter(nums)
        ans = 0
        mod = 10**9 + 7
        for x in nums:
            # 2. right 以 x 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            right[x] -= 1
            ans = (ans + left[x * 2] * right[x * 2] % mod) % mod
            # 3. left 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            left[x] += 1
        return ans

Solution = SolutionV1



# 解法 2 · 枚举右，维护左（一次遍历）
# - 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。 - 空间复杂度：$O(n)$。 枚举 $k$，设 $x=nums[k]$，问题变成： - 有多少个二元组 $(i,j)$，满足 $i<j<k$ 且 $nums[i]=x$ 且 $nums[j] = \dfrac{x}{2}$。用哈希表 $cnt_{12}$ 记录这样的二元组个数。 这个问题也可以枚举右维护左，即枚举 $j$，问题变成： - 在 $j$ 左边有多少个数等于 $nums[j]· 2$？用哈希表 $cnt_{1}$ 记录。
# 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/454/b/README.md
class SolutionV2:
    def specialTriplets(self, nums: List[int]) -> int:
        MOD = 1_000_000_007
        cnt1 = defaultdict(int)
        cnt12 = defaultdict(int)
        cnt123 = 0
        for x in nums:
            if x % 2 == 0:
                cnt123 += cnt12[x // 2]  # 把 x 当作 nums[k]
            cnt12[x] += cnt1[x * 2]  # 把 x 当作 nums[j]
            cnt1[x] += 1  # 把 x 当作 nums[i]
        return cnt123 % MOD

# 解法 3 · 动态规划
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-special-triplets.cpp
# Time:  O(n)
# Space: O(n)

import collections


# dp
class SolutionV3(object):
    def specialTriplets(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        MOD = 10**9+7
        result = 0
        dp = [collections.defaultdict(int) for _ in range(2)]
        for x in nums:
            if x%2 == 0 and x//2 in dp[1]:
                result = (result+dp[1][x//2])%MOD
            if 2*x in dp[0]:
                dp[1][x] = (dp[1][x]+dp[0][2*x])%MOD
            dp[0][x] = (dp[0][x]+1)%MOD
        return result


# Time:  O(n)
# Space: O(n)
import collections


# freq table
