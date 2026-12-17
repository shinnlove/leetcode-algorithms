# LeetCode 2556 · 二进制矩阵中翻转最多一次使路径不连通 / Disconnect Path in a Binary Matrix by at Most One Flip · Medium
# 配套笔记  ../LT_2556_动态规划_二进制矩阵中翻转最多一次使路径不连通.md
# 手算样例 1（参数列表 → 参考结果）  [[[1,1,1],[1,0,0],[1,1,1]]] → true
# 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
# 11_动态规划 / 05_网格与路径 · 全局 #1646
# https://leetcode.cn/problems/disconnect-path-in-a-binary-matrix-by-at-most-one-flip/
# 两次 DFS、两次显式栈、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2556.Disconnect%20Path%20in%20a%20Binary%20Matrix%20by%20at%20Most%20One%20Flip/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2556.%20Disconnect%20Path%20in%20a%20Binary%20Matrix%20by%20at%20Most%20One%20Flip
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

# 解法 1 · 两次 DFS
# 以 dfs(i, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 只能向右或向下走，问能否翻转至多一个非端点格子，使左上到右下不连通。枚举翻转位置再判连通是立方级。 网格上若存在两条顶点内部不交的路径，则必须翻两格才能切断。先 DFS 找一条路径并把途经格（除恢复的两端）置 $0$，再 DFS 一次：若仍能到达，说明存在第二条不相交路径，无法用一次翻转断开。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2556.Disconnect%20Path%20in%20a%20Binary%20Matrix%20by%20at%20Most%20One%20Flip/README.md
class SolutionV1:
    def isPossibleToCutPath(self, grid: list[list[int]]) -> bool:
        def dfs(i, j):
            if i >= m or j >= n or grid[i][j] == 0:
                return False
            # 样例 1 中的一步  j=0 → grid[1][0]=0。
            grid[i][j] = 0
            if i == m - 1 and j == n - 1:
                return True
            return dfs(i + 1, j) or dfs(i, j + 1)

        m, n = len(grid), len(grid[0])
        a = dfs(0, 0)
        grid[0][0] = grid[-1][-1] = 1
        b = dfs(0, 0)
        return not (a and b)

# 解法 2 · 两次显式栈
# 只能向右或向下走，问能否翻转至多一个非端点格子，使左上到右下不连通。枚举翻转位置再判连通是立方级。网格上若存在两条内部不相交的路径，一次翻转就不够。先向下优先找出一条路径，把经过的格子清零，两端再恢复，然后同样再搜一次。行数可以到 $1000$，而第一步总是向下，调用深度就是 $m$。因此用显式栈保持同一顺序：先压入右方，再压入下方。
# 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2556.Disconnect%20Path%20in%20a%20Binary%20Matrix%20by%20at%20Most%20One%20Flip/README.md
class SolutionV2:
    def isPossibleToCutPath(self, grid: list[list[int]]) -> bool:
        def dfs() -> bool:
            stk = [(0, 0)]
            while stk:
                i, j = stk.pop()
                if i >= m or j >= n or grid[i][j] == 0:
                    continue
                grid[i][j] = 0
                if i == m - 1 and j == n - 1:
                    return True
                stk.append((i, j + 1))
                stk.append((i + 1, j))
            return False

        m, n = len(grid), len(grid[0])
        a = dfs()
        grid[0][0] = grid[-1][-1] = 1
        b = dfs()
        return not (a and b)

# 解法 3 · 状态递推
# 时间 O(mn)，空间 O(m + n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2556.%20Disconnect%20Path%20in%20a%20Binary%20Matrix%20by%20at%20Most%20One%20Flip
class SolutionV3:
  def isPossibleToCutPath(self, grid: list[list[int]]) -> bool:
    # Returns True is there's a path from (0, 0) to (m - 1, n - 1).
    # Also marks the visited path as 0 except (m - 1, n - 1).
    def hasPath(i: int, j: int) -> bool:
      if i == len(grid) or j == len(grid[0]):
        return False
      if i == len(grid) - 1 and j == len(grid[0]) - 1:
        return True
      if grid[i][j] == 0:
        return False

      grid[i][j] = 0
      # Go down first. Since we use OR logic, we'll only mark one path.
      return hasPath(i + 1, j) or hasPath(i, j + 1)

    if not hasPath(0, 0):
      return True
    # Reassign (0, 0) as 1.
    grid[0][0] = 1
    return not hasPath(0, 0)

Solution = SolutionV1
