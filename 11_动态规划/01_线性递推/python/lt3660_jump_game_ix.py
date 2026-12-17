# LeetCode 3660 · 跳跃游戏 IX / Jump Game IX · Medium
# 配套笔记  ../LT_3660_动态规划_跳跃游戏_IX.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → [2,2,3]
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1472
# https://leetcode.cn/problems/jump-game-ix/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3660.Jump%20Game%20IX/README.md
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

# 解法 1 · 动态规划
# 从 $i$ 出发按规则跳跃，求能到达的最大值。直接模拟每点的跳跃链为平方级。 前缀最大值 $preMax[i]$ 是向左能「抬升」到的上界；右侧最小值 $sufMin$ 决定能否跨过 $i$ 继续向右。 从右往左：若 $preMax[i]>sufMin$，则 $i$ 能走到 $i+1$ 所能到的值，故 $ans[i]=ans[i+1]$；否则停留在 $preMax[i]$。再更新 $sufMin$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3660.Jump%20Game%20IX/README.md
class SolutionV1:
    def maxValue(self, nums: list[int]) -> list[int]:
        n = len(nums)
        # 1. 样例 1 中的一步  n=3 → ans=[0,0,0]。
        ans = [0] * n
        pre_max = [nums[0]] * n
        for i in range(1, n):
            pre_max[i] = max(pre_max[i - 1], nums[i])
        suf_min = inf
        for i in range(n - 1, -1, -1):
            ans[i] = ans[i + 1] if pre_max[i] > suf_min else pre_max[i]
            # 2. suf_min 是滚动维护的历史最小值。新候选 nums[i] 不能改进时保留原值。
            suf_min = min(suf_min, nums[i])
        return ans

Solution = SolutionV1



# 解法 2 · graph, 前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/jump-game-ix.cpp

class SolutionV2(object):
    def maxValue(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        suffix = [float("inf")]*(len(nums)+1)
        for i in reversed(range(len(nums))):
            suffix[i] = min(suffix[i+1], nums[i])
        result = [0]*len(nums)
        mx = left = 0
        for right in range(len(nums)):
            # mx 是滚动维护的历史最大值。新候选 nums[right] 不能改进时保留原值。
            mx = max(mx, nums[right])
            if mx > suffix[right+1]:
                continue
            while left <= right:
                result[left] = mx
                left += 1
        return result
