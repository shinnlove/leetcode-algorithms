# LeetCode 1039 · 多边形三角剖分的最低得分 / Minimum Score Triangulation of Polygon · Medium
# 配套笔记  ../LT_1039_动态规划_多边形三角剖分的最低得分.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 6
# 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
# 11_动态规划 / 07_区间与树形DP · 全局 #923
# https://leetcode.cn/problems/minimum-score-triangulation-of-polygon/
# 记忆化搜索、动态规划、动态规划（另一种实现方式）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1039.Minimum%20Score%20Triangulation%20of%20Polygon/README.md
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
# 以 dfs(i, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 凸多边形的三角剖分方案数是卡特兰数， $n≤ 50$ 时不能枚举整棵剖分树。任意剖分都包含一条以边 $(i,j)$ 为底、第三点为 $k$ 的三角形，两侧是规模更小的子多边形。 子问题只依赖端点对 $(i,j)$，用记忆化 $dfs(i,j)$ 枚举 $k\in(i,j)$，代价为两侧答案加上 $values[i]· values[k]· values[j]$。相邻顶点无法剖分，返回 $0$。 入口为 $dfs(0,n-1)$。 我们设计一个函数 $dfs(i, j)$，表示将多边形的顶点 $i$ 到 $j$ 进行三角剖分后的最低分数。那么答案就是 $dfs(0, n - 1)$。
# 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为多边形的顶点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1039.Minimum%20Score%20Triangulation%20of%20Polygon/README.md
class SolutionV1:
    def minScoreTriangulation(self, values: list[int]) -> int:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> int:
            if i + 1 == j:
                return 0
            return min(
                dfs(i, k) + dfs(k, j) + values[i] * values[k] * values[j]
                for k in range(i + 1, j)
            )

        return dfs(0, len(values) - 1)

# 解法 2 · 动态规划
# 记忆化仍有递归开销，且状态依赖关系是区间包含。同一转移写成自底向上：较短区间先算完，较长区间才能取到子区间的值。 按左端点递减、右端点递增填 $f[i][j]$，枚举 $k$ 的式子与搜索相同，答案为 $f[0][n-1]$。 我们可以将方法一中的记忆化搜索改为动态规划。 定义 $f[i][j]$ 表示将多边形的顶点 $i$ 到 $j$ 进行三角剖分后的最低分数。初始时 $f[i][j]=0$，答案为 $f[0][n-1]$。 对于 $f[i][j]$（这里要求 $i + 1 \lt j$），我们先将 $f[i][j]$ 初始化为 $\infty$。 我们枚举 $i$ 和 $j$ 之间的一个顶点 $k$，即 $i \lt k \lt j$，将多边形的顶点 $i$ 到 $j$ 进行三角剖分，可以分为两个子问题：将多边形的顶点 $i$ 到 $k$ 进行三角剖分，以及将多边形的顶点 $k$ 到 $j$ 进行三角剖分。
# 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为多边形的顶点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1039.Minimum%20Score%20Triangulation%20of%20Polygon/README.md
class SolutionV2:
    def minScoreTriangulation(self, values: list[int]) -> int:
        n = len(values)
        f = [[0] * n for _ in range(n)]
        for i in range(n - 3, -1, -1):
            for j in range(i + 2, n):
                # 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j] = min(
                    f[i][k] + f[k][j] + values[i] * values[k] * values[j]
                    for k in range(i + 1, j)
                )
        # 2. 需要交出的状态是 f[0][-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[0][-1]

# 解法 3 · 动态规划（另一种实现方式）
# 方法二按端点嵌套循环，需小心保证子区间已计算。按区间长度 $l$ 从 $3$ 增到 $n$ 枚举，左端 $i$、右端 $j=i+l-1$，则两侧长度更短，自然已经填好。 转移式不变，只是枚举顺序换成「先长度后位置」。 方法二中，我们提到了两种枚举方式。这里我们使用第二种方式，从小到大枚举区间长度 $l$，其中 $3 ≤ l ≤ n$，然后枚举区间左端点 $i$，那么可以得到右端点 $j=i + l - 1$。
# 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 为多边形的顶点数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1039.Minimum%20Score%20Triangulation%20of%20Polygon/README.md
class SolutionV3:
    def minScoreTriangulation(self, values: list[int]) -> int:
        n = len(values)
        f = [[0] * n for _ in range(n)]
        for l in range(3, n + 1):
            for i in range(n - l + 1):
                j = i + l - 1
                # 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j] = min(
                    f[i][k] + f[k][j] + values[i] * values[k] * values[j]
                    for k in range(i + 1, j)
                )
        # 2. 需要交出的状态是 f[0][-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[0][-1]

Solution = SolutionV1
