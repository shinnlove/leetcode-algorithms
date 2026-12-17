# LeetCode 2258 · 逃离火灾 / Escape the Spreading Fire · Hard
# 配套笔记  ../LT_2258_二分查找_逃离火灾.md
# 手算样例 1（参数列表 → 参考结果）  [[[0,2,0,0,0,0,0],[0,0,0,2,2,1,0],[0,2,0,0,1,2,0],[0,0,2,2,2,0,2],[0,0,0,0,0,0,0]]] → 3
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1457
# https://leetcode.cn/problems/escape-the-spreading-fire/
# 二分查找 + BFS、BFS、二分查找、二分答案
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2258.Escape%20the%20Spreading%20Fire/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2258.%20Escape%20the%20Spreading%20Fire
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/77/d/2258.md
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
# 人先停留 $t$ 分钟再出发，火每分钟向四向蔓延，问最大可行 $t$。网格至多约 $2× 10^4$ 格。若 $t$ 可行，更短的停留也可行，答案单调，适合二分。 对候选 $t$，先让火蔓延 $t$ 分钟；若起点已着火则失败。再让人与火同步 BFS：人只走进尚未着火的空地，每走完一层火再蔓延一次。人先于火到达终点（或与火同时到达终点）则成功。上界取 $mn$，若连上界都成功则返回 $10^9$。
# 时间复杂度 O(mn log (mn))，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2258.Escape%20the%20Spreading%20Fire/README.md
class SolutionV1:
    def maximumMinutes(self, grid: list[list[int]]) -> int:
        def spread(q: Deque[int]) -> Deque[int]:
            nq = deque()
            while q:
                i, j = q.popleft()
                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n and not fire[x][y] and grid[x][y] == 0:
                        fire[x][y] = True
                        nq.append((x, y))
            return nq

        def check(t: int) -> bool:
            for i in range(m):
                for j in range(n):
                    # 1. 样例 1 中的一步  j=0 → fire[0][0]=False。
                    fire[i][j] = False
            q1 = deque()
            for i, row in enumerate(grid):
                for j, x in enumerate(row):
                    if x == 1:
                        fire[i][j] = True
                        q1.append((i, j))
            while t and q1:
                q1 = spread(q1)
                t -= 1
            if fire[0][0]:
                return False
            q2 = deque([(0, 0)])
            vis = [[False] * n for _ in range(m)]
            vis[0][0] = True
            while q2:
                for _ in range(len(q2)):
                    i, j = q2.popleft()
                    if fire[i][j]:
                        continue
                    for a, b in pairwise(dirs):
                        x, y = i + a, j + b
                        if (
                            0 <= x < m
                            and 0 <= y < n
                            and not vis[x][y]
                            and not fire[x][y]
                            and grid[x][y] == 0
                        ):
                            if x == m - 1 and y == n - 1:
                                return True
                            vis[x][y] = True
                            q2.append((x, y))
                q1 = spread(q1)
            return False

        m, n = len(grid), len(grid[0])
        l, r = -1, m * n
        dirs = (-1, 0, 1, 0, -1)
        fire = [[False] * n for _ in range(m)]
        while l < r:
            # 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return int(1e9) if l == m * n else l

# 解法 2 · BFS、二分查找
# 时间 O(mnlog mn)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2258.%20Escape%20the%20Spreading%20Fire
class SolutionV2:
  def maximumMinutes(self, grid: list[list[int]]) -> int:
    DIRS = ((0, 1), (1, 0), (0, -1), (-1, 0))
    MAX = len(grid) * len(grid[0])
    fireGrid = [[-1] * len(grid[0]) for _ in range(len(grid[0]))]
    self._buildFireGrid(grid, fireGrid, DIRS)

    ans = -1
    l = 0
    r = MAX

    while l <= r:
      m = (l + r) // 2
      if self._canStayFor(grid, fireGrid, m, DIRS):
        ans = m
        # 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1
      else:
        r = m - 1

    return 1e9 if ans == MAX else ans

  def _buildFireGrid(
      self,
      grid: list[list[int]],
      fireMinute: list[list[int]],
      DIRS: list[int],
  ) -> None:
    minuteFromFire = 0
    q = collections.deque()

    for i in range(len(grid)):
      for j in range(len(grid[0])):
        if grid[i][j] == 1:  # the fire
          q.append((i, j))
          fireMinute[i][j] = 0

    while q:
      minuteFromFire += 1
      for _ in range(len(q)):
        i, j = q.popleft()
        for dx, dy in DIRS:
          x = i + dx
          y = j + dy
          if x < 0 or x == len(grid) or y < 0 or y == len(grid[0]):
            continue
          if grid[x][y] == 2:  # the wall
            continue
          if fireMinute[x][y] != -1:
            continue
          fireMinute[x][y] = minuteFromFire
          q.append((x, y))

  def _canStayFor(
      self,
      grid: list[list[int]],
      fireMinute: list[list[int]],
      minute: int, DIRS: list[int],
  ) -> bool:
    q = collections.deque([(0, 0)])  # the start position
    seen = {(0, 0)}

    while q:
      minute += 1
      for _ in range(len(q)):
        i, j = q.popleft()
        for dx, dy in DIRS:
          x = i + dx
          y = j + dy
          if x < 0 or x == len(grid) or y < 0 or y == len(grid[0]):
            continue
          if grid[x][y] == 2:  # the wall
            continue
          if x == len(grid) - 1 and y == len(grid[0]) - 1:
            if fireMinute[x][y] != -1 and fireMinute[x][y] < minute:
              continue
            return True
          if fireMinute[x][y] != -1 and fireMinute[x][y] <= minute:
            continue
          if (x, y) in seen:
            continue
          q.append((x, y))
          seen.add((x, y))

    return False

