# LeetCode 1975 · 最大方阵和 / Maximum Matrix Sum · Medium
# 配套笔记  ../LT_1975_贪心_最大方阵和.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,-1],[-1,1]]] → 4
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #648
# https://leetcode.cn/problems/maximum-matrix-sum/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1975.Maximum%20Matrix%20Sum/README.md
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

# 解法 1 · 贪心
# 相邻两格可同时变号，等价于把负号在网格上移动。零或偶数个负号可全部消掉；奇数个负号必然剩一个。 答案为绝对值之和，奇数负号时再减去两倍最小绝对值，把负号留在绝对值最小的格子上。 如果矩阵中存在零，或者矩阵中负数的个数为偶数，那么最大和就是矩阵中所有元素的绝对值之和。 否则，说明矩阵中有奇数个负数，最终一定会剩下一个负数，我们选择绝对值最小的数，将其变为负数，这样可以使得最终的和最大。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1975.Maximum%20Matrix%20Sum/README.md
class SolutionV1:
    def maxMatrixSum(self, matrix: list[list[int]]) -> int:
        mi = inf
        s = cnt = 0
        for row in matrix:
            for x in row:
                # 1. 样例 1 中的一步  cnt=0, x=-1 → cnt=1。
                cnt += x < 0
                y = abs(x)
                # 2. mi 是滚动维护的历史最小值。新候选 y 不能改进时保留原值。
                mi = min(mi, y)
                s += y
        return s if cnt % 2 == 0 else s - mi * 2

Solution = SolutionV1
