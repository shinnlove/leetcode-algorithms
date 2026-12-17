# LeetCode 983 · 最低票价 / Minimum Cost For Tickets · Medium
# 配套笔记  ../LT_0983_动态规划_最低票价.md
# 按日期选择一日七日三十日票。
# 手算样例 1（参数列表 → 参考结果）  [[1,4,6,7,8,20],[2,7,15]] → 11
# 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
# 11_动态规划 / 08_区间选择与分段 · 全局 #346
# https://leetcode.cn/problems/minimum-cost-for-tickets/
# 记忆化搜索 + 二分查找、动态规划、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0983.Minimum%20Cost%20For%20Tickets/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-for-tickets.md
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

# 解法 1 · 记忆化搜索 + 二分查找
# 出行日必须被 $1/7/30$ 日票覆盖，求最少花费。在第 $i$ 次出行买哪种票，下一次未覆盖的出行可用二分定位。 $dfs(i)$ 对三种票取最小，出行次数 $≤ 365$，记忆化即可。 我们定义一个函数 $dfs(i)$，表示从第 $i$ 次出行开始到最后一次出行结束所需的最小花费。那么答案为 $dfs(0)$。 函数 $dfs(i)$ 的执行过程如下： - 如果 $i ≥ n$，表示所有出行已经结束，返回 $0$； - 否则，我们需要考虑三种购买方式，分别是购买 $1$ 天通行证、购买 $7$ 天通行证和购买 $30$ 天通行证。我们分别计算这三种购买方式的花费，并且利用二分查找，找到下一次出行的下标 $j$，然后递归调用 $dfs(j)$，最后返回这三种购买方式的最小花费。 为了避免重复计算，我们使用记忆化搜索，将已经计算过的结果保存起来。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 表示出行的次数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0983.Minimum%20Cost%20For%20Tickets/README.md
class SolutionV1:
    def mincostTickets(self, days: list[int], costs: list[int]) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int) -> int:
            if i >= n:
                return 0
            ans = inf
            for c, v in zip(costs, valid):
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                j = bisect_left(days, days[i] + v)
                # 2. ans 是滚动维护的历史最小值。新候选 c + dfs(j) 不能改进时保留原值。
                ans = min(ans, c + dfs(j))
            return ans

        n = len(days)
        valid = [1, 7, 30]
        return dfs(0)

# 解法 2 · 动态规划
# 按出行下标搜索需要二分。也可按日历日递推： $f[i]$ 为到第 $i$ 天的最少花费，非出行日等于 $f[i-1]$，出行日则在三种票的起点取 $min$。日期上界为 $365$。 我们不妨记 $days$ 数组中的最后一天为 $m$，那么我们可以定义一个长度为 $m + 1$ 的数组 $f$，其中 $f[i]$ 表示从第 $1$ 天到第 $i$ 天的最小花费。 我们可以按照 $days$ 数组中的日期递增的顺序，从第 $1$ 天开始，依次计算 $f[i]$ 的值。如果第 $i$ 天是出行的日期，那么我们可以考虑三种购买方式，分别是购买 $1$ 天通行证、购买 $7$ 天通行证和购买 $30$ 天通行证。我们分别计算这三种购买方式的花费，并且取这三种购买方式的最小花费作为 $f[i]$ 的值。如果第 $i$ 天不是出行的日期，那么 $f[i] = f[i - 1]$。 最终答案为 $f[m]$。
# 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 表示出行的最后一天。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0983.Minimum%20Cost%20For%20Tickets/README.md
class SolutionV2:
    def mincostTickets(self, days: list[int], costs: list[int]) -> int:
        m = days[-1]
        f = [0] * (m + 1)
        valid = [1, 7, 30]
        j = 0
        for i in range(1, m + 1):
            if i == days[j]:
                f[i] = inf
                for c, v in zip(costs, valid):
                    # 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = min(f[i], f[max(0, i - v)] + c)
                j += 1
            else:
                f[i] = f[i - 1]
        # 2. 需要交出的状态是 f[m]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[m]

# 解法 3 · 递归
# We need to cover all travel days with the minimum cost using 1-day, 7-day, or 30-day passes. At each travel day, we have three choices: buy a 1-day pass (covers today), buy a 7-day pass (covers 7 days starting today), or buy a 30-day pass (covers 30 days starting today). We try all possibilities recursively and pick the minimum cost.
# 时间: O(3 ^ n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-for-tickets.md
class SolutionV3:
    def mincostTickets(self, days: List[int], costs: List[int]) -> int:
        n = len(days)

        def dfs(i):
            if i == n:
                return 0

            res = costs[0] + dfs(i + 1)
            j = i
            while j < n and days[j] < days[i] + 7:
                j += 1
            # 1. res 是滚动维护的历史最小值。新候选 costs[1] + dfs(j) 不能改进时保留原值。
            res = min(res, costs[1] + dfs(j))

            j = i
            while j < n and days[j] < days[i] + 30:
                j += 1
            # 2. res 是滚动维护的历史最小值。新候选 costs[2] + dfs(j) 不能改进时保留原值。
            res = min(res, costs[2] + dfs(j))

            return res

        return dfs(0)

Solution = SolutionV1
