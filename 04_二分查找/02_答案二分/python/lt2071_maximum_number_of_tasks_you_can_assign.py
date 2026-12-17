# LeetCode 2071 · 你可以安排的最多任务数目 / Maximum Number of Tasks You Can Assign · Hard
# 配套笔记  ../LT_2071_二分查找_你可以安排的最多任务数目.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,1],[0,3,3],1,1] → 3
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1120
# https://leetcode.cn/problems/maximum-number-of-tasks-you-can-assign/
# 贪心 + 二分查找、二分查找、排序、有序集合、BFS、二分查找、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2071.Maximum%20Number%20of%20Tasks%20You%20Can%20Assign/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2071.%20Maximum%20Number%20of%20Tasks%20You%20Can%20Assign
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/65/d/2071.md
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

# 解法 1 · 贪心 + 二分查找
# 完成任务数 $x$ 具有单调性： $x$ 能完成则更少也能。 $n,m ≤ 5 × 10^4$，检验须近似线性。应把最难的 $x$ 个任务交给最强的 $x$ 个工人。 工人从弱到强（在这 $x$ 人内部）尝试：能不吃药则吃掉最易任务；否则对当前最难任务用药。用双端队列维护当前力所能及的任务。 二分最大可行 $x$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为任务数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2071.Maximum%20Number%20of%20Tasks%20You%20Can%20Assign/README.md
class SolutionV1:
    def maxTaskAssign(
        self, tasks: list[int], workers: list[int], pills: int, strength: int
    ) -> int:
        def check(x):
            i = 0
            q = deque()
            p = pills
            for j in range(m - x, m):
                while i < x and tasks[i] <= workers[j] + strength:
                    # 1. 样例 1 中的一步  tasks[0]=1, i=0, q=[] → q=[1]。
                    q.append(tasks[i])
                    i += 1
                if not q:
                    return False
                if q[0] <= workers[j]:
                    q.popleft()
                elif p == 0:
                    return False
                else:
                    p -= 1
                    q.pop()
            return True

        n, m = len(tasks), len(workers)
        # 2. 先使 tasks 有序，后面的二分才能根据中点判断整侧元素。
        tasks.sort()
        workers.sort()
        left, right = 0, min(n, m)
        while left < right:
            # 3. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right + 1) >> 1
            if check(mid):
                left = mid
            else:
                right = mid - 1
        return left

# 解法 2 · 二分查找、排序、有序集合
# n 个任务、m 名工人。排序 O((n+m)log(n+m))，二分分配数并在线性或对数时间维护候选，保守 O((n+m)log²(n+m)) 时间，辅助 O(n+m)。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2071.%20Maximum%20Number%20of%20Tasks%20You%20Can%20Assign
from sortedcontainers import SortedList


class SolutionV2:
  def maxTaskAssign(
      self,
      tasks: list[int],
      workers: list[int],
      pills: int,
      strength: int,
  ) -> int:
    # 1. 先使 tasks 有序，后面的二分才能根据中点判断整侧元素。
    tasks.sort()
    workers.sort()

    def canComplete(k: int, pillsLeft: int) -> bool:
      """Returns True if we can finish k tasks."""
      # k strongest workers
      sortedWorkers = SortedList(workers[-k:])

      # Out of the k smallest tasks, start from the biggest one.
      for i in reversed(range(k)):
        # Find the first worker that has strength >= tasks[i].
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        index = sortedWorkers.bisect_left(tasks[i])
        if index < len(sortedWorkers):
          sortedWorkers.pop(index)
        elif pillsLeft > 0:
          # Find the first worker that has strength >= tasks[i] - strength.
          index = sortedWorkers.bisect_left(tasks[i] - strength)
          if index < len(sortedWorkers):
            sortedWorkers.pop(index)
            pillsLeft -= 1
          else:
            return False
        else:
          return False

      return True

    ans = 0
    l = 0
    r = min(len(tasks), len(workers))

    while l <= r:
      m = (l + r) // 2
      if canComplete(m, pills):
        ans = m
        # 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1
      else:
        r = m - 1

    return ans

# 解法 3 · BFS、二分查找、排序
# 时间复杂度：O(nlog n + mlog m)，其中 n 是 tasks 的长度，m 是 workers 的长度。瓶颈在排序上，二分需要的时间是 O(min(n,m)log min(n,m))。 空间复杂度：O(min(n,m))。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/65/d/2071.md
class SolutionV3:
    def maxTaskAssign(self, tasks: List[int], workers: List[int], pills: int, strength: int) -> int:
        # 先使 tasks 有序，后面的二分才能根据中点判断整侧元素。
        tasks.sort()
        workers.sort()

        def check(k: int) -> bool:
            k += 1  # 二分最小的无法完成的 k+1，那么最终的 k 就是最大的可以完成的 k
            # 贪心：用最强的 k 名工人，完成最简单的 k 个任务
            i, p = 0, pills
            valid_tasks = deque()
            for w in workers[-k:]:  # 枚举工人
                # 在吃药的情况下，把能完成的任务记录到 valid_tasks 中
                while i < k and tasks[i] <= w + strength:
                    valid_tasks.append(tasks[i])
                    i += 1
                # 即使吃药也无法完成任务
                if not valid_tasks:
                    return True
                # 无需吃药就能完成（最简单的）任务
                if w >= valid_tasks[0]:
                    valid_tasks.popleft()
                    continue
                # 必须吃药
                if p == 0:  # 没药了
                    return True
                p -= 1
                # 完成（能完成的）最难的任务
                valid_tasks.pop()
            return False

        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return bisect_left(range(min(len(tasks), len(workers))), True, key=check)

Solution = SolutionV1
