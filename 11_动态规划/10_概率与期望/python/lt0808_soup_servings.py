# LeetCode 808 · 分汤 / Soup Servings · Medium
# 配套笔记  ../LT_0808_动态规划_分汤.md
# 手算样例 1（参数列表 → 参考结果）  [50] → 0.625
# 自测  先列出下一步所有可能分支及各自概率，再检查终止状态是否还会产生后续贡献。
# 11_动态规划 / 10_概率与期望 · 全局 #994
# https://leetcode.cn/problems/soup-servings/
# 记忆化搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0808.Soup%20Servings/README.md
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

# 解法 1 · 记忆化搜索
# 以 dfs(i - 4, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 四种操作等概率减少汤量，求 A 先倒完的概率（同时倒完计 $1/2$）。 $n$ 可达 $10^9$，按毫升逐步模拟不可行；注意到每次至少减少 $25\,ml$，可把状态缩到 $⌈ n/25⌉$ 的格点。 记忆化搜索 $dfs(i,j)$ 表示剩余 $(i,j)$ 份时的概率，边界按谁先耗尽返回 $1$、 $0$ 或 $1/2$。 $n$ 很大时 A 几乎必然先空，代码在 $n>4800$ 时直接返回 $1$，避免状态爆炸。 在这道题中，由于每次操作都是 $25$ 的倍数，因此，我们可以将每 $25ml$ 的汤视为一份。这样就能将数据规模缩小到 $≤ft ⌈ \frac{n}{25} \right ⌉$。 我们设计一个函数 $dfs(i, j)$，表示当前剩余 $i$ 份汤 $A$ 和 $j$ 份汤 $B$ 的结果概率。
# 时间复杂度 O(C^2)，空间复杂度 O(C^2)。本题中 C=200。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0808.Soup%20Servings/README.md
class SolutionV1:
    def soupServings(self, n: int) -> float:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> float:
            if i <= 0 and j <= 0:
                return 0.5
            if i <= 0:
                return 1
            if j <= 0:
                return 0
            return 0.25 * (
                dfs(i - 4, j)
                + dfs(i - 3, j - 1)
                + dfs(i - 2, j - 2)
                + dfs(i - 1, j - 3)
            )

        return 1 if n > 4800 else dfs((n + 24) // 25, (n + 24) // 25)

Solution = SolutionV1



# 解法 2 · 动态规划
# 时间 O(1)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/soup-servings.cpp
# Time:  O(1)
# Space: O(1)

class SolutionV2(object):
    def soupServings(self, N):
        """
        :type N: int
        :rtype: float
        """
        def dp(a, b, lookup):
            if (a, b) in lookup:
                # 需要交出的状态是 lookup[a, b]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return lookup[a, b]
            if a <= 0 and b <= 0:
                return 0.5
            if a <= 0:
                return 1.0
            if b <= 0:
                return 0.0
            lookup[a, b] = 0.25 * (dp(a-4, b, lookup) +
                                   dp(a-3, b-1, lookup) +
                                   dp(a-2, b-2, lookup) +
                                   dp(a-1, b-3, lookup))
            return lookup[a, b]

        if N >= 4800:
            return 1.0
        lookup = {}
        N = (N+24)//25
        return dp(N, N, lookup)


# 解法 3 · 记忆化与哈希计数
# 这个题是个简单的记忆化搜索问题。 使用solve(A, B)函数表示当A, B分别是两者的数量的时候，A先倒完的概率，加上A和B同时倒完的概率*0.5。同时使用memo来保存这个结果。 if A <= 0 and B > 0: return 1 // A先倒完，结果是1 if A <= 0 and B <= 0: return 0.5 // A和B同时倒完，结果是题目设定的0.5 if A > 0 and B <= 0: return 0 // B先倒完，结果是0 由于四个操作发生的概率是相等的，所以，当A,B同时剩余的时候，其结果是4个操作获得概率的平均数。 另外就是题目给了提示，B没有每次倒100的情况，所以，A先倒完的概率更大。当N很大的时候，我们会做很多次操作，最后肯定是A先结束。题目要求小数点后6位，所以当N > 5600 直接 return 1.0。 另外在测试中发现，如果把(A,B)是否在记忆化数组中放到所有判断的前面，速度会加快。
# 时间复杂度是O(N^2)，空间复杂度是O(N^2).
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/808.%20Soup%20Servings%20%E5%88%86%E6%B1%A4.md
class SolutionV3:
    def soupServings(self, N):
        """
        :type N: int
        :rtype: float
        """
        self.memo = dict()
        if N > 5600: return 1.0
        return self.solve(N, N)
    
    def solve(self, A, B):
        if (A, B) in self.memo:
            return self.memo[(A, B)]
        if A <= 0 and B > 0: return 1
        if A <= 0 and B <= 0: return 0.5
        if A > 0 and B <= 0: return 0
        prob = 0.25 * (self.solve(A - 100, B) + self.solve(A - 75, B - 25)
                       + self.solve(A - 50, B - 50) + self.solve(A - 25, B - 75))
        self.memo[(A, B)] = prob
        return prob
