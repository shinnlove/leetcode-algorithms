# LeetCode 122 · 买卖股票的最佳时机 II / Best Time to Buy and Sell Stock II · Medium
# 配套笔记  ../LT_0122_动态规划_买卖股票的最佳时机_II.md
# 允许多次交易，可累加正收益或持有状态 DP。
# 手算样例 1（参数列表 → 参考结果）  [[7,1,5,3,6,4]] → 7
# 自测  在同一天写入多个状态时，用表格分开昨日与今日。确认每个转移依赖的是哪一天。
# 11_动态规划 / 02_状态机与股票 · 全局 #71
# https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-ii/
# 贪心、动态规划、动态规划（空间优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0122.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20II/README.md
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
# 可以交易任意次，但不能同时持有。把一段上涨拆成相邻两天的差价再求和，与「谷买峰卖」得到的利润相同。 $n ≤ 3× 10^4$。因此遍历相邻两天，只累加正差价。 从第二天开始，如果当天股价大于前一天股价，则在前一天买入，当天卖出，即可获得利润。如果当天股价小于前一天股价，则不买入，不卖出。也即是说，所有上涨交易日都做买卖，所有下跌交易日都不做买卖，最终获得的利润是最大的。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0122.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20II/README.md
class SolutionV1:
    def maxProfit(self, prices: list[int]) -> int:
        return sum(max(0, b - a) for a, b in pairwise(prices))

# 解法 2 · 动态规划
# 贪心没有显式状态，不便于推广到有交易次数或冷冻期的变体。用 $f[i][0/1]$ 表示第 $i$ 天持有或不持有的最大利润，转移是继续持有、今日买入、继续空仓或今日卖出。与方法一答案相同，但状态更一般。 我们设 $f[i][j]$ 表示第 $i$ 天交易完后的最大利润，其中 $j$ 表示当前是否持有股票，持有股票时 $j=0$，不持有股票时 $j=1$。初始状态为 $f[0][0]=-prices[0]$，其余状态均为 $0$。 如果当前持有股票，那么可能是前一天就持有股票，今天什么都不做，即 $f[i][0]=f[i-1][0]$；也可能是前一天不持有股票，今天买入股票，即 $f[i][0]=f[i-1][1]-prices[i]$。 如果当前不持有股票，那么可能是前一天就不持有股票，今天什么都不做，即 $f[i][1]=f[i-1][1]$；也可能是前一天持有股票，今天卖出股票，即 $f[i][1]=f[i-1][0]+prices[i]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0122.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20II/README.md
class SolutionV2:
    def maxProfit(self, prices: list[int]) -> int:
        n = len(prices)
        f = [[0] * 2 for _ in range(n)]
        f[0][0] = -prices[0]
        for i in range(1, n):
            # 1. 写入 f[i][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i][0] = max(f[i - 1][0], f[i - 1][1] - prices[i])
            f[i][1] = max(f[i - 1][1], f[i - 1][0] + prices[i])
        # 2. 需要交出的状态是 f[n - 1][1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n - 1][1]

# 解法 3 · 动态规划（空间优化）
# 方法二第 $i$ 天只依赖第 $i-1$ 天的两个状态，两个变量滚动即可，空间降为 $O(1)$。
# 我们可以发现，在方法二中，第 i 天的状态，只与第 i-1 天的状态有关，因此我们可以只用两个变量来维护第 i-1 天的状态，从而将空间复杂度优化到 O(1)。 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0122.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20II/README.md
class SolutionV3:
    def maxProfit(self, prices: list[int]) -> int:
        n = len(prices)
        f = [-prices[0], 0]
        for i in range(1, n):
            g = [0] * 2
            g[0] = max(f[0], f[1] - prices[i])
            g[1] = max(f[1], f[0] + prices[i])
            f = g
        # 需要交出的状态是 f[1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[1]

Solution = SolutionV1
