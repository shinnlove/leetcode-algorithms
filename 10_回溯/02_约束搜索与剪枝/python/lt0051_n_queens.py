# LeetCode 51 · N 皇后 / N-Queens · Hard
# 配套笔记  ../LT_0051_回溯_N_皇后.md
# 棋盘每行放一个皇后，用列与对角线判冲突。
# 手算样例 1（参数列表 → 参考结果）  [4] → [[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
# 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
# 10_回溯 / 02_约束搜索与剪枝 · 全局 #77
# https://leetcode.cn/problems/n-queens/
# DFS(回溯)、回溯、回溯 (哈希集合)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0051.N-Queens/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens.md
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

# 解法 1 · DFS(回溯)
# 以 dfs(i + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 皇后不能同行、同列或同对角线。若枚举列的全排列再检查对角线， $n ≤ 9$ 时至多 $9!$ 种排列可以搜完，但冲突往往在中途已经出现，等到整盘放完才验证会浪费大量搜索，棋盘字符串也只能在叶子处构造。 一行恰好一个皇后之后，冲突只可能来自同列或同对角线。同一列、同一正对角线 $i+j$、同一反对角线 $n-i+j$ 都可以用数组在 $O(1)$ 时间内查询与更新。 为此我们按行搜索，只在三个标记均空闲时落子，并在棋盘上同步写入，回溯时撤销标记。 我们定义三个数组 $col$, $dg$ 和 $udg$，分别表示列、正对角线和反对角线上的是否有皇后，如果位置 $(i, j)$ 有皇后，那么 $col[j]$, $dg[i + j]$ 和 $udg[n - i + j]$ 都为 $1$。另外，我们用一个数组 $g$ 记录当前棋盘的状态，初始时 $g$ 中的所有元素都是 `'.'`。
# 时间复杂度 O(n^2n!)，空间复杂度 O(n)。其中 n 是题目给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0051.N-Queens/README.md
class SolutionV1:
    def solveNQueens(self, n: int) -> list[list[str]]:
        def dfs(i: int):
            if i == n:
                ans.append(["".join(row) for row in g])
                return
            for j in range(n):
                if col[j] + dg[i + j] + udg[n - i + j] == 0:
                    g[i][j] = "Q"
                    col[j] = dg[i + j] = udg[n - i + j] = 1
                    dfs(i + 1)
                    col[j] = dg[i + j] = udg[n - i + j] = 0
                    g[i][j] = "."

        ans = []
        g = [["."] * n for _ in range(n)]
        col = [0] * n
        dg = [0] * (n << 1)
        # 样例 1 中的一步  n=4 → udg=[0,0,0,0,0,0,0,0]。
        udg = [0] * (n << 1)
        dfs(0)
        return ans

# 解法 2 · 回溯
# The goal is to place one queen in each row such that no two queens attack each other. Key observations: - A queen can attack vertically, diagonally left, and diagonally right - Since we place queens row by row from top to bottom, we only need to check rows above the current row - If a position is safe, we place a queen and move to the next row - If we reach a dead end, we backtrack by removing the last queen and trying anot…
# 时间: O(n!) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens.md
class SolutionV2:
    def solveNQueens(self, n: int) -> List[List[str]]:
        res = []
        board = [["."] * n for i in range(n)]

        def backtrack(r):
            if r == n:
                copy = ["".join(row) for row in board]
                res.append(copy)
                return
            for c in range(n):
                if self.isSafe(r, c, board):
                    board[r][c] = "Q"
                    backtrack(r + 1)
                    board[r][c] = "."

        backtrack(0)
        return res

    def isSafe(self, r: int, c: int, board):
        row = r - 1
        # 边界自测  令 row 恰好等于 0，仍会进入循环体。若改变比较符号，最小反例是什么？
        while row >= 0:
            if board[row][c] == "Q":
                return False
            row -= 1

        row, col = r - 1, c - 1
        while row >= 0 and col >= 0:
            if board[row][col] == "Q":
                return False
            row -= 1
            col -= 1

        row, col = r - 1, c + 1
        while row >= 0 and col < len(board):
            if board[row][col] == "Q":
                return False
            row -= 1
            col += 1
        return True

# 解法 3 · 回溯 (哈希集合)
# Instead of checking the board every time to see if a queen is safe, we remember the attacked positions using hash sets. For any queen at position `(row, col)`: - Column conflict → same `col` - Positive diagonal conflict → same `(row + col)` - Negative diagonal conflict → same `(row - col)` By storing these in sets, we can check whether a position is safe in O(1) time. We still place one queen per row, move row by row, and b…
# 时间: O(n!) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens.md
class SolutionV3:
    def solveNQueens(self, n: int) -> List[List[str]]:
        col = set()
        posDiag = set()
        negDiag = set()

        res = []
        board = [["."] * n for i in range(n)]

        def backtrack(r):
            if r == n:
                copy = ["".join(row) for row in board]
                res.append(copy)
                return

            for c in range(n):
                if c in col or (r + c) in posDiag or (r - c) in negDiag:
                    continue

                col.add(c)
                posDiag.add(r + c)
                negDiag.add(r - c)
                board[r][c] = "Q"

                backtrack(r + 1)

                col.remove(c)
                posDiag.remove(r + c)
                negDiag.remove(r - c)
                board[r][c] = "."

        backtrack(0)
        return res

Solution = SolutionV1
