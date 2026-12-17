# LeetCode 2090 · 半径为 k 的子数组平均值 / K Radius Subarray Averages · Medium
# 配套笔记  ../LT_2090_滑动窗口_半径为_k_的子数组平均值.md
# 手算样例 1（参数列表 → 参考结果）  [[7,4,3,9,1,8,5,2,6],3] → [-1,-1,-1,5,4,4,-1,-1,-1]
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1582
# https://leetcode.cn/problems/k-radius-subarray-averages/
# 滑动窗口
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2090.K%20Radius%20Subarray%20Averages/README.md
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

# 解法 1 · 滑动窗口
# 窗口长度固定为 $2k+1$，两端不足则答案为 $-1$。 $n ≤ 10^5$，滑动维护窗口和。 右端进入、左端离开，中心下标为 $i-k$，整除得到平均值。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2090.K%20Radius%20Subarray%20Averages/README.md
class SolutionV1:
    def getAverages(self, nums: list[int], k: int) -> list[int]:
        n = len(nums)
        # 1. 样例 1 中的一步  n=9 → ans=[-1,-1,-1,-1,-1,-1,-1,-1,-1]。
        ans = [-1] * n
        s = 0
        for i, x in enumerate(nums):
            # 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x
            if i >= k * 2:
                ans[i - k] = s // (k * 2 + 1)
                s -= nums[i - k * 2]
        return ans

Solution = SolutionV1
