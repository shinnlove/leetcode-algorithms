# LeetCode 826 · 安排工作以达到最大收益 / Most Profit Assigning Work · Medium
# 配套笔记  ../LT_0826_贪心_安排工作以达到最大收益.md
# 手算样例 1（参数列表 → 参考结果）  [[2,4,6,8,10],[10,20,30,40,50],[4,5,6,7]] → 100
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #699
# https://leetcode.cn/problems/most-profit-assigning-work/
# 排序 + 双指针、动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0826.Most%20Profit%20Assigning%20Work/README.md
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

# 解法 1 · 排序 + 双指针
# 每个工人只能做难度不超过其能力的工作，并取其中利润最大者。 $n,m≤ 10^4$，对每个工人扫描全部工作偏慢。 将工人与工作分别按能力、难度排序后双指针推进：能力单调不减，可维护当前可达的最大利润。每个工人 $O(1)$ 取该最大值。 我们可以将工作按照能力升序排列，然后将工作按照难度升序排列。 然后我们遍历工人，对于每个工人，我们找出他能完成的工作中收益最大的那个，然后将这个收益加到答案中。
# 时间复杂度 O(n log n + m log m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 profit 和 worker 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0826.Most%20Profit%20Assigning%20Work/README.md
class SolutionV1:
    def maxProfitAssignment(
        self, difficulty: list[int], profit: list[int], worker: list[int]
    ) -> int:
        # 1. 先把 worker 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        worker.sort()
        jobs = sorted(zip(difficulty, profit))
        ans = mx = i = 0
        for w in worker:
            while i < len(jobs) and jobs[i][0] <= w:
                # 2. mx 是滚动维护的历史最大值。新候选 jobs[i][1] 不能改进时保留原值。
                mx = max(mx, jobs[i][1])
                i += 1
            # 3. 本轮对 ans 的贡献是 mx。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += mx
        return ans

# 解法 2 · 动态规划
# 双指针需要排序。难度上限为 $10^5$，也可用数组 $f[d]$ 记录难度恰为 $d$ 的最大利润，再前缀取最大值，得到「能力不超过 $i$ 时的最佳利润」。 每个工人直接查表，省去对工人排序，适合难度范围不大的情形。 我们不妨记 $m = max(difficulty)$，定义一个长度为 $m + 1$ 的数组 $f$，其中 $f[i]$ 表示难度小于等于 $i$ 的工作中收益的最大值，初始时 $f[i] = 0$。 然后我们遍历工作，对于每个工作 $(d, p)$，我们更新 $f[d] = max(f[d], p)$。 接下来，我们从 $1$ 到 $m$ 遍历，对于每个 $i$，我们更新 $f[i] = max(f[i], f[i - 1])$。 最后，我们遍历工人，对于每个工人 $w$，我们将 $f[min(w, m)]$ 加到答案中。
# 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 profit 的长度，而 M 是数组 difficulty 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0826.Most%20Profit%20Assigning%20Work/README.md
class SolutionV2:
    def maxProfitAssignment(
        self, difficulty: list[int], profit: list[int], worker: list[int]
    ) -> int:
        m = max(difficulty)
        f = [0] * (m + 1)
        for d, p in zip(difficulty, profit):
            # 1. 写入 f[d] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[d] = max(f[d], p)
        for i in range(1, m + 1):
            # 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i] = max(f[i], f[i - 1])
        return sum(f[min(w, m)] for w in worker)

Solution = SolutionV1
