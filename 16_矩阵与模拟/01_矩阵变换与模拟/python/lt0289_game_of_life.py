# LeetCode 289 · 生命游戏 / Game of Life · Medium
# 配套笔记  ../LT_0289_矩阵与模拟_生命游戏.md
# 同时更新需在单个整数中保留旧态与新态。
# 手算样例 1（参数列表 → 参考结果）  [[[0,1,0],[0,0,1],[1,1,1],[0,0,0]]] → [[0,0,0],[1,0,1],[0,1,1],[0,1,0]]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #229
# https://leetcode.cn/problems/game-of-life/
# 原地标记、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0289.Game%20of%20Life/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/289.%20Game%20of%20Life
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

# 解法 1 · 原地标记
# 下一状态依赖当前八邻，若当场改写会污染尚未处理的格子。可用中间状态：活变死记 $2$，死变活记 $-1$，统计邻居时仍把正数视为活。 扫完后再把 $2$ 落成 $0$、 $-1$ 落成 $1$，从而原地完成。 我们不妨定义两个新的状态，其中状态 $2$ 表示活细胞在下一个状态转为死细胞，状态 $-1$ 表示死细胞在下一个状态转为活细胞。那么，对于当前遍历到的格子，如果格子大于 $0$，就表示当前格子是活细胞，否则就是死细胞。 因此，我们可以遍历整个面板，对于每个格子，统计其周围的活细胞数目，用变量 $live$ 表示。如果当前格子是活细胞，那么当 $live \lt 2$ 或者 $live \gt 3$ 时，当前格子的下一个状态是死细胞，即状态 $2$；如果当前格子是死细胞，那么当 $live = 3$ 时，当前格子的下一个状态是活细胞，即状态 $-1$。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是面板的行数和列数。我们需要遍历整个面板。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0289.Game%20of%20Life/README.md
class SolutionV1:
    def gameOfLife(self, board: list[list[int]]) -> None:
        m, n = len(board), len(board[0])
        for i in range(m):
            for j in range(n):
                live = -board[i][j]
                for x in range(i - 1, i + 2):
                    for y in range(j - 1, j + 2):
                        if 0 <= x < m and 0 <= y < n and board[x][y] > 0:
                            live += 1
                if board[i][j] and (live < 2 or live > 3):
                    # 样例 1 中的一步  j=1 → board[0][1]=2。
                    board[i][j] = 2
                if board[i][j] == 0 and live == 3:
                    board[i][j] = -1
        for i in range(m):
            for j in range(n):
                if board[i][j] == 2:
                    board[i][j] = 0
                elif board[i][j] == -1:
                    board[i][j] = 1

# 解法 2 · 位运算
# 最低位保留上一代状态，邻居计数只读最低位。将下一代写进高一位，全盘处理后统一右移一位提交。
# 时间 O(mn)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/289.%20Game%20of%20Life
class SolutionV2:
  def gameOfLife(self, board: list[list[int]]) -> None:
    m = len(board)
    n = len(board[0])

    for i in range(m):
      for j in range(n):
        ones = 0
        for x in range(max(0, i - 1), min(m, i + 2)):
          for y in range(max(0, j - 1), min(n, j + 2)):
            ones += board[x][y] & 1
        # Any live cell with two or three live neighbors lives on to the next
        # generation.
        if board[i][j] == 1 and (ones == 3 or ones == 4):
          board[i][j] |= 0b10
        # Any dead cell with exactly three live neighbors becomes a live cell,
        # as if by reproduction.
        if board[i][j] == 0 and ones == 3:
          board[i][j] |= 0b10

    for i in range(m):
      for j in range(n):
        board[i][j] >>= 1

Solution = SolutionV1



# 解法 3 · 逐项维护状态
# 方法很简单暴力，直接统计每个位置的 8 连通分量并根据部落数进行题目所说的判断就好了。 由于一次迭代是同时进行的，所以不能一边统计一边修改数组，这样会影响后面的判断。我的做法是先把输入的面板复制了一份，这样使用原始的 `board` 去判断部落数，更新放在了新的 `board_next` 上不会影响之前的 `board`。最后再把数值复制过来。 题目给了 4 个存活和死亡的判断条件，直接按照这4个条件判断即可。我定义了一个函数`liveOrDead()`用来判断当前判断的部落应该活还是死，返回结果的解释：0-不变, 1-活下来,2-要死了。
# 时间复杂度是O(MN)，空间复杂度是O(MN).
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/200-299/289.%20Game%20of%20Life%20%E7%94%9F%E5%91%BD%E6%B8%B8%E6%88%8F.md
class SolutionV3(object):
    def gameOfLife(self, board):
        """
        :type board: List[List[int]]
        :rtype: void Do not return anything, modify board in-place instead.
        """
        if board and board[0]:
            M, N = len(board), len(board[0])
            board_next = copy.deepcopy(board)
            for m in range(M):
                for n in range(N):
                    lod = self.liveOrDead(board, m, n)
                    if lod == 2:
                        board_next[m][n] = 0
                    elif lod == 1:
                        board_next[m][n] = 1
            for m in range(M):
                for n in range(N):
                    board[m][n] = board_next[m][n]
            
    def liveOrDead(self, board, i, j):# return 0-nothing,1-live,2-dead
        ds = [(1, 1), (1, -1), (1, 0), (-1, 1), (-1, 0), (-1, -1), (0, 1), (0, -1)]
        live_count = 0
        M, N = len(board), len(board[0])
        for d in ds:
            r, c = i + d[0], j + d[1]
            if 0 <= r < M and 0 <= c < N:
                if board[r][c] == 1:
                    live_count += 1
        if live_count < 2 or live_count > 3:
            return 2
        elif board[i][j] == 1 or (live_count == 3 and board[i][j] ==0):
            return 1
        else:
            return 0
