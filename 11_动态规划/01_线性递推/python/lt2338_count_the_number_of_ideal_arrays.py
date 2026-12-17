# LeetCode 2338 · 统计理想数组的数目 / Count the Number of Ideal Arrays · Hard
# 配套笔记  ../LT_2338_动态规划_统计理想数组的数目.md
# 手算样例 1（参数列表 → 参考结果）  [2,5] → 10
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1871
# https://leetcode.cn/problems/count-the-number-of-ideal-arrays/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2338.Count%20the%20Number%20of%20Ideal%20Arrays/README.md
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
# 理想数组要求后项是前项的整数倍。 $n$ 与 $maxValue$ 均可达 $10^4$，不能枚举数组。一条严格倍增链的长度不超过 $log maxValue$。 先统计以 $i$ 结尾、含 $j$ 个不同值的链数 $f[i][j]$，再把长度为 $j$ 的链用隔板法扩成 $n$ 位，乘组合数 $c_{n-1}^{j-1}$。组合数按行递推，链长上限取 $16$。
# 时间复杂度 O(m log^2 m)，空间复杂度 O(m log m)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2338.Count%20the%20Number%20of%20Ideal%20Arrays/README.md
class SolutionV1:
    def idealArrays(self, n: int, maxValue: int) -> int:
        c = [[0] * 16 for _ in range(n)]
        mod = 10**9 + 7
        for i in range(n):
            for j in range(min(16, i + 1)):
                # 样例 1 中的一步  j=0, c[-1][0]=0, i=0 → c[0][0]=1。
                c[i][j] = 1 if j == 0 else (c[i - 1][j] + c[i - 1][j - 1]) % mod
        f = [[0] * 16 for _ in range(maxValue + 1)]
        for i in range(1, maxValue + 1):
            f[i][1] = 1
        for j in range(1, 15):
            for i in range(1, maxValue + 1):
                k = 2
                while k * i <= maxValue:
                    f[k * i][j + 1] = (f[k * i][j + 1] + f[i][j]) % mod
                    k += 1
        ans = 0
        for i in range(1, maxValue + 1):
            for j in range(1, 16):
                ans = (ans + f[i][j] * c[-1][j - 1]) % mod
        return ans

Solution = SolutionV1



# 解法 2 · 动态规划, 组合计数
# 时间 O(n * mlogm)，空间 O(n + m)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-the-number-of-ideal-arrays.cpp
import collections
class SolutionV2(object):
    def idealArrays(self, n, maxValue):
        """
        :type n: int
        :type maxValue: int
        :rtype: int
        """
        MOD = 10**9+7
        fact, inv, inv_fact = [[1]*2 for _ in range(3)]
        def nCr(n, k):
            while len(inv) <= n:  # lazy initialization
                fact.append(fact[-1]*len(inv) % MOD)
                inv.append(inv[MOD%len(inv)]*(MOD-MOD//len(inv)) % MOD)  # https://cp-algorithms.com/algebra/module-inverse.html
                inv_fact.append(inv_fact[-1]*inv[-1] % MOD)
            return (fact[n]*inv_fact[n-k] % MOD) * inv_fact[k] % MOD

        result = 0
        dp = collections.Counter(range(1, maxValue+1))
        for i in range(n): 
            new_dp = collections.Counter()
            total = 0
            for x, c in dp.items():
                total = (total+c)%MOD
                for y in range(x+x, maxValue+1, x): 
                    new_dp[y] += c
            result = (result+total*nCr(n-1, i))%MOD
            dp = new_dp
        return result
