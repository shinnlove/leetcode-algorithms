# LeetCode 474 · 一和零 / Ones and Zeroes · Medium
# 配套笔记  ../LT_0474_动态规划_一和零.md
# 手算样例 1（参数列表 → 参考结果）  [["10","0001","111001","1","0"],5,3] → 4
# 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
# 11_动态规划 / 04_背包与计数 · 全局 #584
# https://leetcode.cn/problems/ones-and-zeroes/
# 动态规划、动态规划（空间优化）、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0474.Ones%20and%20Zeroes/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ones-and-zeroes.md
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
# 在 $0$、 $1$ 个数受限下选最多字符串，是二维费用的 $0$-$1$ 背包。子集枚举不可行。 $f[i][j][k]$：前 $i$ 个串、至多 $j$ 个 $0$、 $k$ 个 $1$ 的最大个数。不选抄上一行，选则加上 $1$（费用够时）。 先统计当前串的 $0/1$ 个数再填表，保证转移用的是这一件物品的费用。 我们定义 $f[i][j][k]$ 表示在前 $i$ 个字符串中，使用 $j$ 个 0 和 $k$ 个 1 的情况下最多可以得到的字符串数量。初始时 $f[i][j][k]=0$，答案为 $f[sz][m][n]$，其中 $sz$ 是数组 $strs$ 的长度。
# 时间复杂度 O(sz mn)，空间复杂度 O(sz mn)。其中 sz 是数组 strs 的长度；而 m 和 n 分别是字符串中 0 和 1 的数量上限。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0474.Ones%20and%20Zeroes/README.md
class SolutionV1:
    def findMaxForm(self, strs: list[str], m: int, n: int) -> int:
        sz = len(strs)
        f = [[[0] * (n + 1) for _ in range(m + 1)] for _ in range(sz + 1)]
        for i, s in enumerate(strs, 1):
            a, b = s.count("0"), s.count("1")
            for j in range(m + 1):
                for k in range(n + 1):
                    # 1. 样例 1 中的一步  k=0, f[0][0][0]=0, i=1 → f[1][0][0]=0。
                    f[i][j][k] = f[i - 1][j][k]
                    if j >= a and k >= b:
                        # 2. 写入 f[i][j][k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j][k] = max(f[i][j][k], f[i - 1][j - a][k - b] + 1)
        return f[sz][m][n]

# 解法 2 · 动态规划（空间优化）
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# $f[i]$ 只依赖 $f[i-1]$，将 $j,k$ 倒序更新并丢掉第一维，空间降为 $O(mn)$，避免同一字符串被用两次。
# 我们注意到 f[i][j][k] 的计算只和 f[i-1][j][k] 以及 f[i-1][j-a][k-b] 有关，因此我们可以去掉第一维，将空间复杂度优化到 O(mn)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0474.Ones%20and%20Zeroes/README.md
class SolutionV2:
    def findMaxForm(self, strs: list[str], m: int, n: int) -> int:
        f = [[0] * (n + 1) for _ in range(m + 1)]
        for s in strs:
            a, b = s.count("0"), s.count("1")
            for i in range(m, a - 1, -1):
                for j in range(n, b - 1, -1):
                    # 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = max(f[i][j], f[i - a][j - b] + 1)
        return f[m][n]

# 解法 3 · 递归
# 以 dfs(i, m, n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# This problem is a variant of the 0/1 knapsack problem with two constraints instead of one. For each binary string, we must decide whether to include it in our subset or not. We can try all possible combinations by exploring two branches at each string: include it (if we have enough zeros and ones remaining) or skip it. The goal is to maximize the count of strings we can include while staying within the budget of `m` zeros a…
# 时间: O(2 ^ N) 空间: O(N) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ones-and-zeroes.md
class SolutionV3:
    def findMaxForm(self, strs: List[str], m: int, n: int) -> int:
        arr = [[0] * 2 for _ in range(len(strs))]
        for i, s in enumerate(strs):
            for c in s:
                arr[i][ord(c) - ord('0')] += 1

        def dfs(i, m, n):
            if i == len(strs):
                return 0

            res = dfs(i + 1, m, n)
            if m >= arr[i][0] and n >= arr[i][1]:
                # 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = max(res, 1 + dfs(i + 1, m - arr[i][0], n - arr[i][1]))
            return res

        return dfs(0, m, n)

Solution = SolutionV1
