# LeetCode 1547 · 切棍子的最小成本 / Minimum Cost to Cut a Stick · Hard
# 配套笔记  ../LT_1547_动态规划_切棍子的最小成本.md
# 手算样例 1（参数列表 → 参考结果）  [7,[1,3,4,5]] → 16
# 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
# 11_动态规划 / 07_区间与树形DP · 全局 #733
# https://leetcode.cn/problems/minimum-cost-to-cut-a-stick/
# 动态规划（区间 DP）、动态规划（另一种枚举方式）、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1547.Minimum%20Cost%20to%20Cut%20a%20Stick/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-to-cut-a-stick.md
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

# 解法 1 · 动态规划（区间 DP）
# 在长度为 $n$ 的木棍上按给定切点切割，每次代价等于当前这段的长度，求最小总代价。 $n$ 可达 $10^6$，但切点至多 $100$，应在切点上 DP 而不是在木棍坐标上。 把 $0$ 与 $n$ 并入切点并排序。 $f[i][j]$ 表示切完开区间 $(cuts[i],cuts[j])$ 内全部点的最小代价，最后一刀落在 $cuts[k]$ 时转移为 $f[i][k]+f[k][j]+cuts[j]-cuts[i]$。按区间长度递增填表，保证子区间先算完。 我们可以往切割点数组 $cuts$ 中添加两个元素，分别是 $0$ 和 $n$，表示棍子的两端。然后我们对 $cuts$ 数组进行排序，这样我们就可以将整个棍子切割为若干个区间，每个区间都有两个切割点。不妨设此时 $cuts$ 数组的长度为 $m$。 接下来，我们定义 $f[i][j]$ 表示切割区间 $[cuts[i],..cuts[j]]$ 的最小成本。
# 时间复杂度 O(m^3)，空间复杂度 O(m^2)。其中 m 为修改后的 cuts 数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1547.Minimum%20Cost%20to%20Cut%20a%20Stick/README.md
class SolutionV1:
    def minCost(self, n: int, cuts: list[int]) -> int:
        # 1. 样例 1 中的一步  n=7, cuts=[1,3,4,5] → cuts=[1,3,4,5,0,7]。
        cuts.extend([0, n])
        # 2. 直接重排 cuts 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        cuts.sort()
        m = len(cuts)
        f = [[0] * m for _ in range(m)]
        for l in range(2, m):
            for i in range(m - l):
                j = i + l
                f[i][j] = inf
                for k in range(i + 1, j):
                    # 3. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = min(f[i][j], f[i][k] + f[k][j] + cuts[j] - cuts[i])
        return f[0][-1]

# 解法 2 · 动态规划（另一种枚举方式）
# 方法一按长度分层枚举，只是为了满足「短区间先于长区间」。同一转移也可以先逆序枚举左端 $i$、再顺序枚举右端 $j$，同样保证 $i<k<j$ 的子状态已算出。渐近复杂度不变，仅枚举次序不同。 我们也可以从大到小枚举 $i$，从小到大枚举 $j$，这样可以保证在计算 $f[i][j]$ 时，状态 $f[i][k]$ 和 $f[k][j]$ 都已经被计算过了，其中 $i \lt k \lt j$。
# 时间复杂度 O(m^3)，空间复杂度 O(m^2)。其中 m 为修改后的 cuts 数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1547.Minimum%20Cost%20to%20Cut%20a%20Stick/README.md
class SolutionV2:
    def minCost(self, n: int, cuts: list[int]) -> int:
        cuts.extend([0, n])
        # 1. 直接重排 cuts 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        cuts.sort()
        m = len(cuts)
        f = [[0] * m for _ in range(m)]
        for i in range(m - 1, -1, -1):
            for j in range(i + 2, m):
                f[i][j] = inf
                for k in range(i + 1, j):
                    # 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = min(f[i][j], f[i][k] + f[k][j] + cuts[j] - cuts[i])
        return f[0][-1]

# 解法 3 · 递归
# 以 dfs(l, r) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# Each cut costs the length of the current stick segment. The order of cuts matters because earlier cuts determine the lengths of segments for later cuts. We need to try all possible orderings of cuts and find the one with minimum total cost. For a segment from position `l` to `r`, we try each valid cut point, pay the segment length, then recursively solve the resulting sub-segments.
# 时间: O(m ^ N) 空间: O(N) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-to-cut-a-stick.md
class SolutionV3:
    def minCost(self, n: int, cuts: List[int]) -> int:
        def dfs(l, r):
            if r - l == 1:
                return 0
            res = float("inf")
            for c in cuts:
                if l < c < r:
                    # res 是滚动维护的历史最小值。新候选 (r - l) + dfs(l, c) + dfs(c, r) 不能改进时保留原值。
                    res = min(res, (r - l) + dfs(l, c) + dfs(c, r))
            res = 0 if res == float("inf") else res
            return res

        return dfs(0, n)

Solution = SolutionV1
