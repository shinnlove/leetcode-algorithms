# LeetCode 1275 · 找出井字棋的获胜者 / Find Winner on a Tic Tac Toe Game · Easy
# 配套笔记  ../LT_1275_矩阵与模拟_找出井字棋的获胜者.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,0],[2,0],[1,1],[2,1],[2,2]]] → "A"
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #917
# https://leetcode.cn/problems/find-winner-on-a-tic-tac-toe-game/
# 判断最后一个落棋的人能否获胜
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1275.Find%20Winner%20on%20a%20Tic%20Tac%20Toe%20Game/README.md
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

# 解法 1 · 判断最后一个落棋的人能否获胜
# $moves$ 合法且某人获胜后不会再下，故只需检查最后落子方是否已连成三。从后向前隔步取该方棋子，累计行、列、对角次数，达到 $3$ 即胜。否则满 $9$ 步为平局，未满则未结束。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 moves 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1275.Find%20Winner%20on%20a%20Tic%20Tac%20Toe%20Game/README.md
class SolutionV1:
    def tictactoe(self, moves: list[list[int]]) -> str:
        n = len(moves)
        cnt = [0] * 8
        for k in range(n - 1, -1, -2):
            i, j = moves[k]
            # 样例 1 中的一步  cnt[2]=0, i=2 → cnt[2]=1。
            cnt[i] += 1
            cnt[j + 3] += 1
            if i == j:
                cnt[6] += 1
            if i + j == 2:
                cnt[7] += 1
            if any(v == 3 for v in cnt):
                return "B" if k & 1 else "A"
        return "Draw" if n == 9 else "Pending"

Solution = SolutionV1



# 解法 2 · 逐项维护状态
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1275.%20Find%20Winner%20on%20a%20Tic%20Tac%20Toe%20Game
class SolutionV2:
  def tictactoe(self, moves: list[list[int]]) -> str:
    row = [[0] * 3 for _ in range(2)]
    col = [[0] * 3 for _ in range(2)]
    diag1 = [0] * 2
    diag2 = [0] * 2
    i = 0

    for r, c in moves:
      row[i][r] += 1
      col[i][c] += 1
      diag1[i] += r == c
      diag2[i] += r + c == 2
      if 3 in (row[i][r], col[i][c], diag1[i], diag2[i]):
        return 'A' if i == 0 else 'B'
      i ^= 1

    return 'Draw' if len(moves) == 9 else 'Pending'
