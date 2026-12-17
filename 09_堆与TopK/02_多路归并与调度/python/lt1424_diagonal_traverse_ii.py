# LeetCode 1424 · 对角线遍历 II / Diagonal Traverse II · Medium
# 配套笔记  ../LT_1424_堆与TopK_对角线遍历_II.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → [1,4,2,7,5,3,8,6,9]
# 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
# 09_堆与TopK / 02_多路归并与调度 · 全局 #764
# https://leetcode.cn/problems/diagonal-traverse-ii/
# 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1424.Diagonal%20Traverse%20II/README.md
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
# 矩阵行长度不一，总元素达 $10^5$，按对角线模拟指针容易越界。同一对角线上 $i+j$ 相同，对角线按 $i+j$ 递增，同一条内按 $j$ 递增（即从上到下、从右到左的遍历顺序）。 把每个值做成三元组 $(i+j,j,v)$ 排序后取出第三维，即可得到题目要求的顺序。 我们观察到： - 每一条对角线上的 $i + j$ 的值都是相同的； - 下一条对角线的 $i + j$ 的值比前一条对角线的大； - 在同一条对角线中的 $i + j$ 是相同的，而 $j$ 值是从小到大递增。 因此，我们将所有数字以 $(i, j, nums[i][j])$ 的形式存进 $arr$，然后按照前两项排序。最后返回 $arr$ 所有元素下标为 $2$ 的值组成的数组即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 中元素的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1424.Diagonal%20Traverse%20II/README.md
class SolutionV1:
    def findDiagonalOrder(self, nums: list[list[int]]) -> list[int]:
        arr = []
        for i, row in enumerate(nums):
            for j, v in enumerate(row):
                # 1. 样例 1 中的一步  i=0, j=0, v=1 → arr=[(0,0,1)]。
                arr.append((i + j, j, v))
        # 2. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        arr.sort()
        return [v[2] for v in arr]

Solution = SolutionV1



# 解法 2 · 广度优先搜索
# 时间 O(m * n)，空间 O(m)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/diagonal-traverse-ii.cpp
# Time:  O(m * n)
# Space: O(m)

import itertools
import collections


class SolutionV2(object):
    def findDiagonalOrder(self, nums):
        """
        :type nums: List[List[int]]
        :rtype: List[int]
        """
        result, dq, col = [], collections.deque(), 0
        for i in range(len(nums)+max(map(len, nums))-1):
            new_dq = collections.deque()
            if i < len(nums):
                dq.appendleft((i, 0))
            for r, c in dq:
                result.append(nums[r][c])
                if c+1 < len(nums[r]):
                    new_dq.append((r, c+1))
            dq = new_dq
        return result


