# LeetCode 275 · H 指数 II / H-Index II · Medium
# 配套笔记  ../LT_0275_二分查找_H_指数_II.md
# 手算样例 1（参数列表 → 参考结果）  [[0,1,3,5,6]] → 3
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1453
# https://leetcode.cn/problems/h-index-ii/
# 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0275.H-Index%20II/README.md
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

# 解法 1 · 二分查找
# 数组已升序，上一题的排序可以省去。 $citations[n-h]≥ h$ 当且仅当 $h$ 可行，对 $h$ 二分即可在对数时间内得到最大 $h$。
# 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组 citations 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0275.H-Index%20II/README.md
class SolutionV1:
    def hIndex(self, citations: list[int]) -> int:
        # 1. 样例 1 中的一步  citations=[0,1,3,5,6] → n=5。
        n = len(citations)
        left, right = 0, n
        while left < right:
            # 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right + 1) >> 1
            if citations[n - mid] >= mid:
                left = mid
            else:
                right = mid - 1
        return left

Solution = SolutionV1
