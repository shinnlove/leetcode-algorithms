# LeetCode 840 · 矩阵中的幻方 / Magic Squares In Grid · Medium
# 配套笔记  ../LT_0840_数组与哈希_矩阵中的幻方.md
# 手算样例 1（参数列表 → 参考结果）  [[[4,3,8,4],[9,5,1,9],[2,7,6,2]]] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1031
# https://leetcode.cn/problems/magic-squares-in-grid/
# 枚举、逐项迭代、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0840.Magic%20Squares%20In%20Grid/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/840.%20Magic%20Squares%20In%20Grid
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/86/a/840.md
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

# 解法 1 · 枚举
# 幻方是 $1\ldots 9$ 各出现一次且三行三列两对角线和相等。网格至多 $10× 10$，枚举每个 $3× 3$ 左上角即可。 对窗口统计集合、行列和与对角线和，有重复、越界或不等于对角线和则否。累加合法窗口个数。 我们直接枚举每个 $3 × 3$ 子矩阵的左上角坐标 $(i, j)$，然后判断该子矩阵是否满足“幻方矩阵”，若是，答案加一。枚举结束后，返回答案即可。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0840.Magic%20Squares%20In%20Grid/README.md
class SolutionV1:
    def numMagicSquaresInside(self, grid: list[list[int]]) -> int:
        def check(i: int, j: int) -> int:
            if i + 3 > m or j + 3 > n:
                return 0
            s = set()
            row = [0] * 3
            col = [0] * 3
            a = b = 0
            for x in range(i, i + 3):
                for y in range(j, j + 3):
                    v = grid[x][y]
                    if v < 1 or v > 9:
                        return 0
                    s.add(v)
                    row[x - i] += v
                    col[y - j] += v
                    if x - i == y - j:
                        a += v
                    if x - i == 2 - (y - j):
                        # 样例 1 中的一步  b=0, v=8 → b=8。
                        b += v
            if len(s) != 9 or a != b:
                return 0
            if any(x != a for x in row) or any(x != a for x in col):
                return 0
            return 1

        m, n = len(grid), len(grid[0])
        return sum(check(i, j) for i in range(m) for j in range(n))

# 解法 2 · 逐项维护状态
# 时间 O(n^2)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/840.%20Magic%20Squares%20In%20Grid
class SolutionV2:
  def numMagicSquaresInside(self, grid: list[list[int]]) -> int:
    def isMagic(i: int, j: int) -> int:
      s = "".join(str(grid[i + num // 3][j + num % 3])
                  for num in [0, 1, 2, 5, 8, 7, 6, 3])
      return s in "43816729" * 2 or s in "43816729"[::-1] * 2

    ans = 0

    for i in range(len(grid) - 2):
      for j in range(len(grid[0]) - 2):
        if grid[i][j] % 2 == 0 and grid[i + 1][j + 1] == 5:
          ans += isMagic(i, j)

    return ans

# 解法 3 · 位运算
# $3× 3$ 的幻方必须包含 $1$ 到 $9$ 所有数字，这意味着幻方元素和为 $1+2+… + 9 = 45$。 由于每行的和都要相等，所以每行的和为 $\dfrac{45}{3} = 15$。这也是每列的和，对角线的和。 有 $4$ 条经过幻方正中心的线：第二行，第二列，两条对角线。 这 $4$ 条线： - 覆盖了 $3× 3$ 幻方的每个数，正中心的数覆盖了 $4$ 次（多覆盖了 $3$ 次），其余数恰好覆盖一次。 - 总和为 $15· 4 = 60$。 设正中心的数为 $x$ ，则有 $$ 1+2+… + 9 + 3x = 60 $$ 解得 $$ x = 5 $$ 换言之（逆否命题），如果 $3× 3$ 矩阵正中心的数不是 $5$，那么该矩阵必然不是幻方。
# 时间复杂度：O(mn)，其中 m 和 n 分别是 grid 的行数和列数。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/86/a/840.md
class SolutionV3:
    def numMagicSquaresInside(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        ans = 0

        for i in range(m - 2):
            for j in range(n - 2):
                if grid[i + 1][j + 1] != 5:
                    continue

                mask = 0
                r_sum = [0] * 3
                c_sum = [0] * 3
                for r in range(3):
                    for c in range(3):
                        x = grid[i + r][j + c]
                        mask |= 1 << x
                        r_sum[r] += x
                        c_sum[c] += x

                if mask == 1022 and r_sum[0] == r_sum[1] == c_sum[0] == c_sum[1] == 15:
                    # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += 1

        return ans

Solution = SolutionV1
