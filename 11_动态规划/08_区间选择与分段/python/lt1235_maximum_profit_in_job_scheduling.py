# LeetCode 1235 · 规划兼职工作 / Maximum Profit in Job Scheduling · Hard
# 配套笔记  ../LT_1235_动态规划_规划兼职工作.md
# 工作按结束时间排序，用二分找到可衔接前驱。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,3],[3,4,5,6],[50,10,40,70]] → 120
# 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
# 11_动态规划 / 08_区间选择与分段 · 全局 #325
# https://leetcode.cn/problems/maximum-profit-in-job-scheduling/
# 记忆化搜索 + 二分查找、动态规划 + 二分查找、动态规划 (自顶向下)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1235.Maximum%20Profit%20in%20Job%20Scheduling/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-profit-in-job-scheduling.md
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
# 工作区间不可重叠， $n ≤ 5× 10^4$，按时间枚举子集不可行。做到第 $i$ 份与否只影响其后开始时间不早于其结束时间的工作。 按开始时间排序后， $dfs(i)$ 在「跳过 $i$」与「做 $i$ 再跳到第一份 $start≥ end_i$ 的工作」之间取大。后者的下标用二分在有序开始时间上查找。记忆化使每个 $i$ 只算一次。 我们先将工作按照开始时间从小到大排序，然后设计一个函数 $dfs(i)$ 表示从第 $i$ 份工作开始，可以获得的最大报酬。答案即为 $dfs(0)$。 函数 $dfs(i)$ 的计算过程如下： 对于第 $i$ 份工作，我们可以选择做，也可以选择不做。如果不做，最大报酬就是 $dfs(i + 1)$；如果做，我们可以通过二分查找，找到在第 $i$ 份工作结束时间之后开始的第一份工作，记为 $j$，那么最大报酬就是 $profit[i] + dfs(j)$。取两者的较大值即可。
# 时间复杂度 O(n log n)。其中 n 是工作的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1235.Maximum%20Profit%20in%20Job%20Scheduling/README.md
class SolutionV1:
    def jobScheduling(
        self, startTime: list[int], endTime: list[int], profit: list[int]
    ) -> int:
        # 1. 相同参数对应的子问题可以直接复用。修改外层共享状态时，要检查它是否也会影响缓存结果。
        @cache
        def dfs(i):
            if i >= n:
                return 0
            # 2. 样例 1 中的一步  jobs[0]=(1,3,50), i=0 → e=3, p=50。
            _, e, p = jobs[i]
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(jobs, e, lo=i + 1, key=lambda x: x[0])
            return max(dfs(i + 1), p + dfs(j))

        jobs = sorted(zip(startTime, endTime, profit))
        n = len(profit)
        return dfs(0)

# 解法 2 · 动态规划 + 二分查找
# 方法一按开始时间排序，并从末尾填一张后缀表。这里改按结束时间排序， $dp[i]$ 表示前 $i$ 份工作的最优报酬：不做则继承 $dp[i-1]$，做则加上在其开始前结束的最后一份工作的 $dp[j]$， $j$ 仍由二分得到。 方法一按开始时间排序并从末尾填表。这里改按结束时间排序，定义前缀表。 先将工作排序，这次我们按照结束时间从小到大排序，然后定义 $dp[i]$，表示前 $i$ 份工作中，可以获得的最大报酬。答案即为 $dp[n]$。初始化 $dp[0]=0$。 对于第 $i$ 份工作，我们可以选择做，也可以选择不做。如果不做，最大报酬就是 $dp[i]$；如果做，我们可以通过二分查找，找到在第 $i$ 份工作开始时间之前结束的最后一份工作，记为 $j$，那么最大报酬就是 $profit[i] + dp[j]$。取两者的较大值即可。
# 时间复杂度 O(n log n)。其中 n 是工作的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1235.Maximum%20Profit%20in%20Job%20Scheduling/README.md
class SolutionV2:
    def jobScheduling(
        self, startTime: list[int], endTime: list[int], profit: list[int]
    ) -> int:
        jobs = sorted(zip(endTime, startTime, profit))
        n = len(profit)
        dp = [0] * (n + 1)
        for i, (_, s, p) in enumerate(jobs):
            # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            j = bisect_right(jobs, s, hi=i, key=lambda x: x[0])
            # 写入 dp[i + 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            dp[i + 1] = max(dp[i], dp[j] + p)
        return dp[n]

# 解法 3 · 动态规划 (自顶向下)
# This is a classic interval scheduling problem. For each job, we have two choices: skip it or take it. If we take a job, we earn its profit but must skip all overlapping jobs. By sorting jobs by start time and using memoization, we can efficiently explore all valid schedules.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-profit-in-job-scheduling.md
class SolutionV3:
    def jobScheduling(self, startTime: List[int], endTime: List[int], profit: List[int]) -> int:
        intervals = sorted(zip(startTime, endTime, profit))
        cache = {}

        def dfs(i):
            if i == len(intervals):
                return 0
            if i in cache:
                # 1. 需要交出的状态是 cache[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return cache[i]

            # don't include
            res = dfs(i + 1)

            # include
            j = i + 1
            while j < len(intervals):
                if intervals[i][1] <= intervals[j][0]:
                    break
                j += 1

            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            cache[i] = res = max(res, intervals[i][2] + dfs(j))
            return res

        return dfs(0)

Solution = SolutionV1
