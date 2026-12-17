# LeetCode 1970 · 你能穿过矩阵的最后一天 / Last Day Where You Can Still Cross · Hard
# 配套笔记  ../LT_1970_图与网格搜索_你能穿过矩阵的最后一天.md
# 手算样例 1（参数列表 → 参考结果）  [2,2,[[1,1],[2,1],[1,2],[2,2]]] → 2
# 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
# 07_图与网格搜索 / 04_连通性与并查集 · 全局 #771
# https://leetcode.cn/problems/last-day-where-you-can-still-cross/
# 二分查找 + BFS、并查集、BFS、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1970.Last%20Day%20Where%20You%20Can%20Still%20Cross/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1970.%20Last%20Day%20Where%20You%20Can%20Still%20Cross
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

# 解法 1 · 二分查找 + BFS
# 陆地逐日变成水域，能从首行走到末行的天数具有单调性：第 $k$ 天可行则更早也可行。 $mn$ 达 $2× 10^4$，可对天数二分再用 BFS 判定。 对中点 $k$ 把前 $k$ 格填成水，从第一行所有陆地出发四向扩展，能抵达最后一行则增大 $k$。 二分次数为对数，每次 BFS 线性于格子数。 我们注意到，如果我们能在第 $k$ 天从最上面一行走到最下面一行，那么对于任意 $0 \lt k' \lt k$，我们也能在第 $k'$ 天从最上面一行走到最下面一行。这存在着单调性，因此，我们可以使用二分查找，找到最大的 $k$，使得我们能在第 $k$ 天从最上面一行走到最下面一行。 我们定义二分查找的左边界 $l = 1$，右边界 $r = |cells|$，其中 $|cells|$ 表示数组 $cells$ 的长度。
# 时间复杂度 O(mn log (mn))，空间复杂度 O(mn)。其中 m 和 n 分别表示矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1970.Last%20Day%20Where%20You%20Can%20Still%20Cross/README.md
class SolutionV1:
    def latestDayToCross(self, row: int, col: int, cells: list[list[int]]) -> int:
        def check(k: int) -> bool:
            g = [[0] * col for _ in range(row)]
            for i, j in cells[:k]:
                g[i - 1][j - 1] = 1
            q = [(0, j) for j in range(col) if g[0][j] == 0]
            for x, y in q:
                if x == row - 1:
                    return True
                for a, b in pairwise(dirs):
                    nx, ny = x + a, y + b
                    if 0 <= nx < row and 0 <= ny < col and g[nx][ny] == 0:
                        q.append((nx, ny))
                        g[nx][ny] = 1
            return False

        # 1. 样例 1 中的一步  row=2, col=2 → n=4。
        n = row * col
        l, r = 1, n
        # 2. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        while l < r:
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return l

# 解法 2 · 并查集
# 二分每次重建网格并搜索，常数偏大。倒序把水域变回陆地，用并查集把相邻陆地连通，并增设顶、底两个虚拟结点。 某天恢复后若顶底连通，则前一天仍可穿过，即为最晚日期。只需一次线性扫描。 我们可以先将所有的陆地格子初始化为 $1$，然后倒序遍历数组 $cells$，将每个格子对应的陆地格子变成 $0$，并将其与上下左右的陆地格子合并。我们还需要维护两个虚拟节点 $s$ 和 $t$，分别表示最上面一行和最下面一行的虚拟节点。如果 $s$ 和 $t$ 在并查集中连通，那么说明我们可以在第 $i$ 天从最上面一行走到最下面一行。
# 时间复杂度 O(mn α(mn))，空间复杂度 O(mn)。其中 m 和 n 分别表示矩阵的行数和列数，而 α 表示 Ackermann 函数的反函数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1970.Last%20Day%20Where%20You%20Can%20Still%20Cross/README.md
class UnionFindV2:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


class SolutionV2:
    def latestDayToCross(self, row: int, col: int, cells: list[list[int]]) -> int:
        mn = len(cells)
        uf = UnionFindV2(mn + 2)
        s, t = mn, mn + 1
        # 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        dirs = (-1, 0, 1, 0, -1)
        g = [[1] * col for _ in range(row)]
        for i in range(mn - 1, -1, -1):
            x, y = cells[i][0] - 1, cells[i][1] - 1
            g[x][y] = 0
            for a, b in pairwise(dirs):
                nx, ny = x + a, y + b
                if 0 <= nx < row and 0 <= ny < col and g[nx][ny] == 0:
                    uf.union(x * col + y, nx * col + ny)
            if x == 0:
                uf.union(y, s)
            if x == row - 1:
                uf.union(x * col + y, t)
            if uf.find(s) == uf.find(t):
                return i

# 解法 3 · BFS、二分查找
# 时间 O(row · col · log (row · col))，空间 O(row · col)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1970.%20Last%20Day%20Where%20You%20Can%20Still%20Cross
class SolutionV3:
  def latestDayToCross(self, row: int, col: int, cells: list[list[int]]) -> int:
    DIRS = ((0, 1), (1, 0), (0, -1), (-1, 0))

    def canWalk(day: int) -> bool:
      matrix = [[0] * col for _ in range(row)]
      for i in range(day):
        x, y = cells[i]
        matrix[x - 1][y - 1] = 1

      q = collections.deque()

      for j in range(col):
        if matrix[0][j] == 0:
          q.append((0, j))
          matrix[0][j] = 1

      while q:
        i, j = q.popleft()
        for dx, dy in DIRS:
          x = i + dx
          y = j + dy
          if x < 0 or x == row or y < 0 or y == col:
            continue
          if matrix[x][y] == 1:
            continue
          if x == row - 1:
            return True
          q.append((x, y))
          matrix[x][y] = 1

      return False

    ans = 0
    l = 1
    r = len(cells) - 1

    # 当 l 和 r 指向同一位置，仍要处理这个位置。
    while l <= r:
      m = (l + r) // 2
      if canWalk(m):
        ans = m
        l = m + 1
      else:
        r = m - 1

    return ans

Solution = SolutionV1
