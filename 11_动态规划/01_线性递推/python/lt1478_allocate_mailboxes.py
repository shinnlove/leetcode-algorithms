# LeetCode 1478 · 安排邮筒 / Allocate Mailboxes · Hard
# 配套笔记  ../LT_1478_动态规划_安排邮筒.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4,8,10,20],3] → 5
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1264
# https://leetcode.cn/problems/allocate-mailboxes/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1478.Allocate%20Mailboxes/README.md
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

# 解法 1 · 动态规划
# $n≤ 100$ 个房子、 $k$ 个邮筒。一段连续房子放一个邮筒时，最优位置是中位数，代价为两端向内收缩的递推 $g[i][j]=g[i+1][j-1]+houses[j]-houses[i]$（先排序）。 $f[i][j]$ 为前 $i+1$ 栋安排 $j$ 个邮筒的最小代价，枚举上一个邮筒的分界 $p$，加上 $g[p+1][i]$。
# 时间复杂度 O(n^2k)，空间复杂度 O(n^2)。其中 n 为房子的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1478.Allocate%20Mailboxes/README.md
class SolutionV1:
    def minDistance(self, houses: list[int], k: int) -> int:
        # 1. 直接重排 houses 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        houses.sort()
        n = len(houses)
        g = [[0] * n for _ in range(n)]
        for i in range(n - 2, -1, -1):
            # 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                g[i][j] = g[i + 1][j - 1] + houses[j] - houses[i]
        f = [[inf] * (k + 1) for _ in range(n)]
        for i in range(n):
            # 3. 样例 1 中的一步  g[0][3]=13, i=3 → f[3][1]=13。
            f[i][1] = g[0][i]
            for j in range(2, min(k + 1, i + 2)):
                for p in range(i):
                    # 4. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = min(f[i][j], f[p][j - 1] + g[p + 1][i])
        return f[-1][k]

Solution = SolutionV1



# 解法 2 · 动态规划、排序、前缀和
# 时间 O(m * n^2)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/allocate-mailboxes.cpp
# Time:  O(m * n^2)
# Space: O(n)

class SolutionV2(object):
    def minDistance(self, houses, k):
        """
        :type houses: List[int]
        :type k: int
        :rtype: int
        """
        def cost(prefix, i, j):
            return (prefix[j+1]-prefix[(i+j+1)//2])-(prefix[(i+j)//2+1]-prefix[i])

        # 1. 直接重排 houses 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        houses.sort()
        prefix = [0]*(len(houses)+1)
        for i, h in enumerate(houses):
            prefix[i+1] = prefix[i]+h
        dp = [cost(prefix, 0, j) for j in range(len(houses))]
        for m in range(1, k):
            for j in reversed(range(m, len(houses))):
                for i in range(m, j+1):
                    # 2. 写入 dp[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[j] = min(dp[j], dp[i-1]+cost(prefix, i, j))
        return dp[-1]
