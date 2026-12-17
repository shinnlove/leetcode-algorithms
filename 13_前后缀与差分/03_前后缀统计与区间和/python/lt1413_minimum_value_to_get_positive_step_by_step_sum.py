# LeetCode 1413 · 逐步求和得到正数的最小值 / Minimum Value to Get Positive Step by Step Sum · Easy
# 配套笔记  ../LT_1413_前后缀与差分_逐步求和得到正数的最小值.md
# 最小前缀和：从0累计所有前缀和，最小值为minPrefix。起始值至少为1-minPrefix，并且至少为1，才能保证每个中间和都为正。
# 手算样例 1（参数列表 → 参考结果）  [[-3,2,-3,4,2]] → 5
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #968
# https://leetcode.cn/problems/minimum-value-to-get-positive-step-by-step-sum/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1413.Minimum%20Value%20to%20Get%20Positive%20Step%20by%20Step%20Sum/README.md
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

# 解法 1 · 维护最小前缀和
# 逐步和必须始终至少为 $1$。设起始值为 $x$，则所有前缀和加上 $x$ 都不小于 $1$，即 $x≥ 1-minprefix$。 $x$ 本身还至少为 $1$。 $n≤ 100$，一遍扫描即可同时得到前缀和与其最小值 $t$，答案为 $max(1,1-t)$。
# 顺序维护当前前缀和及最小前缀。时间 O(n)，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1413.Minimum%20Value%20to%20Get%20Positive%20Step%20by%20Step%20Sum/README.md
class SolutionV1:
    def minStartValue(self, nums: list[int]) -> int:
        s, t = 0, inf
        for num in nums:
            # 本轮对 s 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
            s += num
            t = min(t, s)
        return max(1, 1 - t)

Solution = SolutionV1



# 解法 2 · 前缀和
# 方法一在扫描中维护最小值。先用 `accumulate` 得到全部前缀，再取 $min$，判定公式相同，只是把前缀数组显式化。
# 顺序维护当前前缀和及最小前缀。时间 O(n)，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1413.Minimum%20Value%20to%20Get%20Positive%20Step%20by%20Step%20Sum/README.md
class SolutionV2:
    def minStartValue(self, nums: list[int]) -> int:
        s = list(accumulate(nums))
        return 1 if min(s) >= 0 else abs(min(s)) + 1
