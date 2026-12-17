# LeetCode 1703 · 得到连续 K 个 1 的最少相邻交换次数 / Minimum Adjacent Swaps for K Consecutive Ones · Hard
# 配套笔记  ../LT_1703_滑动窗口_得到连续_K_个_1_的最少相邻交换次数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,0,0,1,0,1],2] → 1
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1261
# https://leetcode.cn/problems/minimum-adjacent-swaps-for-k-consecutive-ones/
# 前缀和 + 中位数枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1703.Minimum%20Adjacent%20Swaps%20for%20K%20Consecutive%20Ones/README.md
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

# 解法 1 · 前缀和 + 中位数枚举
# 相邻交换把 $k$ 个 $1$ 聚到连续区间，等价于把这些 $1$ 的下标搬到长度为 $k$ 的目标区间。若对每个窗口枚举目标位置，复杂度过高， $n≤ 10^5$ 需要线性或近似线性做法。 一次相邻交换只改变下标差 $1$，因此总交换次数等于各 $1$ 下标到目标位置的距离之和。该和在目标取这 $k$ 个下标的中位数时最小。 将 $1$ 的下标记入 $arr$ 并做前缀和。枚举窗口中位数 $arr[i]$，用前缀和在 $O(1)$ 内算出左右两侧收到中位数邻域的代价，取最小值。
# 时间复杂度 O(n)，空间复杂度 O(m)。其中 n 和 m 分别为数组 nums 的长度以及数组 nums 中 1 的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1703.Minimum%20Adjacent%20Swaps%20for%20K%20Consecutive%20Ones/README.md
class SolutionV1:
    def minMoves(self, nums: list[int], k: int) -> int:
        # 1. 样例 1 中的一步  nums=[1,0,0,1,0,1] → arr=[0,3,5]。
        arr = [i for i, x in enumerate(nums) if x]
        s = list(accumulate(arr, initial=0))
        ans = inf
        x = (k + 1) // 2
        y = k - x
        for i in range(x - 1, len(arr) - y):
            j = arr[i]
            ls = s[i + 1] - s[i + 1 - x]
            rs = s[i + 1 + y] - s[i + 1]
            a = (j + j - x + 1) * x // 2 - ls
            b = rs - (j + 1 + j + y) * y // 2
            # 2. ans 是滚动维护的历史最小值。新候选 a + b 不能改进时保留原值。
            ans = min(ans, a + b)
        return ans

Solution = SolutionV1



# 解法 2 · 前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-adjacent-swaps-for-k-consecutive-ones.cpp
# Time:  O(n)
# Space: O(n)

class SolutionV2(object):
    def minMoves(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        def moves(i, j):
            return prefix[j+1]-prefix[i]

        idxs = [i for i, x in enumerate(nums) if x]
        prefix = [0]*(len(idxs)+1)
        for i in range(len(idxs)):
            prefix[i+1] = prefix[i]+idxs[i]
        result = float("inf")
        for i in range(len(idxs)-k+1):
            result = min(result, -moves(i, i+k//2-1) + moves(i+(k+1)//2, i+k-1))  # take each i+k//2 as median, find min dist to median
        result -= (k//2)*((k+1)//2)  # rollback extra moves to the expected positions
        return result