# 解法 3 · 二分答案
# 首先明确题意：人在到达安全屋之前，如果人移动到某个格子，火也移动到这个格子，那么人就被火烧到了。但是，允许人和火同时到达安全屋，这种情况不算人被火烧到。 如果人可以在初始位置停留 $t$ 分钟，那么肯定也可以停留少于 $t$ 分钟；如果人不能在初始位置停留 $t$ 分钟，那么肯定也不能停留超过 $t$ 分钟。 例如示例 1，人可以在初始位置停留 $3$ 分钟，那同样也可以在初始位置停留 $0,1,2$ 分钟；人不能在初始位置停留 $4$ 分钟，那同样也不能在初始位置停留 $5,6,7,…$ 分钟。 这样我们就可以二分猜答案（最长停留时间）了。不了解二分答案的同学，可以先看这篇【图解】一图掌握二分答案！四种写法！附题单！ 二分答案前，先估计一下二分的上界。 如图，火可能要绕很多圈才能到达左上角，人可以在被火烧到的前一分钟出发。 所以粗略估计，就用 $mn$ 当作二分的上界。 假设当前二分的答案为 $t$。
# 时间复杂度：O(mnlog mn)，其中 m 和 n 分别为 grid 的行数和列数。二分循环 O(log mn) 次，每次 `check` 的时间为 O(mn)。 空间复杂度：O(mn)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/77/d/2258.md
class SolutionV3:
    def maximumMinutes(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        # 返回能否在初始位置停留 t 分钟，并安全到达安全屋
        def check(t: int) -> bool:
            f = [(i, j) for i, row in enumerate(grid) for j, x in enumerate(row) if x == 1]
            on_fire = set(f)  # 标记着火的位置
            def spread_fire():
                # 火的 BFS
                nonlocal f
                tmp = f
                f = []
                for i, j in tmp:
                    for x, y in (i - 1, j), (i + 1, j), (i, j - 1), (i, j + 1):  # 上下左右
                        if 0 <= x < m and 0 <= y < n and grid[x][y] == 0 and (x, y) not in on_fire:
                            on_fire.add((x, y))  # 标记着火的位置
                            f.append((x, y))
            while t and f:  # 如果火无法扩散就提前退出
                spread_fire()  # 火扩散
                t -= 1
            if (0, 0) in on_fire:
                return False  # 起点着火，寄

            # 人的 BFS
            q = [(0, 0)]
            vis = set(q)
            while q:
                tmp = q
                q = []
                for i, j in tmp:
                    if (i, j) in on_fire: continue  # 人走到这个位置后，火也扩散到了这个位置
                    for x, y in (i - 1, j), (i + 1, j), (i, j - 1), (i, j + 1):  # 上下左右
                        if 0 <= x < m and 0 <= y < n and grid[x][y] == 0 and (x, y) not in on_fire and (x, y) not in vis:
                            if x == m - 1 and y == n - 1:
                                return True  # 我们安全了…暂时。
                            vis.add((x, y))  # 避免反复访问同一个位置
                            q.append((x, y))
                spread_fire()  # 火扩散
            return False  # 人被火烧到，或者没有可以到达安全屋的路

        # 这里我用开区间二分（其它写法也可以）
        left = -1
        right = m * n + 1
        while left + 1 < right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right) // 2
            if check(mid):
                left = mid
            else:
                # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid
        return left if left < m * n else 10 ** 9

Solution = SolutionV1
