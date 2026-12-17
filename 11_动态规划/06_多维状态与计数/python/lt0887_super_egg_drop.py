# LeetCode 887 · 鸡蛋掉落 / Super Egg Drop · Hard
# 配套笔记  ../LT_0887_动态规划_鸡蛋掉落.md
# 手算样例 1（参数列表 → 参考结果）  [1,2] → 2
# 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
# 11_动态规划 / 06_多维状态与计数 · 全局 #751
# https://leetcode.cn/problems/super-egg-drop/
# 记忆化搜索 + 二分查找、动态规划 + 二分查找、Naive 动态规划 (TLE)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0887.Super%20Egg%20Drop/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/887.%20Super%20Egg%20Drop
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

# 解法 1 · 记忆化搜索 + 二分查找
# 以 dfs(mid - 1, j - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 有 $k$ 个鸡蛋、 $n$ 层楼，求最坏情况下最少扔几次。朴素枚举扔的楼层是 $O(kn^2)$，在约束下偏慢。对固定鸡蛋数，最坏次数关于楼层单调，存在使「碎 / 不碎」两次子问题尽量均衡的楼层。 记忆化 $dfs(i,j)$ 表示 $i$ 层 $j$ 个蛋。对扔的楼层二分，比较碎与不碎的代价，取平衡点后再加一次。一层或一蛋有闭式。 我们设计一个函数 $dfs(i, j)$，表示有 $i$ 层楼以及 $j$ 个鸡蛋时，确定 $f$ 值的最小操作次数，那么答案就是 $dfs(n, k)$。 函数 $dfs(i, j)$ 的执行逻辑如下： 如果 $i \lt 1$，说明楼层已经小于等于 $0$，此时返回 $0$； 如果 $j = 1$，说明只有一个鸡蛋，那么只能从第一层开始一层一层试，最坏情况下需要试 $i$ 次，此时返回 $i$； 否则，我们考虑枚举第一个鸡蛋从第 $x$ 层扔下的情况，其中 $1 ≤ x ≤ i$。
# 如果按照这样的方式枚举，由于状态数有 n × k，每个状态需要枚举 n 次，那么总时间复杂度达到 O(n^2k)，这会超出时间限制，我们考虑如何进行优化。 我们注意到函数 dfs(x - 1, j - 1) 随着 x 的增大而单调递增，而函数 dfs(i - x, j) 随着 x 的增大而单调递减，因此存在一个最优的 x 值使得 max(dfs(x - 1, j - 1), dfs(i - x, j)) 达到最小值。我们可以对 x 进行二分查找，找出这个最优的 x 值。其中 x 是满足 dfs(x - 1, j - 1) ≤ dfs(i - x, j) 的最大整数。这样我们可以将时间复杂度降低到 O(nk log n)。 时间复杂度 O(nk log n)，空间复杂度 O(nk)。其中 n 和 k 分别是楼层数和鸡蛋数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0887.Super%20Egg%20Drop/README.md
class SolutionV1:
    def superEggDrop(self, k: int, n: int) -> int:
        # 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i: int, j: int) -> int:
            if i < 1:
                return 0
            if j == 1:
                return i
            l, r = 1, i
            while l < r:
                mid = (l + r + 1) >> 1
                a = dfs(mid - 1, j - 1)
                b = dfs(i - mid, j)
                if a <= b:
                    l = mid
                else:
                    r = mid - 1
            return max(dfs(l - 1, j - 1), dfs(i - l, j)) + 1

        return dfs(n, k)

# 解法 2 · 动态规划 + 二分查找
# 推演 f[i][j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 同一转移可改成表 $f[i][j]$，按层数与蛋数填，避免递归。一蛋时 $f[i][1]=i$。 内层仍用二分找平衡楼层。答案为 $f[n][k]$，渐近与方法一相同，常数更稳。 我们也可以使用动态规划的方法解决这个问题。 我们定义 $f[i][j]$ 表示有 $i$ 层楼以及 $j$ 个鸡蛋时，确定 $f$ 值的最小操作次数，那么答案就是 $f[n][k]$。 状态转移方程为 $f[i][j] = min_{1 ≤ x ≤ i} max(f[x - 1][j - 1], f[i - x][j]) + 1$。 与方法一类似，我们可以使用二分查找来优化 $x$ 的枚举过程。
# 时间复杂度 O(nk log n)，空间复杂度 O(nk)。其中 n 和 k 分别是楼层数和鸡蛋数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0887.Super%20Egg%20Drop/README.md
class SolutionV2:
    def superEggDrop(self, k: int, n: int) -> int:
        f = [[0] * (k + 1) for _ in range(n + 1)]
        for i in range(1, n + 1):
            f[i][1] = i
        for i in range(1, n + 1):
            for j in range(2, k + 1):
                l, r = 1, i
                while l < r:
                    mid = (l + r + 1) >> 1
                    a, b = f[mid - 1][j - 1], f[i - mid][j]
                    if a <= b:
                        l = mid
                    else:
                        r = mid - 1
                # 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j] = max(f[l - 1][j - 1], f[i - l][j]) + 1
        return f[n][k]

# 解法 3 · Naive 动态规划 (TLE)
# 时间 O(kn^2)，空间 O(kn)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/887.%20Super%20Egg%20Drop
class SolutionV3:
  def superEggDrop(self, k: int, n: int) -> int:
    moves = 0
    dp = [[0] * (k + 1) for _ in range(n + 1)]

    while dp[moves][k] < n:
      moves += 1
      for eggs in range(1, k + 1):
        dp[moves][eggs] = (dp[moves - 1][eggs - 1] +
                           dp[moves - 1][eggs] + 1)

    return moves

Solution = SolutionV1
