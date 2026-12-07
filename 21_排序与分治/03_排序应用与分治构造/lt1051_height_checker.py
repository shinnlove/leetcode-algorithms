# LeetCode 1051 · 高度检查器 / Height Checker · Easy
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #987
# https://leetcode.cn/problems/height-checker/
# 排序、计数排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1051.Height%20Checker/README.md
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

# 解法 1 · 排序
# 不在位的学生数等于原序列与非降序排列在对应位置上不同的个数。 $n≤ 100$，排序后逐位比较即可。 复制一份排序得到 $expected$，统计与 $heights$ 不等的下标个数。 我们可以先对学生的高度进行排序，然后比较排序后的高度和原始高度，统计不同的位置即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是学生的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1051.Height%20Checker/README.md
class SolutionV1:
    def heightChecker(self, heights: list[int]) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        expected = sorted(heights)
        return sum(a != b for a, b in zip(heights, expected))

# 解法 2 · 计数排序
# 比较排序需要 $O(n log n)$ 与额外数组。高度只有 $1$ 到 $100$，计数排序能在线性时间内生成应有序列。 统计每个高度的次数，再按高度从小到大展开，与原数组并行扫描，遇不同则累加。 由于题目中学生高度不超过 $100$，因此可以使用计数排序。这里我们用一个长度 $101$ 的数组 $cnt$ 统计每个高度 $h_i$ 出现的次数。
# 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是学生的数量，而 M 是学生的最大高度，本题中 M = 101。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1051.Height%20Checker/README.md
class SolutionV2:
    def heightChecker(self, heights: list[int]) -> int:
        cnt = [0] * 101
        for h in heights:
            cnt[h] += 1
        ans = i = 0
        for j in range(1, 101):
            while cnt[j]:
                cnt[j] -= 1
                if heights[i] != j:
                    ans += 1
                i += 1
        return ans

Solution = SolutionV1
