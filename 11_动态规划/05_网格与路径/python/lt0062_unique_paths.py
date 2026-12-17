# LeetCode 62 · 不同路径 / Unique Paths · Medium
# 配套笔记  ../LT_0062_动态规划_不同路径.md
# 无障碍路径数来自上方和左方。
# 手算样例 1（参数列表 → 参考结果）  [3,7] → 28
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #59
# https://leetcode.cn/problems/unique-paths/
# 动态规划、动态规划（预处理边界）、动态规划（滚动数组）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0062.Unique%20Paths/README.md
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
# 机器人每步只能向右或向下。若从起点直接搜索全部路径，格点规模 $m, n ≤ 100$，路径条数可达组合数级别，同一格子会被反复走到，时间无法接受。 注意到到达 $(i, j)$ 的路径只可能来自上方或左方，且两类来源互不重叠。因此可以用 $f[i][j]$ 记录走到该格的方案数，按行列顺序填表，保证转移所依赖的状态已经计算完毕。 我们定义 $f[i][j]$ 表示从左上角走到 $(i, j)$ 的路径数量，初始时 $f[0][0] = 1$，答案为 $f[m - 1][n - 1]$。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0062.Unique%20Paths/README.md
class SolutionV1:
    def uniquePaths(self, m: int, n: int) -> int:
        f = [[0] * n for _ in range(m)]
        f[0][0] = 1
        for i in range(m):
            for j in range(n):
                if i:
                    # 1. 样例 1 中的一步  f[1][0]=0, j=0, f[0][0]=1 → f[1][0]=1。
                    f[i][j] += f[i - 1][j]
                if j:
                    f[i][j] += f[i][j - 1]
        # 2. 需要交出的状态是 f[-1][-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[-1][-1]

# 解法 2 · 动态规划（预处理边界）
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 方法一对每个格子都要判断上方、左方是否存在，边界处反复走分支。第一行只能从左侧到达、第一列只能从上方到达，这些格子的路径数均为 $1$。预先填好边界后，内部格子即可直接相加，实现更为简洁，渐近复杂度不变。
# 先把第一行、第一列全部置为 1，再只填内部格子 f[i][j] = f[i-1][j] + f[i][j-1]。时间和空间复杂度仍为 O(mn)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0062.Unique%20Paths/README.md
class SolutionV2:
    def uniquePaths(self, m: int, n: int) -> int:
        f = [[1] * n for _ in range(m)]
        for i in range(1, m):
            for j in range(1, n):
                f[i][j] = f[i - 1][j] + f[i][j - 1]
        # 需要交出的状态是 f[-1][-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[-1][-1]

# 解法 3 · 动态规划（滚动数组）
# 前两种方法均需维护整张 $m × n$ 表。然而 $f[i][j]$ 只依赖上一行的 $f[i-1][j]$ 以及同行左侧的 $f[i][j-1]$，行这一维可以压缩。将状态压成长度为 $n$ 的一维数组后， $f[j]$ 在更新前仍保存上一行的值，与 $f[j-1]$ 相加即得到当前行。空间降至 $O(n)$，时间不变。
# f[i][j] 只与上一行和左边有关，去掉第一维后用长度为 n 的一维数组滚动即可。时间复杂度 O(mn)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0062.Unique%20Paths/README.md
class SolutionV3:
    def uniquePaths(self, m: int, n: int) -> int:
        f = [1] * n
        for _ in range(1, m):
            for j in range(1, n):
                f[j] += f[j - 1]
        # 需要交出的状态是 f[-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[-1]

Solution = SolutionV1
