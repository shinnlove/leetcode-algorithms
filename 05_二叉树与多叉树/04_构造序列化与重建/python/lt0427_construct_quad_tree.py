# LeetCode 427 · 建立四叉树 / Construct Quad Tree · Medium
# 配套笔记  ../LT_0427_二叉树与多叉树_建立四叉树.md
# 四叉树把均匀区域压缩成叶子。
# 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,0]]] → [[0,1],[1,0],[1,1],[1,1],[1,0]]
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #306
# https://leetcode.cn/problems/construct-quad-tree/
# DFS、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0427.Construct%20Quad%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/427.%20Construct%20Quad%20Tree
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

# 解法 1 · DFS
# 以 dfs(a, b, c, d) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 四叉树要求一块区域全同则为叶子，否则四等分。若对每个可能的子矩形都重新扫描，存在重复，但 $n≤ 64$ 且每次四分，总扫描量可接受。 DFS 扫描当前矩形是否同时出现 $0$ 与 $1$：若只有一种值则建叶子，否则递归四块并挂到四个孩子。 叶节点的 $val$ 取该块颜色；先判定全同再决定是否分裂，避免对纯色块继续切分。 DFS 递归遍历 grid，先判断 grid 是否为叶子节点，是则返回叶子节点相关信息；否则递归 grid 4 个子节点。
# 时间 O(n² log n)，辅助递归栈 O(log n)，输出树 O(n²)；本实现每层重新扫描子区域，n 为边长。用二维前缀和判同值可降到 O(n²)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0427.Construct%20Quad%20Tree/README.md
"""
# Definition for a QuadTree node.
class Node:
    def __init__(self, val, isLeaf, topLeft, topRight, bottomLeft, bottomRight):
        self.val = val
        self.isLeaf = isLeaf
        self.topLeft = topLeft
        self.topRight = topRight
        self.bottomLeft = bottomLeft
        self.bottomRight = bottomRight
"""


class SolutionV1:
    def construct(self, grid: list[list[int]]) -> 'Node':
        def dfs(a, b, c, d):
            zero = one = 0
            for i in range(a, c + 1):
                for j in range(b, d + 1):
                    if grid[i][j] == 0:
                        zero = 1
                    else:
                        one = 1
            # 样例 1 中的一步  zero=1, one=1 → isLeaf=False。
            isLeaf = zero + one == 1
            val = isLeaf and one
            if isLeaf:
                return Node(grid[a][b], True)
            topLeft = dfs(a, b, (a + c) // 2, (b + d) // 2)
            topRight = dfs(a, (b + d) // 2 + 1, (a + c) // 2, d)
            bottomLeft = dfs((a + c) // 2 + 1, b, c, (b + d) // 2)
            bottomRight = dfs((a + c) // 2 + 1, (b + d) // 2 + 1, c, d)
            return Node(val, isLeaf, topLeft, topRight, bottomLeft, bottomRight)

        return dfs(0, 0, len(grid) - 1, len(grid[0]) - 1)

# 解法 2 · 逐项维护状态
# 时间 O(n^2 log_4 n)，空间 O(log_4 n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/427.%20Construct%20Quad%20Tree
class SolutionV2:
  def construct(self, grid: list[list[int]]) -> 'Node':
    return self._helper(grid, 0, 0, len(grid))

  def _helper(self, grid: list[list[int]], i: int, j: int, w: int) -> 'Node':
    if self._allSame(grid, i, j, w):
      return Node(grid[i][j] == 1, True)
    half = w // 2
    return Node(True, False,
                self._helper(grid, i, j, half),
                self._helper(grid, i, j + half, half),
                self._helper(grid, i + half, j, half),
                self._helper(grid, i + half, j + half, half))

  def _allSame(self, grid: list[list[int]], i: int, j: int, w: int) -> bool:
    return all(grid[x][y] == grid[i][j]
               for x in range(i, i + w)
               for y in range(j, j + w))

Solution = SolutionV1
