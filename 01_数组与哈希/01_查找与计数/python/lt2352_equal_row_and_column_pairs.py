# LeetCode 2352 · 相等行列对 / Equal Row and Column Pairs · Medium
# 配套笔记  ../LT_2352_数组与哈希_相等行列对.md
# 把整行作为键与列匹配。
# 手算样例 1（参数列表 → 参考结果）  [[[3,2,1],[1,7,6],[2,7,7]]] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #478
# https://leetcode.cn/problems/equal-row-and-column-pairs/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2352.Equal%20Row%20and%20Column%20Pairs/README.md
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
# 统计与某行完全相同的列的对数。 $n ≤ 200$，三重循环比较一行与一列的 $n$ 个位置可以接受。 枚举行 $i$、列 $j$，用 $all$ 判断 $grid[i][k]=grid[k][j]$。无需先哈希整行，实现与题意一致。 我们直接将矩阵 $grid$ 的每一行和每一列进行比较，如果相等，那么就是一对相等行列对，答案加一。
# 时间复杂度 O(n^3)，空间复杂度 O(1)。其中 n 为矩阵 grid 的行数或列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2352.Equal%20Row%20and%20Column%20Pairs/README.md
class SolutionV1:
    def equalPairs(self, grid: list[list[int]]) -> int:
        # 样例 1 中的一步  grid=[[3,2,1],[1,7,6],[2,7,7]] → n=3。
        n = len(grid)
        ans = 0
        for i in range(n):
            for j in range(n):
                ans += all(grid[i][k] == grid[k][j] for k in range(n))
        return ans

Solution = SolutionV1



# 解法 2 · 哈希表
# 时间 O(n^2)，空间 O(n^2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/equal-row-and-column-pairs.cpp
# Time:  O(n^2)
# Space: O(n^2)

import collections
import itertools


# hash table
class SolutionV2(object):
    def equalPairs(self, grid):
        """
        :type grid: List[List[int]]
        :rtype: int
        """
        cnt1 = collections.Counter(tuple(row) for row in grid)
        cnt2 = collections.Counter(tuple(col) for col in zip(*grid))
        return sum(cnt1[k]*cnt2[k] for k in cnt1.keys() if k in cnt2)
