# LeetCode 2267 · 检查是否有合法括号字符串路径 /  Check if There Is a Valid Parentheses String Path · Hard
# 11_动态规划 / 05_网格与路径 · 全局 #1602
# https://leetcode.cn/problems/check-if-there-is-a-valid-parentheses-string-path/
# DFS + 剪枝、记忆化、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2267.Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2267.%20Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path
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

# 解法 1 · DFS + 剪枝
# 只向右或向下走，路径括号序列必须合法。 $m,n ≤ 100$，路径长度固定为 $m+n-1$。长度为奇数、起点是右括号或终点是左括号时必不合法。其余情况若搜索全部路径则指数过多，但合法前缀的平衡 $k$ 有上界：后面剩下的格子数必须还能把 $k$ 降到 $0$。 记忆化 $dfs(i,j,k)$：先按当前格更新 $k$，若 $k<0$ 或 $k$ 大于剩余步数则剪枝；终点要求 $k=0$。状态数 $O(mn(m+n))$。
# 时间复杂度 O(mn(m + n))，空间复杂度 O(mn(m + n))。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2267.Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path/README.md
class SolutionV1:
    def hasValidPath(self, grid: list[list[str]]) -> bool:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(i: int, j: int, k: int) -> bool:
            d = 1 if grid[i][j] == "(" else -1
            k += d
            if k < 0 or k > m - i + n - j:
                return False
            if i == m - 1 and j == n - 1:
                return k == 0
            for a, b in pairwise((0, 1, 0)):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and dfs(x, y, k):
                    return True
            return False

        m, n = len(grid), len(grid[0])
        if (m + n - 1) % 2 or grid[0][0] == ")" or grid[m - 1][n - 1] == "(":
            return False
        return dfs(0, 0, 0)

# 解法 2 · 记忆化、动态规划
# 同一组递归参数只展开一次；返回值保存在缓存中，后续命中时直接复用。
# 时间 O(mn(m + n))，空间 O(mn(m + n))
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2267.%20Check%20if%20There%20Is%20a%20Valid%20Parentheses%20String%20Path
class SolutionV2:
  def hasValidPath(self, grid: list[list[str]]) -> bool:
    @functools.lru_cache(None)
    def dp(i: int, j: int, k: int) -> bool:
      """
      Returns True if there's a path from grid[i][j] to grid[m - 1][n - 1],
      where the number of '(' - the number of ')' == k.
      """
      if i == len(grid) or j == len(grid[0]):
        return False
      k += 1 if grid[i][j] == '(' else -1
      if k < 0:
        return False
      if i == len(grid) - 1 and j == len(grid[0]) - 1:
        return k == 0
      return dp(i + 1, j, k) | dp(i, j + 1, k)

    return dp(0, 0, 0)

Solution = SolutionV1



# 解法 3 · 动态规划 with bitsets
# 完整实现位于本题的 Python 文件。返回处 `return dp[-1][0] == 0` 给出了这一版最终取值的位置。
# 时间 O((m * n) * (m + n) / 32)，空间 O(n * (m + n) / 32)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/check-if-there-is-a-valid-parentheses-string-path.cpp
# Time:  O((m * n) * (m + n) / 32)
# Space: O(n * (m + n) / 32)

# dp with bitsets
class SolutionV3(object):
    def hasValidPath(self, grid):
        """
        :type grid: List[List[str]]
        :rtype: bool
        """
        if (len(grid)+len(grid[0])-1)%2:
            return False
        dp = [0]*(len(grid[0])+1)
        for i in range(len(grid)):
            # 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
            dp[0] = int(not i)
            for j in range(len(grid[0])):
                dp[j+1] = (dp[j]|dp[j+1])<<1 if grid[i][j] == '(' else (dp[j]|dp[j+1])>>1
        return dp[-1]&1


# Time:  O(m * n)
# Space: O(n)
# dp, optimized from solution1 (wrong answer)
class Solution_WAV3(object):
    def hasValidPath(self, grid):
        """
        :type grid: List[List[str]]
        :rtype: bool
        """
        if (len(grid)+len(grid[0])-1)%2:
            return False
        dp = [[float("inf"), float("-inf")] for _ in range(len(grid[0])+1)]
        for i in range(len(grid)):
            dp[0] = [0, 0] if not i else [float("inf"), float("-inf")]
            for j in range(len(grid[0])):
                d = 1 if grid[i][j] == '(' else -1
                dp[j+1] = [min(dp[j+1][0], dp[j][0])+d, max(dp[j+1][1], dp[j][1])+d]
                # bitset pattern is like xxx1010101xxxx (in fact, it is not always true in this problem where some paths are invalid)
                if dp[j+1][1] < 0:
                    dp[j+1] = [float("inf"), float("-inf")]
                else:
                    dp[j+1][0] = max(dp[j+1][0], dp[j+1][1]%2)
        return dp[-1][0] == 0
