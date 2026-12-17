# LeetCode 1914 · 循环轮转矩阵 / Cyclically Rotating a Grid · Medium
# 配套笔记  ../LT_1914_矩阵与模拟_循环轮转矩阵.md
# 手算样例 1（参数列表 → 参考结果）  [[[40,10],[30,20]],1] → [[10,20],[40,30]]
# 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
# 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #1066
# https://leetcode.cn/problems/cyclically-rotating-a-grid/
# 逐层模拟、逐项迭代、双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1914.Cyclically%20Rotating%20a%20Grid/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1914.%20Cyclically%20Rotating%20a%20Grid
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/247/b/1914.md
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

# 解法 1 · 逐层模拟
# 各层是互不相交的环， $k$ 可能大于环长，按格逐步旋转会重复劳动。应将一层顺时针展开成一维，对 $k$ 取模后再写回。 从上、右、下、左四条边依次收集，旋转后再按同一顺序放回，层与层独立，总时间为矩阵规模的线性。 我们先计算得到矩阵的层数 $p$，然后从外到内逐层模拟循环轮转的过程。 对于每一层，我们按照顺时针方向，将上、右、下、左四条边的元素依次放入数组 $nums$ 中。记数组 $nums$ 的长度为 $l$。接下来，我们将 $k$ 模 $l$。然后从数组的第 $k$ 个位置开始，将数组中的元素依次放回矩阵的上、右、下、左四条边。
# 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1914.Cyclically%20Rotating%20a%20Grid/README.md
class SolutionV1:
    def rotateGrid(self, grid: list[list[int]], k: int) -> list[list[int]]:
        def rotate(p: int, k: int):
            nums = []
            for j in range(p, n - p - 1):
                # 样例 1 中的一步  grid[0][0]=40, p=0, j=0 → nums=[40]。
                nums.append(grid[p][j])
            for i in range(p, m - p - 1):
                nums.append(grid[i][n - p - 1])
            for j in range(n - p - 1, p, -1):
                nums.append(grid[m - p - 1][j])
            for i in range(m - p - 1, p, -1):
                nums.append(grid[i][p])
            k %= len(nums)
            if k == 0:
                return
            nums = nums[k:] + nums[:k]
            k = 0
            for j in range(p, n - p - 1):
                grid[p][j] = nums[k]
                k += 1
            for i in range(p, m - p - 1):
                grid[i][n - p - 1] = nums[k]
                k += 1
            for j in range(n - p - 1, p, -1):
                grid[m - p - 1][j] = nums[k]
                k += 1
            for i in range(m - p - 1, p, -1):
                grid[i][p] = nums[k]
                k += 1

        m, n = len(grid), len(grid[0])
        for p in range(min(m, n) >> 1):
            rotate(p, k)
        return grid

# 解法 2 · 逐项维护状态
# 时间 O(mnk)，空间 O(mn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1914.%20Cyclically%20Rotating%20a%20Grid
class SolutionV2:
  def rotateGrid(self, grid: list[list[int]], k: int) -> list[list[int]]:
    m = len(grid)
    n = len(grid[0])
    t = 0  # the top
    l = 0  # the left
    b = m - 1  # the bottom
    r = n - 1  # the right

    while t < b and l < r:
      elementInThisLayer = 2 * (b - t + 1) + 2 * (r - l + 1) - 4
      netRotations = k % elementInThisLayer
      for _ in range(netRotations):
        topLeft = grid[t][l]
        for j in range(l, r):
          grid[t][j] = grid[t][j + 1]
        for i in range(t, b):
          grid[i][r] = grid[i + 1][r]
        for j in range(r, l, - 1):
          grid[b][j] = grid[b][j - 1]
        for i in range(b, t, -1):
          grid[i][l] = grid[i - 1][l]
        grid[t + 1][l] = topLeft
      t += 1
      l += 1
      b -= 1
      r -= 1

    return grid

# 解法 3 · 双指针
# - 时间复杂度：$O(mn)$，其中 $m$ 和 $n$ 分别是 $grid$ 的行数和列数。 - 空间复杂度：$O(m+n)$。 利用 189. 轮转数组 的技巧，可以做到 $O(1)$ 空间。详见 我的题解。
# 时间复杂度：O(mn)，其中 m 和 n 分别是 grid 的行数和列数。 空间复杂度：O(1)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/247/b/1914.md
class SolutionV3:
    def rotateGrid(self, grid: List[List[int]], k: int) -> List[List[int]]:
        m0, n0 = len(grid), len(grid[0])

        # 从外到内枚举圈
        for i in range(min(m0, n0) // 2):
            m, n = m0 - i * 2 - 1, n0 - i * 2 - 1  # 注意这里减一了

            # 返回这一圈顺时针下标 p 对应 grid 的位置 (x, y)
            def index(p: int) -> Tuple[int, int]:
                # 左上角在 (i, i)
                # 边界自测  令 p 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
                if p < n:
                    return i, i + p
                if p < n + m:
                    return i + p - n, i + n
                if p < n * 2 + m:
                    return i + m, i - p + n * 2 + m
                return i - p + (n + m) * 2, i

            def reverse(l: int, r: int) -> None:
                while l < r:
                    x1, y1 = index(l)
                    x2, y2 = index(r)
                    grid[x1][y1], grid[x2][y2] = grid[x2][y2], grid[x1][y1]
                    l += 1
                    r -= 1

            # 189. 轮转数组（改成向左轮转）
            size = (m + n) * 2
            shift = k % size
            reverse(0, shift - 1)
            reverse(shift, size - 1)
            reverse(0, size - 1)

        return grid

Solution = SolutionV1
