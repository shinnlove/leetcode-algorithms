# LeetCode 621 · 任务调度器 / Task Scheduler · Medium
# 配套笔记  ../LT_0621_堆与TopK_任务调度器.md
# 相同任务有冷却，区分数学计数与实际时间线。
# 手算样例 1（参数列表 → 参考结果）  [["A","A","A","B","B","B"],2] → 8
# 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
# 09_堆与TopK / 02_多路归并与调度 · 全局 #216
# https://leetcode.cn/problems/task-scheduler/
# 贪心 + 构造、Max-堆、贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0621.Task%20Scheduler/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md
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

# 解法 1 · 贪心 + 构造
# 相同任务之间至少间隔 $n$，直接模拟时间轴在任务数较大时偏慢，且冷却空档要显式填。 次数最多的任务决定「框架」： $(x-1)$ 个完整间隔加上最后一批 $s$ 个并列最多者。若任务总数更大，空档会被其余任务填满，故答案取 $max(m, (x-1)(n+1)+s)$。 不妨设 $m$ 是任务的个数，统计每种任务出现的次数，记录在数组 `cnt` 中。 假设出现次数最多的任务为 `A`，出现次数为 $x$，则至少需要 $(x-1)×(n+1) + 1$ 个时间单位才能安排完所有任务。如果出现次数最多的任务有 $s$ 个，则需要再加上出现次数最多的任务的个数。 答案是 $max ((x-1) ×(n+1)+s, m)$。
# 时间复杂度 O(m+／\Sigma／)。其中 ／\Sigma／ 是任务的种类数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0621.Task%20Scheduler/README.md
class SolutionV1:
    def leastInterval(self, tasks: list[str], n: int) -> int:
        # 样例 1 中的一步  tasks=["A","A","A","B","B","B"] → cnt={"A":3,"B":3}。
        cnt = Counter(tasks)
        x = max(cnt.values())
        s = sum(v == x for v in cnt.values())
        return max(len(tasks), (x - 1) * (n + 1) + s)

# 解法 2 · Max-堆
# We always want to run the task that still has the most remaining occurrences, because those are the hardest to fit into the schedule (they need more slots with cooldown gaps). So we: - Keep a max-heap of tasks by their remaining count (most frequent on top). - At each time unit, we take the most frequent available task and run it. - After running a task, it goes into a cooldown queue with the time when it will be available …
# 时间: O(m) 空间: O(1) since we have at most 26 different characters.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md
class SolutionV2:
    def leastInterval(self, tasks: List[str], n: int) -> int:
        count = Counter(tasks)
        maxHeap = [-cnt for cnt in count.values()]
        heapq.heapify(maxHeap)

        time = 0
        q = deque()  # pairs of [-cnt, idleTime]
        while maxHeap or q:
            time += 1

            if not maxHeap:
                time = q[0][1]
            else:
                cnt = 1 + heapq.heappop(maxHeap)
                if cnt:
                    q.append([cnt, time + n])
            if q and q[0][1] == time:
                heapq.heappush(maxHeap, q.popleft()[0])
        return time

# 解法 3 · 贪心
# Instead of simulating the whole schedule, we can think in terms of slots: - Let `maxf` be the maximum frequency of any task (e.g., if `A` appears 5 times, `B` 3 times, then `maxf = 5`). - Imagine placing all copies of the most frequent task in a row: `A _ _ A _ _ A _ _ A _ _ A` - There are `maxf - 1` gaps between these most frequent tasks. - Each gap must be at least size `n` to satisfy the cooldown. - So initial idle slots…
# 时间: O(m) 空间: O(1) since we have at most 26 different characters.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/task-scheduling.md
class SolutionV3:
    def leastInterval(self, tasks: List[str], n: int) -> int:
        count = [0] * 26
        for task in tasks:
            # 1. count 以 ord(task) - ord('A') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[ord(task) - ord('A')] += 1

        # 2. 先确定 count 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        count.sort()
        maxf = count[25]
        idle = (maxf - 1) * n

        for i in range(24, -1, -1):
            idle -= min(maxf - 1, count[i])
        return max(0, idle) + len(tasks)

Solution = SolutionV1
