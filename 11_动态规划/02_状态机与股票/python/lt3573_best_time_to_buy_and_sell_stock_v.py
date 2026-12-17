# LeetCode 3573 · 买卖股票的最佳时机 V / Best Time to Buy and Sell Stock V · Medium
# 配套笔记  ../LT_3573_动态规划_买卖股票的最佳时机_V.md
# 手算样例 1（参数列表 → 参考结果）  [[1,7,9,8,2],2] → 14
# 自测  在同一天写入多个状态时，用表格分开昨日与今日。确认每个转移依赖的是哪一天。
# 11_动态规划 / 02_状态机与股票 · 全局 #752
# https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-v/
# 动态规划、DFS、记忆化
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3573.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20V/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/158/b/README.md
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
# 与股票系列相同，限制最多 $k$ 笔交易，但每笔可以是普通多头或空头。状态需区分未持仓、持有多头、持有空头。 令 $f[i][j][0/1/2]$ 为前 $i$ 天、至多 $j$ 笔、三种持仓下的最大利润。开仓消耗一笔 $j$，平仓回到空仓。答案为最后一天空仓的 $f[n-1][k][0]$。 我们定义 $f[i][j][k]$ 表示在前 $i$ 天内，最多进行 $j$ 笔交易，且当前状态为 $k$ 时的最大利润。这里的状态 $k$ 有三种可能： - 若 $k = 0$，表示当前没有持有股票。 - 若 $k = 1$，表示当前持有一支股票。 - 若 $k = 2$，表示当前持有一支股票的空头。 初始时，对任意 $j \in [1, k]$，都有 $f[0][j][1] = -prices[0]$ 和 $f[0][j][2] = prices[0]$。这表示在第 0 天买入一支股票或卖出一支股票的空头。
# 时间复杂度 O(nk)，空间复杂度 O(nk)。其中 n 为数组 prices 的长度，而 k 为最大交易次数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3573.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20V/README.md
class SolutionV1:
    def maximumProfit(self, prices: list[int], k: int) -> int:
        n = len(prices)
        f = [[[0] * 3 for _ in range(k + 1)] for _ in range(n)]
        for j in range(1, k + 1):
            # 1. 样例 1 中的一步  prices[0]=1 → f[0][1][1]=-1。
            f[0][j][1] = -prices[0]
            f[0][j][2] = prices[0]
        for i in range(1, n):
            for j in range(1, k + 1):
                # 2. 写入 f[i][j][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j][0] = max(
                    f[i - 1][j][0],
                    f[i - 1][j][1] + prices[i],
                    f[i - 1][j][2] - prices[i],
                )
                # 3. 写入 f[i][j][1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j][1] = max(f[i - 1][j][1], f[i - 1][j - 1][0] - prices[i])
                f[i][j][2] = max(f[i - 1][j][2], f[i - 1][j - 1][0] + prices[i])
        # 4. 需要交出的状态是 f[n - 1][k][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n - 1][k][0]

# 解法 2 · DFS、记忆化
# 以 dfs(i - 1, j, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 如果只有普通交易，那么本题就是 188. 买卖股票的最佳时机 IV。 回顾一下，188 题中的状态定义为： - $dfs(i,j,0)$ 表示在 $prices[0]$ 到 $prices[i]$ 中完成至多 $j$ 笔交易，第 $i$ 天结束时未持有股票的最大利润。 - $dfs(i,j,1)$ 表示在 $prices[0]$ 到 $prices[i]$ 中完成至多 $j$ 笔交易，第 $i$ 天结束时持有股票的最大利润。 本题可以做空交易，也就是可以先加再减（普通交易是先减再加）。我们需要额外增加一类状态： - $dfs(i,j,2)$ 表示在 $prices[0]$ 到 $prices[i]$ 中完成至多 $j$ 笔交易，第 $i$ 天结束时处于做空中（空头状态）的最大利润。
# 交易天数 n，次数上限 k，持仓状态数固定。记忆化时间、空间均 O(nk)，递归栈 O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/158/b/README.md
class SolutionV2:
    def maximumProfit(self, prices: List[int], k: int) -> int:
        # 在 [0,i] 中完成至多 j 笔交易，第 i 天【结束时】的状态为 end_state 的情况下的最大收益
        # 0=未持有股票，1=持有股票，2=做空中
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache  # 缓存装饰器，避免重复计算 dfs 的结果（记忆化）
        def dfs(i: int, j: int, end_state: int) -> int:
            if j < 0:
                return -inf
            if i < 0:
                return -inf if end_state else 0
            p = prices[i]
            if end_state == 0:
                return max(dfs(i - 1, j, 0), dfs(i - 1, j, 1) + p, dfs(i - 1, j, 2) - p)
            if end_state == 1:
                return max(dfs(i - 1, j, 1), dfs(i - 1, j - 1, 0) - p)
            return max(dfs(i - 1, j, 2), dfs(i - 1, j - 1, 0) + p)

        ans = dfs(len(prices) - 1, k, 0)
        dfs.cache_clear()  # 防止爆内存（一般来说，状态数达到 1e6 就需要写这个）
        return ans

Solution = SolutionV1



# 解法 3 · 反转顺序实现
# 时间 O(n * k)，空间 O(k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/best-time-to-buy-and-sell-stock-v.cpp

class SolutionV3(object):
    def maximumProfit(self, prices, k):
        """
        :type prices: List[int]
        :type k: int
        :rtype: int
        """
        bought = [float("-inf")]*k
        sold = [float("-inf")]*k
        result = [0]*(k+1)
        for x in prices:
            for i in reversed(range(k)):
                result[i+1] = max(result[i+1], bought[i]+x, sold[i]-x)
                bought[i] = max(bought[i], result[i]-x)
                sold[i] = max(sold[i], result[i]+x)
        # 需要交出的状态是 result[-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return result[-1]


