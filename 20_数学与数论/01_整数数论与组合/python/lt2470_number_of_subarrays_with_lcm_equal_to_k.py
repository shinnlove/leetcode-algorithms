# LeetCode 2470 · 最小公倍数等于 K 的子数组数目 / Number of Subarrays With LCM Equal to K · Medium
# 配套笔记  ../LT_2470_数学与数论_最小公倍数等于_K_的子数组数目.md
# 手算样例 1（参数列表 → 参考结果）  [[3,6,2,7,1],6] → 4
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1935
# https://leetcode.cn/problems/number-of-subarrays-with-lcm-equal-to-k/
# 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2470.Number%20of%20Subarrays%20With%20LCM%20Equal%20to%20K/README.md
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

# 解法 1 · 枚举
# $n ≤ 1000$，可以从每个左端点向右扫描。某个元素不能整除 $k$ 时，包含它的连续段的最小公倍数也不可能是 $k$，因此立刻停止。停止之前，运行中的最小公倍数始终整除 $k$，从而不超过 $k$。若先把两数相乘再除以最大公约数， $a × b$ 会在真正的最小公倍数仍不超过 $2^{31}-1$ 时溢出，把本不是 $k$ 的段误判为答案。
# 时间复杂度 O(n^2)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2470.Number%20of%20Subarrays%20With%20LCM%20Equal%20to%20K/README.md
from math import lcm


class SolutionV1:
    def subarrayLCM(self, nums: list[int], k: int) -> int:
        ans = 0
        for i in range(len(nums)):
            a = 1
            for b in nums[i:]:
                if k % b:
                    break
                a = lcm(a, b)
                # 样例 1 中的一步  ans=0, a=3, k=6 → ans=0。
                ans += a == k
        return ans

Solution = SolutionV1



# 解法 2 · 动态规划
# 时间 O(n * sqrt(k) * logk)，空间 O(sqrt(k))
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-subarrays-with-lcm-equal-to-k.cpp
# Time:  O(n * sqrt(k) * logk)
# Space: O(sqrt(k))

import collections


# dp
class SolutionV2(object):
    def subarrayLCM(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        def gcd(a, b):
            while b:
                a, b = b, a%b
            return a

        def lcm(a, b):
            return a//gcd(a, b)*b

        result = 0
        dp = collections.Counter()
        for x in nums:
            new_dp = collections.Counter()
            if k%x == 0:
                dp[x] += 1
                for l, cnt in dp.items():
                    new_dp[lcm(l, x)] += cnt
            dp = new_dp
            result += dp[k]
        return result


