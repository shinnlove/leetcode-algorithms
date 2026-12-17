# LeetCode 790 · 多米诺和托米诺平铺 / Domino and Tromino Tiling · Medium
# 配套笔记  ../LT_0790_动态规划_多米诺和托米诺平铺.md
# 铺砖需表示完整覆盖和缺角状态。
# 手算样例 1（参数列表 → 参考结果）  [3] → 5
# 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
# 11_动态规划 / 06_多维状态与计数 · 全局 #190
# https://leetcode.cn/problems/domino-and-tromino-tiling/
# 动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0790.Domino%20and%20Tromino%20Tiling/README.md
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
# 铺满 $2× n$，可用多米诺与 L 型三格，方案对 $10^9+7$ 取模。 $n≤ 1000$，按列枚举形状会重复子问题。 一列有四种填充：全满、只上、只下、全空。转移到第 $i$ 列只依赖第 $i-1$ 列这四态，对应补上一块竖/横/L。 滚动四个变量， $f[0]$ 为铺满前 $i$ 列的方案。初值空板为 $1$。 我们首先要读懂题意，题目实际上是让我们求铺满 $2× n$ 的面板的方案数，其中面板上的每个正方形只能被一个瓷砖覆盖。 瓷砖的形状有两种，分别是 `2 x 1` 型 和 `L` 型，并且两种瓷砖都可以旋转。我们将旋转后的瓷砖分别记为 `1 x 2` 型 和 `L'` 型。 我们定义 $f[i][j]$ 表示平铺前 $2× i$ 的面板，其中 $j$ 表示最后一列的状态。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为面板的列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0790.Domino%20and%20Tromino%20Tiling/README.md
class SolutionV1:
    def numTilings(self, n: int) -> int:
        f = [1, 0, 0, 0]
        mod = 10**9 + 7
        for i in range(1, n + 1):
            g = [0] * 4
            # 1. 样例 1 中的一步  f[0]=1, f[1]=0, f[2]=0 → g[0]=1。
            g[0] = (f[0] + f[1] + f[2] + f[3]) % mod
            g[1] = (f[2] + f[3]) % mod
            g[2] = (f[1] + f[3]) % mod
            g[3] = f[0]
            f = g
        # 2. 需要交出的状态是 f[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[0]

# 解法 2 · 动态规划
# 看到要模一个数，说明结果很大，肯定需要使用DP求解。这个DP的转移方程不好找。下面的分析来自[花花酱][1]， 先找一下规律，如果只有一种长方形的长条的话，那么递推公式是这样的： ![此处输入图片的描述][2] 当有两种长条的时候，同样的道理能得到这种状态的递推公式。 ![此处输入图片的描述][3] 更详细的讲解要看[花花酱的视频][4]，我就不班门弄斧了。
# 时间复杂度是O(N)，空间复杂度是O(N)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/790.%20Domino%20and%20Tromino%20Tiling%20%E5%A4%9A%E7%B1%B3%E8%AF%BA%E5%92%8C%E6%89%98%E7%B1%B3%E8%AF%BA%E5%B9%B3%E9%93%BA.md
class SolutionV2:
    def numTilings(self, N):
        """
        :type N: int
        :rtype: int
        """
        dp = [[0] * 2 for _ in range(N + 1)]
        dp[0][0] = 1
        dp[1][0] = 1
        for i in range(2, N + 1):
            dp[i][0] = (dp[i - 1][0] + dp[i - 2][0] + 2 * dp[i - 1][1]) % (10 ** 9 + 7)
            dp[i][1] = (dp[i - 2][0] + dp[i - 1][1]) % (10 ** 9 + 7)
        # 需要交出的状态是 dp[-1][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[-1][0]


Solution = SolutionV1
