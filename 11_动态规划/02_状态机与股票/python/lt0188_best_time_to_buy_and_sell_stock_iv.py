# LeetCode 188 · 买卖股票的最佳时机 IV / Best Time to Buy and Sell Stock IV · Hard
# 配套笔记  ../LT_0188_动态规划_买卖股票的最佳时机_IV.md
# 推广到 K 次，K 足够大时退化无限次。
# 手算样例 1（参数列表 → 参考结果）  [2,[2,4,1]] → 2
# 自测  在同一天写入多个状态时，用表格分开昨日与今日。确认每个转移依赖的是哪一天。
# 11_动态规划 / 02_状态机与股票 · 全局 #192
# https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-iv/
# 记忆化搜索、动态规划、动态规划（空间优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0188.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20IV/README.md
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
# 最多 $k$ 笔交易，是「至多两笔」的一般化。 $n≤ 1000$、 $k≤ 100$，三维状态可以接受。 $dfs(i,j,hold)$：从第 $i$ 天起、还剩 $j$ 次买入机会、当前是否持有。不操作总是合法；持有则可卖出（买入次数不变）；空仓且还有次数则可买入并消耗一次。记忆化避免重复的 $(i,j,hold)$。 我们设计一个函数 $dfs(i, j, k)$，表示从第 $i$ 天开始，最多完成 $j$ 笔交易，以及当前持有股票的状态为 $k$（不持有股票用 $0$ 表示，持有股票用 $1$ 表示）时，所能获得的最大利润。答案即为 $dfs(0, k, 0)$。 函数 $dfs(i, j, k)$ 的执行逻辑如下：
# 时间复杂度 O(nk)，空间复杂度 O(nk)。其中 n 和 k 分别为数组 prices 的长度和 k 的值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0188.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20IV/README.md
class SolutionV1:
    def maxProfit(self, k: int, prices: list[int]) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int, k: int) -> int:
            if i >= len(prices):
                return 0
            # 2. 样例 1 中的一步  i=1, j=1, k=1 → ans=1。
            ans = dfs(i + 1, j, k)
            if k:
                # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, prices[i] + dfs(i + 1, j, 0))
            elif j:
                ans = max(ans, -prices[i] + dfs(i + 1, j - 1, 1))
            return ans

        return dfs(0, k, 0)

# 解法 2 · 动态规划
# 方法一是递归记忆化。改成自底向上： $f[i][j][0/1]$ 表示到第 $i$ 天、已买入 $j$ 次、是否持有的最大利润。第 $0$ 天买入记为 $-prices[0]$，之后按「卖出 / 继续空仓 / 买入 / 继续持有」转移，与搜索同一状态空间。 我们也可以使用动态规划的方法，定义 $f[i][j][k]$ 表示到第 $i$ 天时，最多交易 $j$ 次（这里我们规定交易次数等于买入次数），且当前持有股票的状态为 $k$ 时，所能获得的最大利润。初始时 $f[i][j][k]=0$。答案即为 $f[n - 1][k][0]$。 当 $i = 0$ 时，股票价格为 $prices[0]$，那么对任意 $j \in [1, k]$，我们有 $f[0][j][1] = -prices[0]$，表示第 $0$ 天买入股票，此时利润为 $-prices[0]$。
# 时间复杂度 O(nk)，空间复杂度 O(nk)。其中 n 和 k 分别为数组 prices 的长度和 k 的值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0188.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20IV/README.md
class SolutionV2:
    def maxProfit(self, k: int, prices: list[int]) -> int:
        n = len(prices)
        f = [[[0] * 2 for _ in range(k + 1)] for _ in range(n)]
        for j in range(1, k + 1):
            f[0][j][1] = -prices[0]
        for i, x in enumerate(prices[1:], 1):
            for j in range(1, k + 1):
                # 1. 写入 f[i][j][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j][0] = max(f[i - 1][j][1] + x, f[i - 1][j][0])
                f[i][j][1] = max(f[i - 1][j - 1][0] - x, f[i - 1][j][1])
        # 2. 需要交出的状态是 f[n - 1][k][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n - 1][k][0]

# 解法 3 · 动态规划（空间优化）
# 方法二第 $i$ 天只依赖第 $i-1$ 天，去掉天数维，用 $O(k)$ 的 $f[j][2]$ 滚动即可。
# f[i][j][k] 只与上一天有关，去掉第一维后用 f[k+1][2] 滚动即可，空间复杂度 O(k)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0188.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20IV/README.md
class SolutionV3:
    def maxProfit(self, k: int, prices: list[int]) -> int:
        f = [[0] * 2 for _ in range(k + 1)]
        for j in range(1, k + 1):
            f[j][1] = -prices[0]
        for x in prices[1:]:
            for j in range(k, 0, -1):
                # 1. 写入 f[j][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[j][0] = max(f[j][1] + x, f[j][0])
                f[j][1] = max(f[j - 1][0] - x, f[j][1])
        # 2. 需要交出的状态是 f[k][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[k][0]

Solution = SolutionV1
