# LeetCode 309 · 买卖股票的最佳时机含冷冻期 / Best Time to Buy and Sell Stock with Cooldown · Medium
# 配套笔记  ../LT_0309_动态规划_买卖股票的最佳时机含冷冻期.md
# 卖出后有冷冻期，前一日卖出不能立即再买。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,0,2]] → 3
# 自测  在同一天写入多个状态时，用表格分开昨日与今日。确认每个转移依赖的是哪一天。
# 11_动态规划 / 02_状态机与股票 · 全局 #560
# https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-with-cooldown/
# 记忆化搜索、动态规划、动态规划（空间优化）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0309.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20with%20Cooldown/README.md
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
# 买卖可进行多次，卖出后须冷却一天。若按「第几天、是否持有、是否处于冷却」穷举决策树，同一状态会被反复展开。 状态可压成 $(i,j)$：从第 $i$ 天起、是否持有股票。每天可跳过；持有则可卖出并跳到 $i+2$，空仓则可买入并进入持有。记忆化后每个状态只算一次，卖出多走一天即表达冷却。 我们设计一个函数 $dfs(i, j)$，表示从第 $i$ 天开始，状态为 $j$ 时，能够获得的最大利润。其中 $j$ 的取值为 $0, 1$，分别表示当前不持有股票和持有股票。答案即为 $dfs(0, 0)$。 函数 $dfs(i, j)$ 的执行逻辑如下： 如果 $i ≥ n$，表示已经没有股票可以交易了，此时返回 $0$； 否则，我们可以选择不交易，此时 $dfs(i, j) = dfs(i + 1, j)$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0309.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20with%20Cooldown/README.md
class SolutionV1:
    def maxProfit(self, prices: list[int]) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> int:
            if i >= len(prices):
                return 0
            ans = dfs(i + 1, j)
            if j:
                # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, prices[i] + dfs(i + 2, 0))
            else:
                # 3. 样例 1 中的一步  ans=0, prices[3]=0, i=3 → ans=2。
                ans = max(ans, -prices[i] + dfs(i + 1, 1))
            return ans

        return dfs(0, 0)

# 解法 2 · 动态规划
# 方法一从末尾填了一张后缀表。同样的选择也可以从左往右写： $f[i][0/1]$ 为前 $i$ 天结束时不持有/持有的最大利润。不持有由「继续空仓」或「今日卖出」转移；持有由「继续持有」或「冷却结束后买入」转移，买入只能接 $f[i-2][0]$。 自左向右填表，答案为最后一天空仓。时间仍为 $O(n)$。 我们也可以用动态规划的方法求解。 我们定义 $f[i][j]$ 表示到第 $i$ 天，且状态为 $j$ 时，能够获得的最大利润。其中 $j$ 的取值为 $0, 1$，分别表示当前不持有股票和持有股票。初始时 $f[0][0] = 0$, $f[0][1] = -prices[0]$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 prices 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0309.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20with%20Cooldown/README.md
class SolutionV2:
    def maxProfit(self, prices: list[int]) -> int:
        n = len(prices)
        f = [[0] * 2 for _ in range(n)]
        f[0][1] = -prices[0]
        for i in range(1, n):
            # 1. 写入 f[i][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i][0] = max(f[i - 1][0], f[i - 1][1] + prices[i])
            f[i][1] = max(f[i - 1][1], f[i - 2][0] - prices[i])
        # 2. 需要交出的状态是 f[n - 1][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n - 1][0]

# 解法 3 · 动态规划（空间优化）
# 方法二中 $f[i]$ 只依赖 $i-1$ 与 $i-2$，无需整张表。用三个变量滚动「前日空仓、昨日空仓、昨日持有」，按原转移更新即可把空间降到 $O(1)$。
# f[i] 只与前两天有关，用三个变量滚动即可，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0309.Best%20Time%20to%20Buy%20and%20Sell%20Stock%20with%20Cooldown/README.md
class SolutionV3:
    def maxProfit(self, prices: list[int]) -> int:
        f, f0, f1 = 0, 0, -prices[0]
        for x in prices[1:]:
            f, f0, f1 = f0, max(f0, f1 + x), max(f1, f - x)
        return f0

Solution = SolutionV1
