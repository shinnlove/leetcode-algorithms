# LeetCode 1335 · 工作计划的最低难度 / Minimum Difficulty of a Job Schedule · Hard
# 配套笔记  ../LT_1335_动态规划_工作计划的最低难度.md
# 手算样例 1（参数列表 → 参考结果）  [[6,5,4,3,2,1],2] → 7
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #1495
# https://leetcode.cn/problems/minimum-difficulty-of-a-job-schedule/
# 动态规划、动态规划 (自顶向下)、动态规划 (自顶向下 Optimized)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1335.Minimum%20Difficulty%20of%20a%20Job%20Schedule/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-difficulty-of-a-job-schedule.md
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
# 把工作序列切成 $d$ 段，每段难度为段内最大值，总和尽量小。工作不可重排， $n ≤ 300$、 $d ≤ 10$，枚举切分点仍过多。前 $i$ 份工作用 $j$ 天的最优只依赖「最后一天做完 $[k..i]$」。 令 $f[i][j]$ 为该最优。倒序枚举 $k$ 时可同步维护段内最大值，转移到 $f[k-1][j-1]$。工作数不足天数则无解。
# 时间复杂度 O(n^2d)，空间复杂度 O(nd)。其中 n 和 d 分别为工作数量和需要计划的天数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1335.Minimum%20Difficulty%20of%20a%20Job%20Schedule/README.md
class SolutionV1:
    def minDifficulty(self, jobDifficulty: list[int], d: int) -> int:
        # 1. 样例 1 中的一步  jobDifficulty=[6,5,4,3,2,1] → n=6。
        n = len(jobDifficulty)
        f = [[inf] * (d + 1) for _ in range(n + 1)]
        f[0][0] = 0
        for i in range(1, n + 1):
            for j in range(1, min(d + 1, i + 1)):
                mx = 0
                for k in range(i, 0, -1):
                    # 2. mx 是滚动维护的历史最大值。新候选 jobDifficulty[k - 1] 不能改进时保留原值。
                    mx = max(mx, jobDifficulty[k - 1])
                    f[i][j] = min(f[i][j], f[k - 1][j - 1] + mx)
        return -1 if f[n][d] >= inf else f[n][d]

# 解法 2 · 动态规划 (自顶向下)
# We need to split `n` jobs across `d` days, where each day must have at least one job, and the difficulty of a day is the maximum difficulty among all jobs scheduled that day. This is a classic partitioning problem. At each step, we decide how many consecutive jobs to assign to the current day, then recursively solve for the remaining jobs and days. We track the maximum job difficulty seen so far for the current day and expl…
# 时间: O(n * d * m) 空间: O(n * d * m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-difficulty-of-a-job-schedule.md
class SolutionV2:
    def minDifficulty(self, jobDifficulty: List[int], d: int) -> int:
        if len(jobDifficulty) < d:
            return -1

        n = len(jobDifficulty)
        dp = {}

        def dfs(i, d, cur_max):
            if i == n:
                return 0 if d == 0 else float("inf")
            if d == 0:
                return float("inf")
            if (i, d, cur_max) in dp:
                # 1. 需要交出的状态是 dp[(i, d, cur_max)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[(i, d, cur_max)]

            # 2. cur_max 是滚动维护的历史最大值。新候选 jobDifficulty[i] 不能改进时保留原值。
            cur_max = max(cur_max, jobDifficulty[i])
            res = min(
                dfs(i + 1, d, cur_max),
                cur_max + dfs(i + 1, d - 1, -1)
            )
            dp[(i, d, cur_max)] = res
            return res

        return dfs(0, d, -1)

# 解法 3 · 动态规划 (自顶向下 Optimized)
# The previous approach tracks `cur_max` as part of the state, which can lead to many states. We can optimize by restructuring: instead of tracking the current maximum, we iterate over all possible ending positions for the current day. For each starting position `i` and remaining days `d`, we try ending the day at positions `i, i+1, ..., n-d` (leaving enough jobs for remaining days). While iterating, we maintain a running max…
# 时间: O(n ^ 2 * d) 空间: O(n * d)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-difficulty-of-a-job-schedule.md
class SolutionV3:
    def minDifficulty(self, jobDifficulty: List[int], d: int) -> int:
        if len(jobDifficulty) < d:
            return -1

        n = len(jobDifficulty)
        dp = {}

        def dfs(i, d):
            if (i, d) in dp:
                # 1. 需要交出的状态是 dp[(i, d)]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[(i, d)]

            maxi = jobDifficulty[i]
            if d == 1:
                idx = i
                while i < n:
                    # 2. maxi 是滚动维护的历史最大值。新候选 jobDifficulty[i] 不能改进时保留原值。
                    maxi = max(maxi, jobDifficulty[i])
                    i += 1
                dp[(idx, d)] = maxi
                return maxi

            res = float("inf")
            # 3. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for j in range(i + 1, n):
                res = min(res, maxi + dfs(j, d - 1))
                maxi = max(maxi, jobDifficulty[j])
            dp[(i, d)] = res
            return res

        return dfs(0, d)

Solution = SolutionV1
