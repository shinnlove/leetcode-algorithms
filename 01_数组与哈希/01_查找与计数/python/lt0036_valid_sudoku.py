# LeetCode 36 · 有效的数独 / Valid Sudoku · Medium
# 配套笔记  ../LT_0036_数组与哈希_有效的数独.md
# 只验证当前盘面是否合法，不需要搜索。
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #150
# https://leetcode.cn/problems/valid-sudoku/
# 一次遍历、哈希集合 (单次扫描)、Bitmask
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0036.Valid%20Sudoku/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-sudoku.md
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

# 解法 1 · 一次遍历
# 对每个已填数字再扫描它所在的行、列与宫，棋盘仅为 $9 × 9$，时间可以接受。同一行、列、宫却会被反复访问。 判定有效性只需知道「这一行 / 列 / 宫是否已经出现过数字 $v$」。我们可以用三张布尔表 $row[i][v]$、 $col[j][v]$、 $sub[k][v]$ 在一次遍历中记录，其中宫号 $k = ⌊ i/3 ⌋ × 3 + ⌊ j/3 ⌋$。若碰到已经出现过的数字，立即返回假。 有效的数独满足以下三个条件： - 每一行中的数字都不重复； - 每一列中的数字都不重复； - 每一个 $3 × 3$ 的宫格中的数字都不重复。 遍历数独，对于每个数字，判断其所在的行、列 以及 $3 × 3$ 的宫格是否已经出现过该数字，如果是，则返回 `false`。遍历结束，返回 `true`。
# 时间复杂度 O(C)，空间复杂度 O(C)。其中 C 是数独中的空格数。本题中 C=81。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0036.Valid%20Sudoku/README.md
class SolutionV1:
    def isValidSudoku(self, board: list[list[str]]) -> bool:
        row = [[False] * 9 for _ in range(9)]
        col = [[False] * 9 for _ in range(9)]
        sub = [[False] * 9 for _ in range(9)]
        for i in range(9):
            for j in range(9):
                # 样例 1 中的一步  board[0][0]="5", i=0, j=0 → c="5"。
                c = board[i][j]
                if c == '.':
                    continue
                num = int(c) - 1
                k = i // 3 * 3 + j // 3
                if row[i][num] or col[j][num] or sub[k][num]:
                    return False
                row[i][num] = True
                col[j][num] = True
                sub[k][num] = True
        return True

# 解法 2 · 哈希集合 (单次扫描)
# Instead of checking rows, columns, and 3×3 boxes separately, we can validate the entire Sudoku board in one single pass. For each cell, we check whether the digit has already appeared in: 1. the same row 2. the same column 3. the same 3×3 box We track these using three hash sets: - `rows[r]` keeps digits seen in row `r` - `cols[c]` keeps digits seen in column `c` - `squares[(r // 3, c // 3)]` keeps digits in the 3×3 box If …
# 时间: O(n ^ 2) 空间: O(n ^ 2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-sudoku.md
class SolutionV2:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        cols = defaultdict(set)
        rows = defaultdict(set)
        squares = defaultdict(set)

        for r in range(9):
            for c in range(9):
                if board[r][c] == ".":
                    continue
                if ( board[r][c] in rows[r]
                    or board[r][c] in cols[c]
                    or board[r][c] in squares[(r // 3, c // 3)]):
                    return False

                cols[c].add(board[r][c])
                rows[r].add(board[r][c])
                squares[(r // 3, c // 3)].add(board[r][c])

        return True

# 解法 3 · Bitmask
# Every digit from `1` to `9` can be represented using a single bit in an integer. For example, digit `1` uses bit `0`, digit `2` uses bit `1`, …, digit `9` uses bit `8`. This means we can track which digits have appeared in a row, column, or 3×3 box using just one integer per row/column/box instead of a hash set. When we encounter a digit, we compute its bit position and check: - if that bit is already set in the row → dupli…
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-sudoku.md
class SolutionV3:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        rows = [0] * 9
        cols = [0] * 9
        squares = [0] * 9

        for r in range(9):
            for c in range(9):
                if board[r][c] == ".":
                    continue

                val = int(board[r][c]) - 1
                if (1 << val) & rows[r]:
                    return False
                if (1 << val) & cols[c]:
                    return False
                if (1 << val) & squares[(r // 3) * 3 + (c // 3)]:
                    return False

                rows[r] |= (1 << val)
                cols[c] |= (1 << val)
                squares[(r // 3) * 3 + (c // 3)] |= (1 << val)

        return True

Solution = SolutionV1
