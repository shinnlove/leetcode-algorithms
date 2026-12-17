# LeetCode 2643 · 一最多的行 / Row With Maximum Ones · Easy
# 配套笔记  ../LT_2643_矩阵与模拟_一最多的行.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]]] → [0,1]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1115
# https://leetcode.cn/problems/row-with-maximum-ones/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2643.Row%20With%20Maximum%20Ones/README.md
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

# 解法 1 · 模拟
# 矩阵只含 $0/1$，求 $1$ 最多的行（并列取最小行号）。行列至多 $100$，逐行求和并维护当前最优即可，无需预处理。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2643.Row%20With%20Maximum%20Ones/README.md
class SolutionV1:
    def rowAndMaximumOnes(self, mat: list[list[int]]) -> list[int]:
        ans = [0, 0]
        for i, row in enumerate(mat):
            cnt = sum(row)
            # 边界自测  令 ans[1] 恰好等于 cnt，不会进入这一分支。若改变比较符号，最小反例是什么？
            if ans[1] < cnt:
                ans = [i, cnt]
        return ans

Solution = SolutionV1
