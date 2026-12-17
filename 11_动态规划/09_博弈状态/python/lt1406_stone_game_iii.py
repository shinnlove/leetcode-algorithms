# LeetCode 1406 · 石子游戏 III / Stone Game III · Hard
# 配套笔记  ../LT_1406_动态规划_石子游戏_III.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,7]] → "Bob"
# 自测  每走一步都要明确下一步由谁决策。若记录当前玩家的优势，轮到对手时视角也随之改变。
# 11_动态规划 / 09_博弈状态 · 全局 #743
# https://leetcode.cn/problems/stone-game-iii/
# 记忆化搜索、动态规划、动态规划 (自顶向下) - I
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1406.Stone%20Game%20III/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-iii.md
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
# 双方每次取 $1$～ $3$ 堆，若直接递归所有取法，状态树随 $n≤ 5× 10^4$ 迅速膨胀，同一后缀会被反复计算。 对当前玩家而言，只需最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。定义 $dfs(i)$ 为从下标 $i$ 起的最优得分差，枚举取到 $i,i+1,i+2$ 即可。 对 $dfs(i)$ 记忆化后每个起点只计算一次。 $dfs(0)$ 的正负决定 Alice、Bob 或平局。 我们设计一个函数 $dfs(i)$，表示当前玩家在 $[i, n)$ 范围内进行游戏时，可以获得的最大得分差值。如果 $dfs(0) \gt 0$，则表示先手玩家 Alice 可以获胜；如果 $dfs(0) \lt 0$，则表示后手玩家 Bob 可以获胜；否则，表示两人打成平局。 函数 $dfs(i)$ 的执行逻辑如下：
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是石子的堆数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1406.Stone%20Game%20III/README.md
class SolutionV1:
    def stoneGameIII(self, stoneValue: list[int]) -> str:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int) -> int:
            if i >= len(stoneValue):
                return 0
            ans = -inf
            s = 0
            for j in range(i, i + 3):
                if j >= len(stoneValue):
                    break
                # 2. 本轮对 s 的贡献是 stoneValue[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += stoneValue[j]
                ans = max(ans, s - dfs(j + 1))
            return ans

        res = dfs(0)
        if res == 0:
            return 'Tie'
        return 'Alice' if res > 0 else 'Bob'

# 解法 2 · 动态规划
# 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 双方每次取 $1$～ $3$ 堆。枚举整条对局是指数级的，而 $n≤ 5× 10^4$。 当前玩家要最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。从下标 $i$ 出发的差值只依赖 $i+1$、 $i+2$ 与 $i+3$ 三个更靠后的起点。 按这个递推搜索时仍会先调用下一堆再返回，调用链深度为 $n$，栈会溢出。 从末尾往前走时，更靠后的差值已经就绪。令 $f[i]$ 为从 $i$ 起的最优得分差，我们从 $i=n-1$ 填到 $0$，再看 $f[0]$ 的正负。 我们定义 $f[i]$ 表示当前玩家在 $[i, n)$ 范围内进行游戏时，可以获得的最大得分差值。如果 $f[0] \gt 0$，则表示先手玩家 Alice 可以获胜；如果 $f[0] \lt 0$，则表示后手玩家 Bob 可以获胜；否则，表示两人打成平局。 $f[i]$ 的计算方式如下：
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是石子堆的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1406.Stone%20Game%20III/README.md
class SolutionV2:
    def stoneGameIII(self, stoneValue: list[int]) -> str:
        n = len(stoneValue)
        f = [0] * (n + 1)
        for i in range(n - 1, -1, -1):
            ans = -inf
            s = 0
            for j in range(i, min(i + 3, n)):
                # 本轮对 s 的贡献是 stoneValue[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += stoneValue[j]
                ans = max(ans, s - f[j + 1])
            f[i] = ans
        res = f[0]
        if res == 0:
            return 'Tie'
        return 'Alice' if res > 0 else 'Bob'

# 解法 3 · 动态规划 (自顶向下) - I
# Alice and Bob take turns picking `1`, `2`, or `3` stones from the front. Both play optimally: Alice maximizes her score while Bob minimizes Alice's score. We track the score difference (Alice minus Bob) throughout the game. At each state, we know whose turn it is and the current position. Alice adds stone values to the running score, while Bob subtracts them. The final result tells us who wins based on whether the differenc…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-iii.md
class SolutionV3:
    def stoneGameIII(self, stoneValue: List[int]) -> str:
        n = len(stoneValue)
        dp = [[None] * 2 for _ in range(n)]

        def dfs(i, alice):
            if i >= n:
                return 0
            if dp[i][alice] is not None:
                # 1. 需要交出的状态是 dp[i][alice]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[i][alice]

            res = float("-inf") if alice == 1 else float("inf")
            score = 0
            for j in range(i, min(i + 3, n)):
                if alice == 1:
                    score += stoneValue[j]
                    # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = max(res, score + dfs(j + 1, 0))
                else:
                    score -= stoneValue[j]
                    # 3. res 是滚动维护的历史最小值。新候选 score + dfs(j + 1, 1) 不能改进时保留原值。
                    res = min(res, score + dfs(j + 1, 1))

            dp[i][alice] = res
            return res

        result = dfs(0, 1)
        if result == 0:
            return "Tie"
        return "Alice" if result > 0 else "Bob"

Solution = SolutionV1
