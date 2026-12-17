# LeetCode 79 · 单词搜索 / Word Search · Medium
# 配套笔记  ../LT_0079_回溯_单词搜索.md
# 手算样例 1（参数列表 → 参考结果）  [[["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]],"ABCCED"] → true
# 自测  同一路径不能重复利用某个格子，但失败后它应可用于另一条路径。只允许上下左右移动。
# 10_回溯 / 02_约束搜索与剪枝 · 全局 #24
# https://leetcode.cn/problems/word-search/
# 原地标记与回溯、字符频率剪枝与稀有端优先搜索、集合记录当前路径占用的格子
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0079.Word%20Search/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-for-word.md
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

# 解法 1 · 原地标记与回溯
# 若从每个格子出发走出长度为 $|word|$ 的路径再比对，网格至多 $6 × 6$、 $|word| ≤ 15$，不及时剪枝则搜索量过大。必须边走边比较，失配立刻返回，且同一格子不能使用两次。 路径必须与 $word$ 逐字符对齐，因此搜索状态可以写成 $dfs(i, j, k)$：当前位置 $(i, j)$ 对齐 $word[k]$。匹配后将格子改为 `'0'` 防止重入，再向四邻搜索 $k+1$，返回时还原。字母本身不是 `'0'`，因此不必另开访问数组。枚举每一个起点，任一成功即可。
# 时间复杂度 O(mn 3^k)，空间复杂度 O(min(mn, k))。其中 m 和 n 分别是网格的行数和列数；而 k 是字符串 word 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0079.Word%20Search/README.md
class SolutionV1:
    def exist(self, board: list[list[str]], word: str) -> bool:
        def dfs(i: int, j: int, k: int) -> bool:
            if k == len(word) - 1:
                return board[i][j] == word[k]
            if board[i][j] != word[k]:
                return False
            c = board[i][j]
            # 1. 将本条路径上的格子暂时标记为不可用，防止同一字符被反复借用。
            board[i][j] = "0"
            for a, b in pairwise((-1, 0, 1, 0, -1)):
                x, y = i + a, j + b
                ok = 0 <= x < m and 0 <= y < n and board[x][y] != "0"
                if ok and dfs(x, y, k + 1):
                    return True
            # 2. 这条路径没有成功，恢复原字符才能让别的起点再次尝试。
            board[i][j] = c
            return False

        m, n = len(board), len(board[0])
        return any(dfs(i, j, 0) for i in range(m) for j in range(n))

# 解法 2 · 字符频率剪枝与稀有端优先搜索
# 以 dfs(r, c, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# We want to check if the word can be formed by moving up/down/left/right in the grid, using each cell at most once in a single path. Instead of keeping a separate `visited` matrix (extra space), we temporarily mark the current cell as used by replacing its character with a special value (like `'#'`). This means: - If we ever see `'#'`, we know this cell is already in our current path → we can't reuse it. - After exploring fr…
# 时间: O(m * 4 ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-for-word.md
class SolutionV2:
    def exist(self, board: List[List[str]], word: str) -> bool:
        ROWS, COLS = len(board), len(board[0])

        def dfs(r, c, i):
            if i == len(word):
                return True
            if (r < 0 or c < 0 or r >= ROWS or c >= COLS or
                word[i] != board[r][c] or board[r][c] == '#'):
                return False

            board[r][c] = '#'
            res = (dfs(r + 1, c, i + 1) or
                   dfs(r - 1, c, i + 1) or
                   dfs(r, c + 1, i + 1) or
                   dfs(r, c - 1, i + 1))
            board[r][c] = word[i]
            return res

        for r in range(ROWS):
            for c in range(COLS):
                if dfs(r, c, 0):
                    return True
        return False

# 解法 3 · 集合记录当前路径占用的格子
# 以 dfs(r, c, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# We need to check if the word can be formed by walking up/down/left/right on the grid, using each cell at most once in the same path. So for every cell, we try to start the word there: - If the current cell matches the current character, we move to its 4 neighbors for the next character. - While exploring, we mark the cell as visited (in a hash set) so we don't reuse it in the same path. - If a path fails, we undo (backtrack…
# 时间: O(m * 4 ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-for-word.md
class SolutionV3:
    def exist(self, board: List[List[str]], word: str) -> bool:
        ROWS, COLS = len(board), len(board[0])
        path = set()

        def dfs(r, c, i):
            if i == len(word):
                return True

            if (min(r, c) < 0 or
                r >= ROWS or c >= COLS or
                word[i] != board[r][c] or
                (r, c) in path):
                return False

            path.add((r, c))
            res = (dfs(r + 1, c, i + 1) or
                   dfs(r - 1, c, i + 1) or
                   dfs(r, c + 1, i + 1) or
                   dfs(r, c - 1, i + 1))
            path.remove((r, c))
            return res

        for r in range(ROWS):
            for c in range(COLS):
                if dfs(r, c, 0):
                    return True
        return False

Solution = SolutionV1
