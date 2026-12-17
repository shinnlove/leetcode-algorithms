# LeetCode 1049 · 最后一块石头的重量 II / Last Stone Weight II · Medium
# 配套笔记  ../LT_1049_动态规划_最后一块石头的重量_II.md
# 手算样例 1（参数列表 → 参考结果）  [[2,7,4,1,8,1]] → 1
# 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
# 11_动态规划 / 04_背包与计数 · 全局 #677
# https://leetcode.cn/problems/last-stone-weight-ii/
# 动态规划、动态规划优化、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1049.Last%20Stone%20Weight%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight-ii.md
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

# 解法 1 · 动态规划
# 每次粉碎两块石头等价于给它们相反的符号后求和，最终剩余是把石子分成两堆后的差的绝对值。 $n≤ 30$ 但总和只有几千，可转化为容量 $⌊ s/2⌋$ 的 $0$-$1$ 背包：一堆尽量接近一半。 $dp[i][j]$ 表示前 $i$ 块能否（或最大地）凑出不超过 $j$ 的重量。转移选或不选第 $i$ 块。 答案为 $s-2·dp[n][⌊ s/2⌋]$。 两个石头的重量越接近，粉碎后的新重量就越小。同样的，两堆石头的重量越接近，它们粉碎后的新重量也越小。 所以本题可以转换为，计算容量为 `sum / 2` 的背包最多能装多少重量的石头。 定义 `dp[i][j]` 表示从前 i 个石头中选出若干个，使得所选石头重量之和为不超过 j 的最大重量。
# 我们注意到 dp[i][j] 只与上一行 dp[i - 1][·] 有关，因此可以去掉第一维，从大到小枚举容量，将空间复杂度优化到 O(sum)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1049.Last%20Stone%20Weight%20II/README.md
class SolutionV1:
    def lastStoneWeightII(self, stones: list[int]) -> int:
        s = sum(stones)
        m, n = len(stones), s >> 1
        dp = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(1, m + 1):
            for j in range(n + 1):
                # 1. 样例 1 中的一步  j=0, dp[0][0]=0, i=1 → dp[1][0]=0。
                dp[i][j] = dp[i - 1][j]
                if stones[i - 1] <= j:
                    # 2. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i][j] = max(
                        dp[i][j], dp[i - 1][j - stones[i - 1]] + stones[i - 1]
                    )
        return s - 2 * dp[-1][-1]

# 解法 2 · 动态规划优化
# 推演 dp[j] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
# 二维表中第 $i$ 行只依赖第 $i-1$ 行。滚动到一维数组并从大到小枚举容量，即可避免同一块石头被用两次，空间降为 $O(s)$。
# 我们注意到 dp[i][j] 只与上一行 dp[i - 1][·] 有关，因此可以去掉第一维，从大到小枚举容量，将空间复杂度优化到 O(sum)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1049.Last%20Stone%20Weight%20II/README.md
class SolutionV2:
    def lastStoneWeightII(self, stones: list[int]) -> int:
        s = sum(stones)
        m, n = len(stones), s >> 1
        dp = [0] * (n + 1)
        for v in stones:
            for j in range(n, v - 1, -1):
                # 写入 dp[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[j] = max(dp[j], dp[j - v] + v)
        return s - dp[-1] * 2

# 解法 3 · 递归
# 以 dfs(i, total) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# The key insight is that smashing stones is equivalent to partitioning them into two groups and finding the minimum difference between their sums. When two stones collide, the result is the absolute difference of their weights. If we think of assigning a positive or negative sign to each stone, the final result is the absolute value of the sum. This transforms the problem into finding a subset with sum as close to half the t…
# 时间: O(2 ^ n) 空间: O(min(n, m)) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight-ii.md
class SolutionV3:
    def lastStoneWeightII(self, stones: List[int]) -> int:
        stoneSum = sum(stones)
        target = (stoneSum + 1) // 2

        def dfs(i, total):
            if total >= target or i == len(stones):
                return abs(total - (stoneSum - total))
            return min(dfs(i + 1, total), dfs(i + 1, total + stones[i]))

        return dfs(0, 0)

Solution = SolutionV1
