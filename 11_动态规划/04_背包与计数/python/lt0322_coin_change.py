# LeetCode 322 · 零钱兑换 / Coin Change · Medium
# 配套笔记  ../LT_0322_动态规划_零钱兑换.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,5],11] → 3
# 自测  金额 0 需要 0 枚，无法凑出的金额才返回 −1。[1,3,4] 凑 6 时贪心选 4 会多用一枚。
# 11_动态规划 / 04_背包与计数 · 全局 #38
# https://leetcode.cn/problems/coin-change/
# 动态规划(完全背包)、动态规划优化、在可达金额图中分层 BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0322.Coin%20Change/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/coin-change.md
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 动态规划(完全背包)
# 每种硬币可用任意多次，求凑出 $amount$ 的最少枚数。完全背包：物品为硬币、容量为金额。若 DFS 搜索组合，金额较大时重复子问题多。 定义 $f[i][j]$ 为用前 $i$ 种硬币凑 $j$ 的最少枚数。不选第 $i$ 种则继承 $f[i-1][j]$；若 $j≥ x$ 则可从 $f[i][j-x]$ 再加一枚。 $f[0][0]=0$，其余为无穷，无法凑出返回 $-1$。 我们定义 $f[i][j]$ 表示使用前 $i$ 种硬币，凑出金额 $j$ 的最少硬币数。初始时 $f[0][0] = 0$，其余位置的值均为正无穷。 我们可以枚举使用的最后一枚硬币的数量 $k$，那么有： $$ f[i][j] = min(f[i - 1][j], f[i - 1][j - x] + 1, …, f[i - 1][j - k × x] + k) $$ 其中 $x$ 表示第 $i$ 种硬币的面值。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别为硬币的种类数和总金额。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0322.Coin%20Change/README.md
class SolutionV1:
    def coinChange(self, coins: list[int], amount: int) -> int:
        m, n = len(coins), amount
        f = [[inf] * (n + 1) for _ in range(m + 1)]
        f[0][0] = 0
        for i, x in enumerate(coins, 1):
            for j in range(n + 1):
                # 1. 样例 1 中的一步  j=0, f[0][0]=0, i=1 → f[1][0]=0。
                f[i][j] = f[i - 1][j]
                if j >= x:
                    # 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = min(f[i][j], f[i][j - x] + 1)
        return -1 if f[m][n] >= inf else f[m][n]

# 解法 2 · 动态规划优化
# 推演 f[j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一中 $f[i][j]$ 只读 $f[i-1][j]$ 与 $f[i][j-x]$。压成一维后内层对金额递增，使 $f[j-x]$ 已含本枚硬币。空间降为 $O(amount)$，转移不变。 相似题目： - 279. 完全平方数
# 我们注意到 f[i][j] 只与 f[i - 1][j] 和 f[i][j - x] 有关，因此我们可以将二维数组优化为一维数组，空间复杂度降为 O(n)。时间复杂度仍为 O(mn)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0322.Coin%20Change/README.md
class SolutionV2:
    def coinChange(self, coins: list[int], amount: int) -> int:
        n = amount
        f = [0] + [inf] * n
        for x in coins:
            for j in range(x, n + 1):
                # 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[j] = min(f[j], f[j - x] + 1)
        return -1 if f[n] >= inf else f[n]

# 解法 3 · 在可达金额图中分层 BFS
# Think of each amount as a node in a graph. - From a current amount `x`, you can go to `x + coin` for every coin. - Each edge represents using one coin. - We want the minimum number of coins, which means the shortest path from `0` to `amount`. This makes the problem a shortest path in an unweighted graph, so Breadth First Search (BFS) is a natural fit. BFS explores level by level: - Level 1 → amounts reachable using 1 coin -…
# 时间: O(n * t) 空间: O(t)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/coin-change.md
class SolutionV3:
    def coinChange(self, coins: List[int], amount: int) -> int:
        if amount == 0:
            return 0

        q = deque([0])
        seen = [False] * (amount + 1)
        seen[0] = True
        res = 0

        while q:
            # 本轮对 res 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            res += 1
            for _ in range(len(q)):
                cur = q.popleft()
                for coin in coins:
                    nxt = cur + coin
                    if nxt == amount:
                        return res
                    if nxt > amount or seen[nxt]:
                        continue
                    seen[nxt] = True
                    q.append(nxt)

        return -1

Solution = SolutionV1
