# LeetCode 643 · 子数组最大平均数 I / Maximum Average Subarray I · Easy
# 配套笔记  ../LT_0643_滑动窗口_子数组最大平均数_I.md
# 固定 k 个元素维护和。
# 手算样例 1（参数列表 → 参考结果）  [[1,12,-5,-6,50,3],4] → 12.75
# 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
# 03_滑动窗口 / 02_定长窗口 · 全局 #146
# https://leetcode.cn/problems/maximum-average-subarray-i/
# 滑动窗口
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0643.Maximum%20Average%20Subarray%20I/README.md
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
# 定长 $k$ 子数组的最大平均值等价于最大和。每次重算窗口是 $O(nk)$， $n$ 可达 $10^5$。 维护长度为 $k$ 的滑动和，右端加入、左端减去，记录最大和再除以 $k$。 我们维护一个长度为 $k$ 的滑动窗口，每次计算窗口内的和 $s$，取最大的和 $s$ 作为答案。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0643.Maximum%20Average%20Subarray%20I/README.md
class SolutionV1:
    def findMaxAverage(self, nums: list[int], k: int) -> float:
        # 1. 样例 1 中的一步  nums=[1,12,-5,-6,50,3], k=4 → ans=2, s=2。
        ans = s = sum(nums[:k])
        for i in range(k, len(nums)):
            # 2. 本轮对 s 的贡献是 nums[i] - nums[i - k]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[i] - nums[i - k]
            ans = max(ans, s)
        return ans / k


Solution = SolutionV1
