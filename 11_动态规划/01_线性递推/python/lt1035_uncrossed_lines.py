# LeetCode 1035 · 不相交的线 / Uncrossed Lines · Medium
# 配套笔记  ../LT_1035_动态规划_不相交的线.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4,2],[1,2,4]] → 2
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1460
# https://leetcode.cn/problems/uncrossed-lines/
# 动态规划、递归、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1035.Uncrossed%20Lines/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/uncrossed-lines.md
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
# 连线不能交叉，等价于在两序列中取一组下标严格递增的相等对，即最长公共子序列。 $m,n≤ 500$，适合 $O(mn)$ 的二维 DP。 令 $f[i][j]$ 为两序列前缀的最大连线数：末元素相等则来自 $f[i-1][j-1]+1$，否则取少用一侧的较优值。 填完表格后 $f[m][n]$ 即为答案。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是 nums1 和 nums2 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1035.Uncrossed%20Lines/README.md
class SolutionV1:
    def maxUncrossedLines(self, nums1: list[int], nums2: list[int]) -> int:
        m, n = len(nums1), len(nums2)
        # 1. 样例 1 中的一步  n=3, m=3 → f=[[0,0,0,0],[0,0,0,0],[0,0,0,0],[0,0,0,0]]。
        f = [[0] * (n + 1) for _ in range(m + 1)]
        for i, x in enumerate(nums1, 1):
            for j, y in enumerate(nums2, 1):
                if x == y:
                    f[i][j] = f[i - 1][j - 1] + 1
                else:
                    # 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = max(f[i - 1][j], f[i][j - 1])
        return f[m][n]

# 解法 2 · 递归
# 以 dfs(i, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# This problem is essentially finding the longest common subsequence (LCS) between two arrays. We can draw a line between `nums1[i]` and `nums2[j]` only if they have the same value. Lines cannot cross, which means if we connect `nums1[i]` to `nums2[j]`, we can only connect elements after index `i` in `nums1` to elements after index `j` in `nums2`. At each position, we have two choices: if the current elements match, we draw a…
# 时间: O(2 ^ {n + m}) 空间: O(n + m) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/uncrossed-lines.md
class SolutionV2:
    def maxUncrossedLines(self, nums1: List[int], nums2: List[int]) -> int:
        def dfs(i, j):
            if i == len(nums1) or j == len(nums2):
                return 0

            if nums1[i] == nums2[j]:
                return 1 + dfs(i + 1, j + 1)
            return max(dfs(i, j + 1), dfs(i + 1, j))

        return dfs(0, 0)

# 解法 3 · 动态规划 (自顶向下)
# The recursive solution recomputes many subproblems. For example, `dfs(2, 3)` might be called multiple times through different paths. We can use memoization to store results of subproblems and avoid redundant calculations.
# 时间: O(n * m) 空间: O(n * m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/uncrossed-lines.md
class SolutionV3:
    def maxUncrossedLines(self, nums1: List[int], nums2: List[int]) -> int:
        dp = {}

        def dfs(i, j):
            if i == len(nums1) or j == len(nums2):
                return 0

            if (i, j) in dp:
                # 1. 需要交出的状态是 dp[(i, j)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[(i, j)]

            if nums1[i] == nums2[j]:
                dp[(i, j)] = 1 + dfs(i + 1, j + 1)
            else:
                # 2. 写入 dp[(i, j)] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[(i, j)] = max(dfs(i, j + 1), dfs(i + 1, j))

            return dp[(i, j)]

        return dfs(0, 0)

Solution = SolutionV1
