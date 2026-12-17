# LeetCode 2365 · 任务调度器 II / Task Scheduler II · Medium
# 配套笔记  ../LT_2365_数组与哈希_任务调度器_II.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,1,2,3,1],3] → 9
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #932
# https://leetcode.cn/problems/task-scheduler-ii/
# 哈希表 + 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2365.Task%20Scheduler%20II/README.md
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

# 解法 1 · 哈希表 + 模拟
# 相同任务之间至少间隔 $space$ 天，任务必须按给定顺序完成。 $n ≤ 10^5$，不能真的插入空闲日模拟日历。 哈希表记下每种任务下一次允许执行的日期。当前日加一后与该日期取最大，再把下次允许日写成 $ans+space+1$。 我们可以用哈希表 $day$ 记录每个任务下一次可以被执行的时间，初始时 $day$ 中的所有值都为 $0$，用变量 $ans$ 记录当前时间。 遍历数组 $tasks$，对于每个任务 $task$，当前时间 $ans$ 加一，表示从上一次执行任务到现在已经过去了一天，如果此时 $day[task] \gt ans$，说明任务 $task$ 需要在第 $day[task]$ 天才能被执行，因此我们更新当前时间 $ans = max(ans, day[task])$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 tasks 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2365.Task%20Scheduler%20II/README.md
class SolutionV1:
    def taskSchedulerII(self, tasks: list[int], space: int) -> int:
        day = defaultdict(int)
        ans = 0
        for task in tasks:
            # 1. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
            ans = max(ans, day[task])
            # 2. 样例 1 中的一步  task=1, ans=1, space=3 → day[1]=5。
            day[task] = ans + space + 1
        return ans

Solution = SolutionV1
