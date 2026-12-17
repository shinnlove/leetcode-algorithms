# LeetCode 1931 · 用三种不同颜色为网格涂色 / Painting a Grid With Three Different Colors · Hard
# 配套笔记  ../LT_1931_动态规划_用三种不同颜色为网格涂色.md
# 手算样例 1（参数列表 → 参考结果）  [1,1] → 3
# 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
# 11_动态规划 / 12_状态压缩 · 全局 #922
# https://leetcode.cn/problems/painting-a-grid-with-three-different-colors/
# 状态压缩 + 动态规划、记忆化、动态规划、位运算、记忆化搜索
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1931.Painting%20a%20Grid%20With%20Three%20Different%20Colors/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1931.%20Painting%20a%20Grid%20With%20Three%20Different%20Colors
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/249/c/1931.md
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

# 解法 1 · 状态压缩 + 动态规划
# 相邻格颜色必须不同。逐格涂色状态过多； $m≤ 5$、 $n≤ 1000$，一列只有 $3^m$ 种涂法，其中合法者更少。 先筛出列内相邻不同的掩码，再预处理两列对应位均不同的转移表。 $f[j]$ 表示上一列状态为 $j$ 的方案数，按列滚动相加。 首列只计合法掩码，其后 $n-1$ 轮转移，答案对所有状态求和并取模。 我们注意到，网格的行数不超过 $5$，那么一列中最多有 $3^5=243$ 种不同的颜色方案。 因此，我们定义 $f[i][j]$ 表示前 $i$ 列中，第 $i$ 列的涂色状态为 $j$ 的方案数。状态 $f[i][j]$ 由 $f[i - 1][k]$ 转移而来，其中 $k$ 是第 $i - 1$ 列的涂色状态，且 $k$ 和 $j$ 满足不同颜色相邻的要求。
# 时间复杂度 O((m + n) 3^{2m})，空间复杂度 O(3^m)。其中 m 和 n 分别是网格的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1931.Painting%20a%20Grid%20With%20Three%20Different%20Colors/README.md
class SolutionV1:
    def colorTheGrid(self, m: int, n: int) -> int:
        def f1(x: int) -> bool:
            last = -1
            for _ in range(m):
                if x % 3 == last:
                    return False
                last = x % 3
                x //= 3
            return True

        def f2(x: int, y: int) -> bool:
            for _ in range(m):
                if x % 3 == y % 3:
                    return False
                x, y = x // 3, y // 3
            return True

        mod = 10**9 + 7
        mx = 3**m
        valid = {i for i in range(mx) if f1(i)}
        d = defaultdict(list)
        for x in valid:
            for y in valid:
                if f2(x, y):
                    # 样例 1 中的一步  y=1, d={}, x=0 → d[0]=[1]。
                    d[x].append(y)
        f = [int(i in valid) for i in range(mx)]
        for _ in range(n - 1):
            g = [0] * mx
            for i in valid:
                for j in d[i]:
                    g[i] = (g[i] + f[j]) % mod
            f = g
        return sum(f) % mod

# 解法 2 · 记忆化、动态规划、位运算
# 时间 O(n · 3^m · 2^m)，空间 O(n · 4^m + 4^m · 2^m)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1931.%20Painting%20a%20Grid%20With%20Three%20Different%20Colors
class SolutionV2:
  def colorTheGrid(self, m: int, n: int) -> int:
    def getColor(mask: int, r: int) -> int:
      return mask >> r * 2 & 3

    def setColor(mask: int, r: int, color: int) -> int:
      return mask | color << r * 2

    MOD = 1_000_000_007

    @functools.lru_cache(None)
    def dp(r: int, c: int, prevColMask: int, currColMask: int) -> int:
      if c == n:
        return 1
      if r == m:
        return dp(0, c + 1, currColMask, 0)

      ans = 0

      # 1 := red, 2 := green, 3 := blue
      for color in range(1, 4):
        if getColor(prevColMask, r) == color:
          continue
        if r > 0 and getColor(currColMask, r - 1) == color:
          continue
        ans += dp(r + 1, c, prevColMask, setColor(currColMask, r, color))
        ans %= MOD

      return ans

    return dp(0, 0, 0, 0)

# 解法 3 · 记忆化搜索
# 以 dfs(i - 1, k) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 如果只有红绿两种颜色，可以把这两种颜色分别用 $0$ 和 $1$ 表示，用一个长为 $m$ 的二进制数表示一列的颜色。 例如 $m=5$，二进制数 $01010_{(2)}$ 表示红绿红绿红。 本题有红绿蓝三种颜色，可以分别用 $0,1,2$ 表示，用一个长为 $m$ 的三进制数表示一列的颜色。 例如 $m=5$，三进制数 $01202_{(3)}$ 表示红绿蓝红蓝。 首先预处理所有合法的（没有相邻相同颜色的）三进制数，记在数组 $valid$ 中。 然后对于每个 $valid[i]$，预处理它的下一列颜色，要求左右相邻颜色不同。把 $valid$ 的下标记在数组 $nxt[i]$ 中。 预处理这些数据之后，就可以 DP 了。 对于 $m× n$ 的网格，如果最后一列填的是三进制数 $valid[j]$，那么问题为：对于 $m× (n-1)$ 的网格，最后一列填的是三进制数 $valid[j]$ 的情况下的涂色方案数。
# 设合法单列状态数 S≤3·2^(m−1)。预计算相容性 O(mS²)，对 n 列转移 O(nS²)，兼容表和记忆化空间 O(S²+nS)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/249/c/1931.md
class SolutionV3:
    def colorTheGrid(self, m: int, n: int) -> int:
        pow3 = [3 ** i for i in range(m)]
        valid = []
        for color in range(3 ** m):
            for i in range(1, m):
                if color // pow3[i] % 3 == color // pow3[i - 1] % 3:  # 相邻颜色相同
                    break
            else:  # 没有中途 break，合法
                valid.append(color)

        nv = len(valid)
        nxt = [[] for _ in range(nv)]
        for i, color1 in enumerate(valid):
            for j, color2 in enumerate(valid):
                for p3 in pow3:
                    if color1 // p3 % 3 == color2 // p3 % 3:  # 相邻颜色相同
                        break
                else:  # 没有中途 break，合法
                    nxt[i].append(j)

        MOD = 1_000_000_007
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache  # 缓存装饰器，避免重复计算 dfs（一行代码实现记忆化）
        def dfs(i: int, j: int) -> int:
            if i == 0:
                return 1  # 找到了一个合法涂色方案
            return sum(dfs(i - 1, k) for k in nxt[j]) % MOD
        return sum(dfs(n - 1, j) for j in range(nv)) % MOD

Solution = SolutionV1
