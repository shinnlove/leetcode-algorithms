# LeetCode 1882 · 使用服务器处理任务 / Process Tasks Using Servers · Medium
# 配套笔记  ../LT_1882_堆与TopK_使用服务器处理任务.md
# 手算样例 1（参数列表 → 参考结果）  [[3,3,2],[1,2,3,2,1,2]] → [2,2,0,2,1,2]
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #1656
# https://leetcode.cn/problems/process-tasks-using-servers/
# 优先队列（小根堆）、枚举所有候选 (模拟)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1882.Process%20Tasks%20Using%20Servers/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/process-tasks-using-servers.md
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

# 解法 1 · 优先队列（小根堆）
# 任务按时间 $0,1,2,\ldots$ 到达，空闲时选权重最小、下标最小的服务器；若都忙则等最早空闲者。每次线性找服务器为 $O(n)$，任务数达 $10^5$ 不可行。 空闲堆存 $(\text{权重},\text{下标})$，忙碌堆存 $(\text{空闲时刻},\text{权重},\text{下标})$。到第 $j$ 个任务时先把已完成的搬回空闲堆；若仍无空闲，则从忙碌堆取出最早结束者并接上该任务。同一台服务器被连续占用时，空闲时刻是任务时长之和，最大约为 $4× 10^{10}$，因此该字段用 $64$ 位整数。
# 时间复杂度 O((n + m) log n)。其中 n 为服务器的数量， m 为任务的数量。空间复杂度 O(n)。其中 n 和 m 分别为服务器和任务的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1882.Process%20Tasks%20Using%20Servers/README.md
class SolutionV1:
    def assignTasks(self, servers: list[int], tasks: list[int]) -> list[int]:
        # 样例 1 中的一步  servers=[3,3,2] → idle=[(3,0),(3,1),(2,2)]。
        idle = [(x, i) for i, x in enumerate(servers)]
        heapify(idle)
        busy = []
        ans = []
        for j, t in enumerate(tasks):
            while busy and busy[0][0] <= j:
                _, s, i = heappop(busy)
                heappush(idle, (s, i))
            if idle:
                s, i = heappop(idle)
                heappush(busy, (j + t, s, i))
            else:
                w, s, i = heappop(busy)
                heappush(busy, (w + t, s, i))
            ans.append(i)
        return ans

# 解法 2 · 枚举所有候选 (模拟)
# We simulate the process step by step. For each task, we advance `time` to when the task becomes available, mark all servers that have finished as available, then pick the best available server (lowest weight, then lowest index). If no server is free, we wait until the earliest one finishes. This direct simulation is easy to understand but slow due to repeated linear scans.
# 时间: O(m * n) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/process-tasks-using-servers.md
class SolutionV2:
    def assignTasks(self, servers: List[int], tasks: List[int]) -> List[int]:
        n, m = len(servers), len(tasks)
        available = [True] * n
        finishTime = [0] * n
        res = []
        time = 0

        for t in range(m):
            # time 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
            time = max(time, t)

            for i in range(n):
                if finishTime[i] <= time:
                    available[i] = True

            if not any(available):
                time = min(finishTime)
                for i in range(n):
                    if finishTime[i] <= time:
                        available[i] = True

            minIdx = -1
            for i in range(n):
                if (available[i] and
                    (minIdx == -1 or servers[i] < servers[minIdx] or
                    (servers[i] == servers[minIdx] and i < minIdx))
                ):
                    minIdx = i

            res.append(minIdx)
            available[minIdx] = False
            finishTime[minIdx] = time + tasks[t]

        return res

Solution = SolutionV1



# 解法 3 · 堆
# 本题需要维护两类数据： 1. 空闲服务器。我们需要快速找到所有空闲服务器中权重最小的那台，如果有多台权重相同的服务器，取其中下标最小的服务器。这可以用一个最小堆 $idle$ 维护，堆中保存 pair $(服务器权重,服务器下标)$。 2. 繁忙服务器。设当前时刻为 $now$，我们需要快速找到所有完成任务的时刻 $≤ now$ 的繁忙服务器，把这些服务器移至 $idle$。这可以用一个最小堆 $busy$ 维护，堆中保存 pair $(服务器完成任务的时刻,服务器下标)$。 一开始 $now=0$。我们依次处理每个任务，处理 $tasks[i]$ 的流程如下： 1. 更新当前时刻为 $max(now, i)$。 2. 释放 $busy$ 中的完成任务的时刻 $≤ now$ 的所有服务器，移至 $idle$。 3. 如果 $idle$ 仍然为空，那么把当前时刻跳至 $busy$ 的堆顶时刻，重复第二步。这可以保证我们有空闲服务器。
# 时间复杂度：O(n + mlog n) 或 O((n+m)log n)，其中 n 是 servers 的长度，m 是 tasks 的长度。虽然写了个二重循环，但每个任务至多入堆出堆一次，所以二重循环的循环次数为 O(m)。由于有 n 台服务器，所以堆的大小至多为 n，所以每次入堆出堆的时间复杂度为 O(log n)。初始化 idle 需要 O(n) 或 O(nlog n) 的时间，取决于是否使用了 O(n) 堆化的算法。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/243/c/1882.md
class SolutionV3:
    def assignTasks(self, servers: List[int], tasks: List[int]) -> List[int]:
        # 初始化空闲服务器堆，保存 (服务器权重, 服务器下标)
        idle = [(w, i) for i, w in enumerate(servers)]
        heapify(idle)

        busy = []  # 繁忙服务器堆，保存 (服务器完成任务的时刻, 服务器下标)
        now = 0  # 当前时刻

        # 把已经完成任务的服务器从 busy 移至 idle
        def release() -> None:
            while busy and busy[0][0] <= now:
                _, i = heappop(busy)
                heappush(idle, (servers[i], i))

        # 依次处理每个任务
        for i, t in enumerate(tasks):
            # now 是滚动维护的历史最大值。新候选 i 不能改进时保留原值。
            now = max(now, i)
            release()
            if not idle:
                now = busy[0][0]  # 跳到 busy 的堆顶时刻，从而保证我们有空闲服务器
                release()
            _, j = heappop(idle)
            heappush(busy, (now + t, j))
            tasks[i] = j  # 直接把答案记在 tasks 中
        return tasks
