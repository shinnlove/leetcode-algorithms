# LeetCode 1000 · 合并石头的最低成本 / Minimum Cost to Merge Stones · Hard
# 配套笔记  ../LT_1000_动态规划_合并石头的最低成本.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,4,1],2] → 20
# 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
# 11_动态规划 / 07_区间与树形DP · 全局 #821
# https://leetcode.cn/problems/minimum-cost-to-merge-stones/
# 动态规划（区间 DP）+ 前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1000.Minimum%20Cost%20to%20Merge%20Stones/README.md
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

# 解法 1 · 动态规划（区间 DP）+ 前缀和
# 枚举所有合并顺序可以给出答案，但 $n ≤ 30$ 时合法划分的数量随区间长度迅速增长，无法在时限内穷尽。任意一次操作只作用于连续 $K$ 堆，因此真正决定代价的是「某一段最终并成若干堆」这一子问题，而同一区间会被许多顺序重复计算。 注意到每次把 $K$ 堆合成一堆，堆数减少 $K-1$，故仅当 $(n-1)\bmod (K-1)=0$ 时才能并成一堆，否则直接返回 $-1$。可行时，将 $[i,j]$ 并成 $k$ 堆，等价于先把某一前缀并成 $1$ 堆、后缀并成 $k-1$ 堆；若要并成 $1$ 堆，则须先得到 $K$ 堆再付出该区间石子总和。 为此按区间长度递推 $f[i][j][k]$，并用前缀和 $s$ 在 $O(1)$ 内取出区间和。枚举断点 $h$ 时只取左段的 $f[i][h][1]$，与「一次只能合并连续堆」的约束一致，最终答案为 $f[1][n][1]$。 我们不妨记题目中的 $k$ 为 $K$，石头的堆数为 $n$。
# 时间复杂度 O(n^3k)，空间复杂度 O(n^2k)。其中 n 为石头的堆数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1000.Minimum%20Cost%20to%20Merge%20Stones/README.md
class SolutionV1:
    def mergeStones(self, stones: list[int], K: int) -> int:
        n = len(stones)
        if (n - 1) % (K - 1):
            return -1
        s = list(accumulate(stones, initial=0))
        f = [[[inf] * (K + 1) for _ in range(n + 1)] for _ in range(n + 1)]
        for i in range(1, n + 1):
            f[i][i][1] = 0
        for l in range(2, n + 1):
            for i in range(1, n - l + 2):
                # 1. 样例 1 中的一步  i=1, l=2 → j=2。
                j = i + l - 1
                for k in range(1, K + 1):
                    for h in range(i, j):
                        # 2. 写入 f[i][j][k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j][k] = min(f[i][j][k], f[i][h][1] + f[h + 1][j][k - 1])
                f[i][j][1] = f[i][j][K] + s[j] - s[i - 1]
        # 3. 需要交出的状态是 f[1][n][1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[1][n][1]

Solution = SolutionV1



# 解法 2 · 动态规划、前缀和
# 时间 O(n^3 / k)，空间 O(n^2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-cost-to-merge-stones.cpp
# Time:  O(n^3 / k)
# Space: O(n^2)

class SolutionV2(object):
    def mergeStones(self, stones, K):
        """
        :type stones: List[int]
        :type K: int
        :rtype: int
        """
        if (len(stones)-1) % (K-1):
            return -1
        prefix = [0]
        for x in stones:
            prefix.append(prefix[-1]+x)
        dp = [[0]*len(stones) for _ in range(len(stones))]
        for l in range(K-1, len(stones)):
            for i in range(len(stones)-l):
                # 1. 写入 dp[i][i+l] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i][i+l] = min(dp[i][j]+dp[j+1][i+l] for j in range(i, i+l, K-1))
                if l % (K-1) == 0:
                    dp[i][i+l] += prefix[i+l+1] - prefix[i]
        # 2. 需要交出的状态是 dp[0][len(stones)-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[0][len(stones)-1]
