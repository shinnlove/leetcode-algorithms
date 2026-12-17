# LeetCode 1691 · 堆叠长方体的最大高度 / Maximum Height by Stacking Cuboids  · Hard
# 配套笔记  ../LT_1691_动态规划_堆叠长方体的最大高度.md
# 手算样例 1（参数列表 → 参考结果）  [[[50,45,20],[95,37,53],[45,23,12]]] → 190
# 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
# 11_动态规划 / 03_子序列与字符串 · 全局 #1047
# https://leetcode.cn/problems/maximum-height-by-stacking-cuboids/
# 排序 + 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1691.Maximum%20Height%20by%20Stacking%20Cuboids/README.md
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

# 解法 1 · 排序 + 动态规划
# 可旋转长方体，堆叠要求三维都不超过下方。把每条棱排序成「长 $≤$ 宽 $≤$ 高」后，合法堆叠高度最大，再对长方体整体排序。 $n$ 很小，用 $f[i]$ 表示以 $i$ 为底的最大高度，枚举可放在其上的 $j$（宽、高也不超过），转移 $f[i]=max f[j]+h_i$。 根据题目描述，长方体 $j$ 能够放在长方体 $i$ 上，当且仅当长方体 $j$ 的“长、宽、高”分别小于等于长方体 $i$ 的“长、宽、高”。 本题允许我们旋转长方体，意味着我们可以选择长方体的任意一边作为长方体的“高”。对于任意一种合法的堆叠，如果我们把里面每个长方体都旋转至“长 <= 宽 <= 高”，堆叠仍然是合法的，并且能够保证堆叠的高度最大化。 因此，我们可以把所有长方体的边长进行排序，使得每个长方体满足“长 <= 宽 <= 高”。然后将每个长方体升序排列。 接下来，我们可以使用动态规划的方法求解本题。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为长方体的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1691.Maximum%20Height%20by%20Stacking%20Cuboids/README.md
class SolutionV1:
    def maxHeight(self, cuboids: list[list[int]]) -> int:
        for c in cuboids:
            # 1. 直接重排 c 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            c.sort()
        cuboids.sort()
        n = len(cuboids)
        # 2. 样例 1 中的一步  n=3 → f=[0,0,0]。
        f = [0] * n
        for i in range(n):
            for j in range(i):
                if cuboids[j][1] <= cuboids[i][1] and cuboids[j][2] <= cuboids[i][2]:
                    # 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = max(f[i], f[j])
            f[i] += cuboids[i][2]
        return max(f)

Solution = SolutionV1



# 解法 2 · 动态规划、排序
# 时间 O(n^2)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-height-by-stacking-cuboids.cpp
# Time:  O(n^2)
# Space: O(n)
    
class SolutionV2(object):
    def maxHeight(self, cuboids):
        """
        :type cuboids: List[List[int]]
        :rtype: int
        """
        for cuboid in cuboids:
            # 1. 直接重排 cuboid 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            cuboid.sort()
        cuboids.append([0, 0, 0])
        # 2. 直接重排 cuboids 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        cuboids.sort()
        dp = [0]*len(cuboids)
        for i in range(1, len(cuboids)):
            for j in range(i):
                if all(cuboids[j][k] <= cuboids[i][k] for k in range(3)):
                    # 3. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i] = max(dp[i], dp[j]+cuboids[i][2])
        return max(dp)
