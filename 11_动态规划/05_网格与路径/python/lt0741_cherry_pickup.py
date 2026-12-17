# LeetCode 741 · 摘樱桃 / Cherry Pickup · Hard
# 配套笔记  ../LT_0741_动态规划_摘樱桃.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,1,-1],[1,0,-1],[1,1,1]]] → 5
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #833
# https://leetcode.cn/problems/cherry-pickup/
# 动态规划、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0741.Cherry%20Pickup/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cherry-pickup.md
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
# 要从起点走到终点再走回，格子至多 $50$，两条路径分别搜索状态过多。同一格子的樱桃只能摘一次，分开走两次难以处理重叠。 往返等价于两人同时从起点各走 $k$ 步：步数相同则列由行决定，状态可压成 $(k,i_1,i_2)$。两人落到同一格时樱桃只加一次，障碍格不可达。 $f[k][i_1][i_2]$ 由上一步行号 $i_1$ 或 $i_1-1$、 $i_2$ 或 $i_2-1$ 转移，加上当前格的樱桃。答案为 $max(0, f[2n-2][n-1][n-1])$。 根据题目描述，玩家从 $(0, 0)$ 出发，到达 $(n-1, n-1)$ 后，又重新返回到起始点 $(0, 0)$，我们可以视为玩家两次从 $(0, 0)$ 出发，到达 $(n-1, n-1)$。 因此，我们定义 $f[k][i_1][i_2]$ 表示两次都走了 $k$ 步，分别到达 $(i_1, k-i_1)$ 和 $(i_2, k-i_2)$ 时，能够摘到的最多樱桃数。
# 时间复杂度 O(n^3)，空间复杂度 O(n^3)。其中 n 表示网格的边长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0741.Cherry%20Pickup/README.md
class SolutionV1:
    def cherryPickup(self, grid: list[list[int]]) -> int:
        n = len(grid)
        f = [[[-inf] * n for _ in range(n)] for _ in range((n << 1) - 1)]
        f[0][0][0] = grid[0][0]
        for k in range(1, (n << 1) - 1):
            for i1 in range(n):
                for i2 in range(n):
                    j1, j2 = k - i1, k - i2
                    if (
                        not 0 <= j1 < n
                        or not 0 <= j2 < n
                        or grid[i1][j1] == -1
                        or grid[i2][j2] == -1
                    ):
                        continue
                    t = grid[i1][j1]
                    if i1 != i2:
                        # 1. 样例 1 中的一步  t=1, grid[1][0]=1, i2=1 → t=2。
                        t += grid[i2][j2]
                    for x1 in range(i1 - 1, i1 + 1):
                        for x2 in range(i2 - 1, i2 + 1):
                            if x1 >= 0 and x2 >= 0:
                                # 2. 写入 f[k][i1][i2] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                                f[k][i1][i2] = max(f[k][i1][i2], f[k - 1][x1][x2] + t)
        return max(0, f[-1][-1][-1])

# 解法 2 · 递归
# Instead of thinking about one person going from the top-left to the bottom-right and then back, we can simulate two people starting from the top-left and moving simultaneously toward the bottom-right. Since both paths must eventually reach the destination, we track their positions using four variables `(r1, c1)` and `(r2, c2)`. At each step, both move either down or right, giving us 4 combinations of moves. When they land o…
# 时间: O(16 ^ n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cherry-pickup.md
class SolutionV2:
    def cherryPickup(self, grid: List[List[int]]) -> int:
        n = len(grid)
        def dfs(r1, c1, r2, c2):
            if r1 >= n or c1 >= n or r2 >= n or c2 >= n or grid[r1][c1] == -1 or grid[r2][c2] == -1:
                return -1000

            if r1 == n - 1 and r2 == n - 1 and c1 == n - 1 and c2 == n - 1:
                # 1. 需要交出的状态是 grid[r1][c1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return grid[r1][c1]

            res = dfs(r1 + 1, c1, r2 + 1, c2)
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, dfs(r1 + 1, c1, r2, c2 + 1))
            res = max(res, dfs(r1, c1 + 1, r2 + 1, c2))
            res = max(res, dfs(r1, c1 + 1, r2, c2 + 1))
            res += grid[r1][c1] + grid[r2][c2]
            res -= (grid[r1][c1] if (r1 == r2 and c1 == c2) else 0)
            return res

        return max(0, dfs(0, 0, 0, 0))

# 解法 3 · 动态规划 (自顶向下)
# The recursive solution has overlapping subproblems since the same combination of positions can be reached through different paths. By storing the results of each state `(r1, c1, r2, c2)` in a 4D memoization table, we avoid redundant calculations. This transforms the exponential time complexity into polynomial time.
# 时间: O(n ^ 4) 空间: O(n ^ 4)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/cherry-pickup.md
class SolutionV3:
    def cherryPickup(self, grid: List[List[int]]) -> int:
        n = len(grid)
        dp = [[[[float("-inf")] * n for _ in range(n)] for _ in range(n)] for _ in range(n)]

        def dfs(r1, c1, r2, c2):
            if r1 >= n or c1 >= n or r2 >= n or c2 >= n or grid[r1][c1] == -1 or grid[r2][c2] == -1:
                return -1000

            if r1 == n - 1 and r2 == n - 1 and c1 == n - 1 and c2 == n - 1:
                # 1. 需要交出的状态是 grid[r1][c1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return grid[r1][c1]

            if dp[r1][c1][r2][c2] != float("-inf"):
                # 2. 需要交出的状态是 dp[r1][c1][r2][c2]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[r1][c1][r2][c2]

            res = dfs(r1 + 1, c1, r2 + 1, c2)
            # 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, dfs(r1 + 1, c1, r2, c2 + 1))
            res = max(res, dfs(r1, c1 + 1, r2 + 1, c2))
            res = max(res, dfs(r1, c1 + 1, r2, c2 + 1))
            res += grid[r1][c1] + grid[r2][c2]
            if r1 == r2 and c1 == c2:
                res -= grid[r1][c1]

            dp[r1][c1][r2][c2] = res
            return res

        return max(0, dfs(0, 0, 0, 0))

Solution = SolutionV1
