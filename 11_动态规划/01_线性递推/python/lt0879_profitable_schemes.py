# LeetCode 879 · 盈利计划 / Profitable Schemes · Hard
# 配套笔记  ../LT_0879_动态规划_盈利计划.md
# 手算样例 1（参数列表 → 参考结果）  [5,3,[2,2],[2,3]] → 2
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1503
# https://leetcode.cn/problems/profitable-schemes/
# 记忆化搜索、动态规划、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0879.Profitable%20Schemes/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/profitable-schemes.md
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
# 每个犯罪可选或不可选，受人数与最低利润约束，方案数取模。犯罪与人数规模有限，状态可记「考虑到第 $i$ 项、已用 $j$ 人、已获利润（封顶到 $minProfit$）」。 记忆化 $dfs(i,j,k)$：不选则前进，人数够则再加选中的一支。利润封顶是为了让达到门槛后的状态合并。边界在物品用尽时看 $k$ 是否已达门槛。
# 时间复杂度 O(mn minProfit)，空间复杂度 O(mn minProfit)。其中 m 和 n 分别为工作的数量和员工的数量，而 minProfit 为至少产生的利润。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0879.Profitable%20Schemes/README.md
class SolutionV1:
    def profitableSchemes(
        self, n: int, minProfit: int, group: list[int], profit: list[int]
    ) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int, k: int) -> int:
            if i >= len(group):
                return 1 if k == minProfit else 0
            ans = dfs(i + 1, j, k)
            if j + group[i] <= n:
                # 2. 样例 1 中的一步  ans=0, i=1, j=0 → ans=1。
                ans += dfs(i + 1, j + group[i], min(k + profit[i], minProfit))
            return ans % (10**9 + 7)

        return dfs(0, 0, 0)

# 解法 2 · 动态规划
# 推演 f[i][j][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 同一三维状态可按物品下标递推，避免递归。 $f[i][j][k]$ 表示前 $i$ 项、人数 $j$、利润至少 $k$ 的方案数。 不选抄上一件，选则从 $f[i-1][j-x][max(0,k-p)]$ 转移。空方案在利润 $0$ 处为 $1$。答案为 $f[m][n][minProfit]$。
# 时间复杂度 O(mn minProfit)，空间复杂度 O(mn minProfit)。其中 m 和 n 分别为工作的数量和员工的数量，而 minProfit 为至少产生的利润。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0879.Profitable%20Schemes/README.md
class SolutionV2:
    def profitableSchemes(
        self, n: int, minProfit: int, group: list[int], profit: list[int]
    ) -> int:
        mod = 10**9 + 7
        m = len(group)
        f = [[[0] * (minProfit + 1) for _ in range(n + 1)] for _ in range(m + 1)]
        for j in range(n + 1):
            f[0][j][0] = 1
        for i, (x, p) in enumerate(zip(group, profit), 1):
            for j in range(n + 1):
                for k in range(minProfit + 1):
                    f[i][j][k] = f[i - 1][j][k]
                    if j >= x:
                        # 写入 f[i][j][k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j][k] = (f[i][j][k] + f[i - 1][j - x][max(0, k - p)]) % mod
        return f[m][n][minProfit]

# 解法 3 · 动态规划 (自顶向下)
# 以 dfs(i, n, p) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# The recursive solution has overlapping subproblems because the same state (crime index, remaining members, current profit) can be reached through different paths. By memoizing results, we avoid redundant computation. We also cap profit at `minProfit` since any profit beyond the threshold is equivalent for counting purposes.
# 时间: O(N * m * n) 空间: O(N * m * n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/profitable-schemes.md
class SolutionV3:
    def profitableSchemes(self, n: int, minProfit: int, group: List[int], profit: List[int]) -> int:
        mod = 10**9 + 7
        dp = {}

        def dfs(i, n, p):
            if i == len(group):
                return 1 if p >= minProfit else 0
            if (i, n, p) in dp:
                # 需要交出的状态是 dp[(i, n, p)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[(i, n, p)]

            res = dfs(i + 1, n, p)
            if n - group[i] >= 0:
                nxtP = min(p + profit[i], minProfit)
                res = (res + dfs(i + 1, n - group[i], nxtP)) % mod

            dp[(i, n, p)] = res
            return res

        return dfs(0, n, 0)

Solution = SolutionV1
