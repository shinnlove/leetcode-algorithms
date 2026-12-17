# LeetCode 3254 · 长度为 K 的子数组的能量值 I / Find the Power of K-Size Subarrays I · Medium
# 配套笔记  ../LT_3254_滑动窗口_长度为_K_的子数组的能量值_I.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,3,2,5],3] → [3,4,-1,-1,-1]
# 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
# 03_滑动窗口 / 02_定长窗口 · 全局 #1815
# https://leetcode.cn/problems/find-the-power-of-k-size-subarrays-i/
# 递推
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3254.Find%20the%20Power%20of%20K-Size%20Subarrays%20I/README.md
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

# 解法 1 · 递推
# 窗口能量在「元素恰为连续递增」时等于窗口最大，否则为 $-1$。 $n≤ 500$，每个窗口重扫 $k$ 格可以过，但相邻窗口的连续性高度重叠。 令 $f[i]$ 为以 $i$ 结尾的连续递增长度，则 $f[i]≥ k$ 当且仅当 $[i-k+1,i]$ 合法，能量为 $nums[i]$。一遍递推后按右端点输出。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3254.Find%20the%20Power%20of%20K-Size%20Subarrays%20I/README.md
class SolutionV1:
    def resultsArray(self, nums: list[int], k: int) -> list[int]:
        n = len(nums)
        # 样例 1 中的一步  n=7 → f=[1,1,1,1,1,1,1]。
        f = [1] * n
        for i in range(1, n):
            if nums[i] == nums[i - 1] + 1:
                f[i] = f[i - 1] + 1
        return [nums[i] if f[i] >= k else -1 for i in range(k - 1, n)]

Solution = SolutionV1
