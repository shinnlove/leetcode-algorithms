# LeetCode 1240 · 铺瓷砖 / Tiling a Rectangle with the Fewest Squares · Hard
# 配套笔记  ../LT_1240_动态规划_铺瓷砖.md
# 手算样例 1（参数列表 → 参考结果）  [2,3] → 3
# 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
# 11_动态规划 / 12_状态压缩 · 全局 #1571
# https://leetcode.cn/problems/tiling-a-rectangle-with-the-fewest-squares/
# 递归回溯 + 状态压缩、题解实现、记忆化、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1240.Tiling%20a%20Rectangle%20with%20the%20Fewest%20Squares/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1240.%20Tiling%20a%20Rectangle%20with%20the%20Fewest%20Squares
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

# 解法 1 · 递归回溯 + 状态压缩
# 以 dfs(i, j + 1, t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 用尽量少的正方形铺满 $n× m$ 矩形， $n,m ≤ 13$，状态可用每行一个比特掩码表示占用。朴素切分方案过多，但可用已用块数剪枝。 按行优先扫描第一个空格，枚举从该格能放下的边长，写入 $filled$ 后递归下一空位；回溯时异或清除。若当前块数已不优于已知答案则停止。状态压缩使「是否占用」成为位运算，回溯保证覆盖完整。
# 令 S 为实际访问的铺砖局面数（受长宽指数影响），每局面检查或试放最多 O(mn·min(m,n))，总上界 O(Smn·min(m,n))。网格与搜索路径 O(mn)，若记忆局面另占 O(S·min(m,n))。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1240.Tiling%20a%20Rectangle%20with%20the%20Fewest%20Squares/README.md
class SolutionV1:
    def tilingRectangle(self, n: int, m: int) -> int:
        def dfs(i: int, j: int, t: int):
            nonlocal ans
            if j == m:
                i += 1
                j = 0
            if i == n:
                ans = t
                return
            if filled[i] >> j & 1:
                dfs(i, j + 1, t)
            elif t + 1 < ans:
                r = c = 0
                for k in range(i, n):
                    if filled[k] >> j & 1:
                        break
                    r += 1
                for k in range(j, m):
                    if filled[i] >> k & 1:
                        break
                    c += 1
                mx = r if r < c else c
                for w in range(1, mx + 1):
                    for k in range(w):
                        filled[i + w - 1] |= 1 << (j + k)
                        filled[i + k] |= 1 << (j + w - 1)
                    dfs(i, j + w, t + 1)
                for x in range(i, i + mx):
                    for y in range(j, j + mx):
                        filled[x] ^= 1 << y

        # 样例 1 中的一步  n=2, m=3 → ans=6。
        ans = n * m
        filled = [0] * n
        dfs(0, 0, 0)
        return ans

# 解法 2 · DFS与位运算
# 以 dfs(i, j + 1, t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 方法一从小到大放置正方形。较大块更能立刻降低剩余空洞，对 $ans$ 的剪枝更早生效。方法二先铺满当前位置能放的最大正方形，再从大到小收缩边框并继续搜索，转移集合相同，只是枚举顺序利于剪枝。
# 令 S 为实际访问的铺砖局面数（受长宽指数影响），每局面检查或试放最多 O(mn·min(m,n))，总上界 O(Smn·min(m,n))。网格与搜索路径 O(mn)，若记忆局面另占 O(S·min(m,n))。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1240.Tiling%20a%20Rectangle%20with%20the%20Fewest%20Squares/README.md
class SolutionV2:
    def tilingRectangle(self, n: int, m: int) -> int:
        def dfs(i: int, j: int, t: int):
            nonlocal ans
            if j == m:
                i += 1
                j = 0
            if i == n:
                ans = t
                return
            if filled[i] >> j & 1:
                dfs(i, j + 1, t)
            elif t + 1 < ans:
                r = c = 0
                for k in range(i, n):
                    if filled[k] >> j & 1:
                        break
                    r += 1
                for k in range(j, m):
                    if filled[i] >> k & 1:
                        break
                    c += 1
                mx = min(r, c)
                for x in range(i, i + mx):
                    for y in range(j, j + mx):
                        filled[x] |= 1 << y
                for w in range(mx, 0, -1):
                    dfs(i, j + w, t + 1)
                    for k in range(w):
                        filled[i + w - 1] ^= 1 << (j + k)
                        if k < w - 1:
                            filled[i + k] ^= 1 << (j + w - 1)

        ans = n * m
        filled = [0] * n
        dfs(0, 0, 0)
        return ans

# 解法 3 · 记忆化、动态规划
# 时间 O(max(n, m) · 2^{max(n, m)})，空间 O(max(n, m) · 2^{max(n, m)})
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1240.%20Tiling%20a%20Rectangle%20with%20the%20Fewest%20Squares
class SolutionV3:
  def tilingRectangle(self, n: int, m: int) -> int:
    @functools.lru_cache(None)
    def dp(heights: int) -> int:
      minHeight = min(heights)
      if minHeight == n:  # All filled.
        return 0

      ans = m * n
      heightsList = list(heights)
      start = heightsList.index(minHeight)

      # Try to put square of different size that doesn't exceed the width/height.
      for sz in range(1, min(m - start + 1, n - minHeight + 1)):
        # heights[start..start + sz) must has the same height.
        if heights[start + sz - 1] != minHeight:
          break
        # Put a square of size `sz` to cover heights[start..start + sz).
        heightsList[start:start + sz] = [minHeight + sz] * sz
        # ans 是滚动维护的历史最小值。新候选 dp(tuple(heightsList)) 不能改进时保留原值。
        ans = min(ans, dp(tuple(heightsList)))

      return 1 + ans

    return dp(tuple([0] * m))

Solution = SolutionV1
