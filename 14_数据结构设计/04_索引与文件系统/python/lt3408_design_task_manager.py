# LeetCode 3408 · 设计任务管理器 / Design Task Manager · Medium
# 配套笔记  ../LT_3408_数据结构设计_设计任务管理器.md
# 自测  先建立一个已有条目，再尝试访问不存在的分支。确认只读操作不会意外创建新条目。
# 14_数据结构设计 / 04_索引与文件系统 · 全局 #802
# https://leetcode.cn/problems/design-task-manager/
# 哈希表 + 有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3408.Design%20Task%20Manager/README.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 哈希表 + 有序集合
# 操作次数达 $2× 10^5$，需要按优先级与任务编号取最大者，同时按 $taskId$ 修改或删除。若每次 $execTop$ 都扫描全部任务，无法满足时限。 哈希表能 $O(1)$ 找到任务的用户与优先级，但不能单独给出全局最值；堆或有序集合能维护最值，但修改时必须能定位旧元组。 因此用哈希表 $d$ 存 $taskId\mapsto(userId,priority)$，用有序集合存 $(-priority,-taskId)$，使高优先级、大编号排在最前。增删改都先改表再同步集合， $execTop$ 弹出集合首元即可。 我们用一个哈希表 $d$ 来存储任务信息，键为任务 ID，值为一个二元组 $(userId, priority)$，表示该任务所属的用户 ID 以及任务的优先级。 我们用一个有序集合 $st$ 来存储当前系统中的所有任务，元素为一个二元组 $(-priority, -taskId)$，表示任务的优先级和任务 ID 的相反数。
# 时间复杂度方面，初始化操作需要 O(n log n) 的时间，其中 n 是初始任务的数量。每个添加、编辑、删除和执行操作都需要 O(log m) 的时间，其中 m 是当前系统中的任务数量。由于总操作次数不超过 2 × 10^5，因此整体时间复杂度是可接受的。空间复杂度 O(n + m)，用于存储哈希表和有序集合。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3408.Design%20Task%20Manager/README.md
class TaskManagerV1:
    def __init__(self, tasks: list[list[int]]):
        self.d = {}
        self.st = SortedList()
        for task in tasks:
            self.add(*task)

    def add(self, userId: int, taskId: int, priority: int) -> None:
        self.d[taskId] = (userId, priority)
        self.st.add((-priority, -taskId))

    def edit(self, taskId: int, newPriority: int) -> None:
        userId, priority = self.d[taskId]
        self.st.discard((-priority, -taskId))
        self.d[taskId] = (userId, newPriority)
        self.st.add((-newPriority, -taskId))

    def rmv(self, taskId: int) -> None:
        _, priority = self.d[taskId]
        self.d.pop(taskId)
        self.st.remove((-priority, -taskId))

    def execTop(self) -> int:
        if not self.st:
            return -1
        taskId = -self.st.pop(0)[1]
        userId, _ = self.d[taskId]
        self.d.pop(taskId)
        return userId


# Your TaskManagerV1 object will be instantiated and called as such:
# obj = TaskManagerV1(tasks)
# obj.add(userId,taskId,priority)
# obj.edit(taskId,newPriority)
# obj.rmv(taskId)
# param_4 = obj.execTop()

TaskManager = TaskManagerV1
