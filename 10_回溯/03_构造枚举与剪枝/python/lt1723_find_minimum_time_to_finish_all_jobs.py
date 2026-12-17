# LeetCode 1723 · 完成所有工作的最短时间 / Find Minimum Time to Finish All Jobs · Hard
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #935
# https://leetcode.cn/problems/find-minimum-time-to-finish-all-jobs/
# DFS + 剪枝
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1723.Find%20Minimum%20Time%20to%20Finish%20All%20Jobs/README.md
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

# 解法 1 · DFS + 剪枝
# 长任务优先安排。递归把当前任务尝试分配给每名工人，用当前最好上限剪枝；工人负载相同的对称状态、空工人重复分配没有必要反复搜索。 本题与 2305. 公平分发饼干 基本一致，不同的地方仅在于 $k$ 值的大小。 剪枝优化：优化分配花费时间较大的工作，因此可以先对 $jobs$ 按照降序排列。
# n个任务k名工人，最坏O(k^n+n log n)时间；任务排序栈O(log n)，递归和工人负载O(n+k)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1723.Find%20Minimum%20Time%20to%20Finish%20All%20Jobs/README.md
class SolutionV1:
    def minimumTimeRequired(self, jobs: list[int], k: int) -> int:
        def dfs(i):
            nonlocal ans
            if i == len(jobs):
                ans = min(ans, max(cnt))
                return
            for j in range(k):
                if cnt[j] + jobs[i] >= ans:
                    continue
                cnt[j] += jobs[i]
                dfs(i + 1)
                cnt[j] -= jobs[i]
                if cnt[j] == 0:
                    break

        cnt = [0] * k
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        jobs.sort(reverse=True)
        ans = inf
        dfs(0)
        return ans

Solution = SolutionV1



# 解法 2 · 深度优先搜索、排序
# 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(k^{／jobs／})，空间 O(k)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1723.%20Find%20Minimum%20Time%20to%20Finish%20All%20Jobs
class SolutionV2:
  def minimumTimeRequired(self, jobs: list[int], k: int) -> int:
    ans = sum(jobs)
    times = [0] * k  # times[i] := accumulate time of workers[i]

    # Assign the most time-consuming job first.
    # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    jobs.sort(reverse=True)

    def dfs(s: int) -> None:
      nonlocal ans
      if s == len(jobs):
        ans = min(ans, max(times))
        return
      for i in range(k):
        # There is no need to explore assigning jobs[s] to workers[i] further as
        # it would not yield better results.
        if times[i] + jobs[s] >= ans:
          continue
        times[i] += jobs[s]
        dfs(s + 1)
        times[i] -= jobs[s]
        # It's always non-optimal to have a worker with no jobs.
        if times[i] == 0:
          return

    dfs(0)
    return ans

# 解法 3 · 二分查找、排序、回溯
# 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(k^n * logr), the real complexity should be much less, but hard to analyze，空间 O(n + k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-minimum-time-to-finish-all-jobs.cpp
# Time:  O(k^n * logr), the real complexity shoud be much less, but hard to analyze
# Space: O(n + k)

class SolutionV3(object):
    def minimumTimeRequired(self, jobs, k):
        """
        :type jobs: List[int]
        :type k: int
        :rtype: int
        """
        def backtracking(jobs, i, cap, counts):
            if i == len(jobs):
                return True
            for j in range(len(counts)):
                if counts[j]+jobs[i] <= cap:
                    counts[j] += jobs[i]
                    if backtracking(jobs, i+1, cap, counts):
                        return True
                    counts[j] -= jobs[i]
                if counts[j] == 0:
                    break
            return False

        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        jobs.sort(reverse=True)
        left, right = max(jobs), sum(jobs)
        while left <= right:
            mid = left + (right-left)//2
            if backtracking(jobs, 0, mid, [0]*k):
                right = mid-1
            else:
                left = mid+1
        return left


