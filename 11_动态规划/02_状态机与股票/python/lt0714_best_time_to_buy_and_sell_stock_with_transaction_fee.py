# LeetCode 714 · 买卖股票的最佳时机含手续费 / Best Time to Buy and Sell Stock with Transaction Fee · Medium
# 配套笔记  ../LT_0714_动态规划_买卖股票的最佳时机含手续费.md
# 卖出时增加手续费约束。
# 手算样例 1（参数列表 → 参考结果）  [[1,3,2,8,4,9],2] → 8
# 自测  在同一天写入多个状态时，用表格分开昨日与今日。确认每个转移依赖的是哪一天。
# 11_动态规划 / 02_状态机与股票 · 全局 #196
# https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/
# 记忆化搜索、动态规划、动态规划（空间优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0714.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20with%20Transaction%20Fee/README.md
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
# 可多次买卖，每次完整交易扣除手续费 $fee$。天数可达 $5× 10^4$，按交易次数展开递归而不记忆，状态会重复计算。 某一天只需区分「持有 / 未持有」：未持有时可买入或跳过，持有时可卖出（扣费）或继续持有。从第 $i$ 天、状态 $j$ 出发的最优利润只依赖这两个后继。 定义 $dfs(i,j)$ 并记忆化，边界为天数用尽时利润为 $0$，答案为 $dfs(0,0)$。状态数 $O(n)$，每个常数转移。 我们设计一个函数 $dfs(i, j)$，表示从第 $i$ 天开始，状态为 $j$ 时，能够获得的最大利润。其中 $j$ 的取值为 $0, 1$，分别表示当前不持有股票和持有股票。答案即为 $dfs(0, 0)$。 函数 $dfs(i, j)$ 的执行逻辑如下： 如果 $i ≥ n$，那么没有股票可以交易了，此时返回 $0$； 否则，我们可以选择不交易，此时 $dfs(i, j) = dfs(i + 1, j)$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0714.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20with%20Transaction%20Fee/README.md
class SolutionV1:
    def maxProfit(self, prices: list[int], fee: int) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> int:
            if i >= len(prices):
                return 0
            # 2. 样例 1 中的一步  i=4, j=1 → ans=7。
            ans = dfs(i + 1, j)
            if j:
                # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, prices[i] + dfs(i + 1, 0) - fee)
            else:
                ans = max(ans, -prices[i] + dfs(i + 1, 1))
            return ans

        return dfs(0, 0)

# 解法 2 · 动态规划
# 方法一从末尾填了一张后缀表。同样的选择也可以从左往右写： $f[i][0/1]$ 为前 $i$ 天结束时未持有 / 持有的最大利润。未持有由「继续空仓」或「今日卖出并扣费」转移；持有由「继续持有」或「今日买入」转移。 自左向右填表，答案为最后一天空仓。时间仍为 $O(n)$。 我们定义 $f[i][j]$ 表示到第 $i$ 天，且状态为 $j$ 时，能够获得的最大利润。其中 $j$ 的取值为 $0, 1$，分别表示当前不持有股票和持有股票。初始时 $f[0][0] = 0$, $f[0][1] = -prices[0]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0714.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20with%20Transaction%20Fee/README.md
class SolutionV2:
    def maxProfit(self, prices: list[int], fee: int) -> int:
        n = len(prices)
        f = [[0] * 2 for _ in range(n)]
        f[0][1] = -prices[0]
        for i in range(1, n):
            # 1. 写入 f[i][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i][0] = max(f[i - 1][0], f[i - 1][1] + prices[i] - fee)
            f[i][1] = max(f[i - 1][1], f[i - 1][0] - prices[i])
        # 2. 需要交出的状态是 f[n - 1][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n - 1][0]

# 解法 3 · 动态规划（空间优化）
# 方法二的第 $i$ 天只引用第 $i-1$ 天的两个值，整表没有必要保留。 用 $f_0,f_1$ 滚动，按从左到右的顺序更新，空间降为 $O(1)$。注意同一天内先算出新的未持有利润再算持有，以免用到已覆盖的旧值；代码里用并行赋值保证读到的是更新前的一对。
# f[i] 只与上一天有关，用两个变量滚动即可，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0714.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20with%20Transaction%20Fee/README.md
class SolutionV3:
    def maxProfit(self, prices: list[int], fee: int) -> int:
        f0, f1 = 0, -prices[0]
        for x in prices[1:]:
            f0, f1 = max(f0, f1 + x - fee), max(f1, f0 - x)
        return f0

Solution = SolutionV1
